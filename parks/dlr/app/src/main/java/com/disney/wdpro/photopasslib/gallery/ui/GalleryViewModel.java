package com.disney.wdpro.photopasslib.gallery.ui;

import android.content.SharedPreferences;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.configuration.PhotoPassFilterOptions;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopass.services.dto.CBAnalytics;
import com.disney.wdpro.photopass.services.dto.CBOverflowMenu;
import com.disney.wdpro.photopass.services.dto.CBOverflowMenuV1;
import com.disney.wdpro.photopass.services.dto.CBPhotoGalleryScreen;
import com.disney.wdpro.photopass.services.dto.CBPhotopassGalleryScreenDocument;
import com.disney.wdpro.photopass.services.model.filter.PhotoPassFilterLocation;
import com.disney.wdpro.photopasslib.activation.manager.EntitlementManager;
import com.disney.wdpro.photopasslib.analytics.AnalyticsTrackActions;
import com.disney.wdpro.photopasslib.common.ui.PhotoPassModalUIState;
import com.disney.wdpro.photopasslib.domain.EntitlementUI;
import com.disney.wdpro.photopasslib.gallery.business.PhotoPassGalleryInAppFiltering;
import com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailViewActivity;
import com.disney.wdpro.photopasslib.gallery.manager.GalleryManager;
import com.disney.wdpro.photopasslib.gallery.ui.filter.model.PhotoPassFilterSort;
import com.disney.wdpro.photopasslib.gallery.ui.model.GalleryUIModel;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaItemUI;
import com.disney.wdpro.photopasslib.gallery.ui.model.MetadataUI;
import com.disney.wdpro.photopasslib.gallery.ui.model.PhotoPassGalleryButtonsState;
import com.disney.wdpro.photopasslib.service.PhotoPassCacheRequestAction;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import com.disney.wdpro.photopasslib.vpw.AttractionPreviewWall;
import com.disney.wdpro.photopasslib.vpw.manager.AttractionPreviewWallManager;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0082\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 ¬\u00012\u00020\u0001:\u0002¬\u0001B_\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u00192\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J \u0010%\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0082@¢\u0006\u0004\b%\u0010&J\u0018\u0010'\u001a\u00020\u00192\u0006\u0010$\u001a\u00020#H\u0082@¢\u0006\u0004\b'\u0010(J\u0018\u0010)\u001a\u00020\u00192\u0006\u0010$\u001a\u00020#H\u0082@¢\u0006\u0004\b)\u0010(J\u001d\u0010-\u001a\u00020\u00192\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*H\u0002¢\u0006\u0004\b-\u0010.J#\u00101\u001a\u00020\u00192\u0012\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0\u001c0*H\u0002¢\u0006\u0004\b1\u0010.J#\u00104\u001a\u00020\u00192\u0012\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002020\u001c0*H\u0002¢\u0006\u0004\b4\u0010.J\u000f\u00105\u001a\u00020\u0019H\u0002¢\u0006\u0004\b5\u0010\u001bJ\r\u00106\u001a\u00020\u0019¢\u0006\u0004\b6\u0010\u001bJ!\u00108\u001a\u0002072\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020#¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u0002072\b\b\u0002\u0010$\u001a\u00020#¢\u0006\u0004\b:\u0010;J!\u0010<\u001a\u0002072\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020#¢\u0006\u0004\b<\u00109J\u0017\u0010=\u001a\u0002072\b\b\u0002\u0010$\u001a\u00020#¢\u0006\u0004\b=\u0010;J\u0015\u0010@\u001a\u00020\u00192\u0006\u0010?\u001a\u00020>¢\u0006\u0004\b@\u0010AJ\u001b\u0010C\u001a\u00020\u00192\f\u0010B\u001a\b\u0012\u0004\u0012\u00020>0\u001c¢\u0006\u0004\bC\u0010 J\u0015\u0010F\u001a\u00020\u00192\u0006\u0010E\u001a\u00020D¢\u0006\u0004\bF\u0010GJ\u0015\u0010J\u001a\u00020\u00192\u0006\u0010I\u001a\u00020H¢\u0006\u0004\bJ\u0010KJ\r\u0010L\u001a\u00020\u0019¢\u0006\u0004\bL\u0010\u001bJ\r\u0010M\u001a\u00020\u0019¢\u0006\u0004\bM\u0010\u001bJ\r\u0010N\u001a\u00020\u0019¢\u0006\u0004\bN\u0010\u001bJ\u001d\u0010P\u001a\u00020\u00192\u0006\u0010O\u001a\u00020>2\u0006\u0010L\u001a\u00020H¢\u0006\u0004\bP\u0010QJ\u0015\u0010R\u001a\u00020\u00192\u0006\u0010L\u001a\u00020H¢\u0006\u0004\bR\u0010KJ\r\u0010S\u001a\u00020\u0019¢\u0006\u0004\bS\u0010\u001bJ\r\u0010T\u001a\u00020\u0019¢\u0006\u0004\bT\u0010\u001bJ\r\u0010U\u001a\u00020\u0019¢\u0006\u0004\bU\u0010\u001bJ\u0015\u0010X\u001a\u00020\u00192\u0006\u0010W\u001a\u00020V¢\u0006\u0004\bX\u0010YJ\r\u0010Z\u001a\u00020\u0019¢\u0006\u0004\bZ\u0010\u001bJ\r\u0010[\u001a\u00020\u0019¢\u0006\u0004\b[\u0010\u001bJ\u0015\u0010]\u001a\u00020\u00192\u0006\u0010\\\u001a\u00020H¢\u0006\u0004\b]\u0010KJ\r\u0010^\u001a\u00020\u0019¢\u0006\u0004\b^\u0010\u001bJ\u0017\u0010a\u001a\u00020\u00192\b\u0010`\u001a\u0004\u0018\u00010_¢\u0006\u0004\ba\u0010bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010fR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010gR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010hR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010iR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010jR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010kR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010lR\u001d\u0010n\u001a\b\u0012\u0004\u0012\u00020+0m8\u0006¢\u0006\f\n\u0004\bn\u0010o\u001a\u0004\bp\u0010qR\u001d\u0010r\u001a\b\u0012\u0004\u0012\u00020\u001d0m8\u0006¢\u0006\f\n\u0004\br\u0010o\u001a\u0004\bs\u0010qR \u0010u\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020t0\u001c0m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010oR#\u0010v\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0\u001c0m8\u0006¢\u0006\f\n\u0004\bv\u0010o\u001a\u0004\bw\u0010qR\u001d\u0010x\u001a\b\u0012\u0004\u0012\u00020\u001d0m8\u0006¢\u0006\f\n\u0004\bx\u0010o\u001a\u0004\by\u0010qR#\u0010z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002020\u001c0m8\u0006¢\u0006\f\n\u0004\bz\u0010o\u001a\u0004\b{\u0010qR\u001d\u0010|\u001a\b\u0012\u0004\u0012\u00020\u001d0m8\u0006¢\u0006\f\n\u0004\b|\u0010o\u001a\u0004\b}\u0010qR\u001a\u0010~\u001a\b\u0012\u0004\u0012\u00020H0m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010oR#\u0010\u0081\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0080\u00010\u007f0m8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010oR\u001c\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020H0m8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010oR\u001c\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0m8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010oR\u001d\u0010\u0085\u0001\u001a\t\u0012\u0005\u0012\u00030\u0084\u00010m8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010oR \u0010\u0087\u0001\u001a\t\u0012\u0004\u0012\u00020>0\u0086\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001e\u0010\u0089\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010D0m8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010oR\u001e\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00020!0\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001e\u0010\u008d\u0001\u001a\t\u0012\u0004\u0012\u00020H0\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008c\u0001R\u001e\u0010\u008f\u0001\u001a\t\u0012\u0004\u0012\u00020H0\u008e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R!\u0010^\u001a\t\u0012\u0004\u0012\u00020H0\u0091\u00018\u0006¢\u0006\u000f\n\u0005\b^\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001R!\u0010\u0096\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020t0\u001c0\u0091\u00018F¢\u0006\b\u001a\u0006\b\u0095\u0001\u0010\u0094\u0001R\u001b\u0010\u0098\u0001\u001a\t\u0012\u0004\u0012\u00020H0\u0091\u00018F¢\u0006\b\u001a\u0006\b\u0097\u0001\u0010\u0094\u0001R\"\u0010\u009a\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0080\u00010\u007f0\u0091\u00018F¢\u0006\b\u001a\u0006\b\u0099\u0001\u0010\u0094\u0001R\u001b\u0010\u009c\u0001\u001a\t\u0012\u0004\u0012\u00020H0\u0091\u00018F¢\u0006\b\u001a\u0006\b\u009b\u0001\u0010\u0094\u0001R\u001b\u0010\u009e\u0001\u001a\t\u0012\u0004\u0012\u00020\u000f0\u0091\u00018F¢\u0006\b\u001a\u0006\b\u009d\u0001\u0010\u0094\u0001R\u001c\u0010 \u0001\u001a\n\u0012\u0005\u0012\u00030\u0084\u00010\u0091\u00018F¢\u0006\b\u001a\u0006\b\u009f\u0001\u0010\u0094\u0001R\u001a\u0010£\u0001\u001a\b\u0012\u0004\u0012\u00020>0\u001c8F¢\u0006\b\u001a\u0006\b¡\u0001\u0010¢\u0001R\u001d\u0010¥\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010D0\u0091\u00018F¢\u0006\b\u001a\u0006\b¤\u0001\u0010\u0094\u0001R\u001b\u0010©\u0001\u001a\t\u0012\u0004\u0012\u00020!0¦\u00018F¢\u0006\b\u001a\u0006\b§\u0001\u0010¨\u0001R\u001b\u0010«\u0001\u001a\t\u0012\u0004\u0012\u00020H0¦\u00018F¢\u0006\b\u001a\u0006\bª\u0001\u0010¨\u0001¨\u0006\u00ad\u0001"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/photopasslib/gallery/manager/GalleryManager;", "galleryManager", "Lcom/disney/wdpro/photopasslib/gallery/business/PhotoPassGalleryInAppFiltering;", "galleryInAppFiltering", "Lcom/disney/wdpro/photopasslib/activation/manager/EntitlementManager;", "entitlementManager", "Lcom/disney/wdpro/photopasslib/vpw/manager/AttractionPreviewWallManager;", "attractionPreviewWallManager", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "servicesConfig", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopass/services/dto/CBPhotopassGalleryScreenDocument;", "galleryScreenDocument", "Landroid/content/SharedPreferences;", "sharedPrefs", "Lcom/google/gson/Gson;", "gson", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/photopasslib/gallery/manager/GalleryManager;Lcom/disney/wdpro/photopasslib/gallery/business/PhotoPassGalleryInAppFiltering;Lcom/disney/wdpro/photopasslib/activation/manager/EntitlementManager;Lcom/disney/wdpro/photopasslib/vpw/manager/AttractionPreviewWallManager;Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;Lkotlin/coroutines/CoroutineContext;Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;Landroid/content/SharedPreferences;Lcom/google/gson/Gson;Lcom/disney/wdpro/analytics/k;)V", "", "handleToolbarLocationAndSortVisibility", "()V", "", "", "parks", "fillLocationsAvailable", "(Ljava/util/List;)V", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassFilterOptions;", "filterOptions", "Lcom/disney/wdpro/photopasslib/service/PhotoPassCacheRequestAction;", "cacheAction", "executeMediaRequest", "(Lcom/disney/wdpro/photopass/services/configuration/PhotoPassFilterOptions;Lcom/disney/wdpro/photopasslib/service/PhotoPassCacheRequestAction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeEntitlementRequest", "(Lcom/disney/wdpro/photopasslib/service/PhotoPassCacheRequestAction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeVPWRequest", "Lcom/disney/wdpro/photopasscommons/ext/m;", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/GalleryUIModel;", "galleryResponse", "processGalleryResponse", "(Lcom/disney/wdpro/photopasscommons/ext/m;)V", "Lcom/disney/wdpro/photopasslib/domain/EntitlementUI;", "entitlementResponse", "processEntitlementResponse", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;", "vpwResponse", "processVPWResponse", "sendFamilyFriendsFilterAnalytics", "fetchScreenInfo", "Lkotlinx/coroutines/f2;", "getGuestMedia", "(Lcom/disney/wdpro/photopass/services/configuration/PhotoPassFilterOptions;Lcom/disney/wdpro/photopasslib/service/PhotoPassCacheRequestAction;)Lkotlinx/coroutines/f2;", "getGuestMediaAndEntitlements", "(Lcom/disney/wdpro/photopasslib/service/PhotoPassCacheRequestAction;)Lkotlinx/coroutines/f2;", "getGuestMediaAndVPW", "getVirtualPreviewWallItems", "Lcom/disney/wdpro/photopass/services/model/filter/PhotoPassFilterLocation;", "locationClicked", "clickedFilterLocation", "(Lcom/disney/wdpro/photopass/services/model/filter/PhotoPassFilterLocation;)V", "locations", "selectFilterLocations", "Lcom/disney/wdpro/photopasslib/gallery/ui/filter/model/PhotoPassFilterSort;", "sort", "selectFilterSort", "(Lcom/disney/wdpro/photopasslib/gallery/ui/filter/model/PhotoPassFilterSort;)V", "", "keepFamilyAndFriendsValue", "resetFilter", "(Z)V", "applyFilter", "saveFilterOptions", "initPhotoPassFilterOptions", "location", "unSelectLocationFilter", "(Lcom/disney/wdpro/photopass/services/model/filter/PhotoPassFilterLocation;Z)V", "unSelectAllLocationFilter", "unSelectSortFilter", "toggleFamilyAndFriendsFilter", "addMissingLocationFilterIfNeeded", "", "mediasLength", "handleButtonsState", "(I)V", "showOverflowMenu", "hideOverflowMenu", "show", "handleSortAndFilterDrawerVisibility", "navigateToVPW", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "analytics", "sendPhotoPassMenuAnalytics", "(Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;)V", "Lcom/disney/wdpro/photopasslib/gallery/manager/GalleryManager;", "Lcom/disney/wdpro/photopasslib/gallery/business/PhotoPassGalleryInAppFiltering;", "Lcom/disney/wdpro/photopasslib/activation/manager/EntitlementManager;", "Lcom/disney/wdpro/photopasslib/vpw/manager/AttractionPreviewWallManager;", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "Lkotlin/coroutines/CoroutineContext;", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Landroid/content/SharedPreferences;", "Lcom/google/gson/Gson;", "Lcom/disney/wdpro/analytics/k;", "Landroidx/lifecycle/r0;", "gallerySuccessLiveData", "Landroidx/lifecycle/r0;", "getGallerySuccessLiveData", "()Landroidx/lifecycle/r0;", "galleryErrorLiveData", "getGalleryErrorLiveData", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaItemUI;", "_mediasFiltered", "entitlementSuccessLiveData", "getEntitlementSuccessLiveData", "entitlementErrorLiveData", "getEntitlementErrorLiveData", "vpwSuccessLiveData", "getVpwSuccessLiveData", "vpwErrorLiveData", "getVpwErrorLiveData", "_showLoader", "Lcom/disney/wdpro/photopasslib/common/ui/PhotoPassModalUIState;", "Lcom/disney/wdpro/photopass/services/dto/CBOverflowMenuV1;", "_overflowMenuState", "_filterDrawerState", "_galleryScreenInfo", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/PhotoPassGalleryButtonsState;", "_galleryButtonsState", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "_locationsAvailable", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "_sortSelected", "Lzm0/d0;", "_currentFilterOptions", "Lzm0/d0;", "_showToolbarLocationsFiltered", "Lcom/disney/wdpro/commons/livedata/b;", "_navigateToVPW", "Lcom/disney/wdpro/commons/livedata/b;", "Landroidx/lifecycle/m0;", "Landroidx/lifecycle/m0;", "getNavigateToVPW", "()Landroidx/lifecycle/m0;", "getMediasFiltered", "mediasFiltered", "getShowLoader", "showLoader", "getOverflowMenuState", "overflowMenuState", "getFilterDrawerState", "filterDrawerState", "getGalleryScreenInfo", "galleryScreenInfo", "getGalleryButtonsState", "galleryButtonsState", "getLocationsAvailable", "()Ljava/util/List;", "locationsAvailable", "getSortSelected", "sortSelected", "Lkotlinx/coroutines/flow/StateFlow;", "getCurrentFilterOptions", "()Lkotlinx/coroutines/flow/StateFlow;", "currentFilterOptions", "getShowToolbarLocationsFiltered", "showToolbarLocationsFiltered", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nGalleryViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryViewModel.kt\ncom/disney/wdpro/photopasslib/gallery/ui/GalleryViewModel\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 3 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 SharedPreferences.kt\nandroidx/core/content/SharedPreferencesKt\n*L\n1#1,526:1\n453#2,4:527\n461#2,5:552\n457#2,10:557\n453#2,4:567\n461#2,5:579\n457#2,10:584\n149#3,3:531\n153#3:551\n149#3,3:571\n153#3:578\n1563#4:534\n1634#4,3:535\n360#4,7:538\n774#4:545\n865#4,2:546\n1740#4,3:548\n1878#4,2:574\n1880#4:577\n774#4:594\n865#4,2:595\n1869#4,2:609\n1563#4:611\n1634#4,3:612\n1869#4,2:615\n2746#4,3:617\n295#4,2:620\n1563#4:622\n1634#4,2:623\n295#4,2:625\n1636#4:627\n1#5:576\n41#6,12:597\n*S KotlinDebug\n*F\n+ 1 GalleryViewModel.kt\ncom/disney/wdpro/photopasslib/gallery/ui/GalleryViewModel\n*L\n189#1:527,4\n189#1:552,5\n189#1:557,10\n226#1:567,4\n226#1:579,5\n226#1:584,10\n189#1:531,3\n189#1:551\n226#1:571,3\n226#1:578\n192#1:534\n192#1:535,3\n204#1:538,7\n211#1:545\n211#1:546,2\n212#1:548,3\n227#1:574,2\n227#1:577\n255#1:594\n255#1:595,2\n314#1:609,2\n344#1:611\n344#1:612,3\n346#1:615,2\n354#1:617,3\n403#1:620,2\n405#1:622\n405#1:623,2\n407#1:625,2\n405#1:627\n277#1:597,12\n*E\n"})
public final class GalleryViewModel extends r1 {

    @NotNull
    private final zm0.d0<PhotoPassFilterOptions> _currentFilterOptions;

    @NotNull
    private final r0<Boolean> _filterDrawerState;

    @NotNull
    private final r0<PhotoPassGalleryButtonsState> _galleryButtonsState;

    @NotNull
    private final r0<CBPhotopassGalleryScreenDocument> _galleryScreenInfo;

    @NotNull
    private SnapshotStateList<PhotoPassFilterLocation> _locationsAvailable;

    @NotNull
    private final r0<List<MediaItemUI>> _mediasFiltered;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<Boolean> _navigateToVPW;

    @NotNull
    private final r0<PhotoPassModalUIState<CBOverflowMenuV1>> _overflowMenuState;

    @NotNull
    private final r0<Boolean> _showLoader;

    @NotNull
    private final zm0.d0<Boolean> _showToolbarLocationsFiltered;

    @NotNull
    private final r0<PhotoPassFilterSort> _sortSelected;

    @NotNull
    private final com.disney.wdpro.analytics.k analyticsHelper;

    @NotNull
    private final AttractionPreviewWallManager attractionPreviewWallManager;

    @NotNull
    private final CoroutineContext coroutineContext;

    @NotNull
    private final r0<String> entitlementErrorLiveData;

    @NotNull
    private final EntitlementManager entitlementManager;

    @NotNull
    private final r0<List<EntitlementUI>> entitlementSuccessLiveData;

    @NotNull
    private final r0<String> galleryErrorLiveData;

    @NotNull
    private final PhotoPassGalleryInAppFiltering galleryInAppFiltering;

    @NotNull
    private final GalleryManager galleryManager;

    @NotNull
    private final CBPhotoPassDocumentRepository<CBPhotopassGalleryScreenDocument> galleryScreenDocument;

    @NotNull
    private final r0<GalleryUIModel> gallerySuccessLiveData;

    @NotNull
    private final Gson gson;

    @NotNull
    private final androidx.lifecycle.m0<Boolean> navigateToVPW;

    @NotNull
    private PhotoPassServicesConfig servicesConfig;

    @NotNull
    private final SharedPreferences sharedPrefs;

    @NotNull
    private final r0<String> vpwErrorLiveData;

    @NotNull
    private final r0<List<AttractionPreviewWall>> vpwSuccessLiveData;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static String friendsFamilyIncluded = "";

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryViewModel$Companion;", "", "<init>", "()V", "friendsFamilyIncluded", "", "getFriendsFamilyIncluded", "()Ljava/lang/String;", "setFriendsFamilyIncluded", "(Ljava/lang/String;)V", "resetFriendsFamilyIncluded", "", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getFriendsFamilyIncluded() {
            return GalleryViewModel.friendsFamilyIncluded;
        }

        public final void resetFriendsFamilyIncluded() {
            setFriendsFamilyIncluded("");
        }

        public final void setFriendsFamilyIncluded(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            GalleryViewModel.friendsFamilyIncluded = str;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.gallery.ui.GalleryViewModel$executeEntitlementRequest$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.gallery.ui.GalleryViewModel", f = "GalleryViewModel.kt", i = {0, 0}, l = {430}, m = "executeEntitlementRequest", n = {"cacheAction", PhotoPassDetailViewActivity.KEY_ENTITLEMENTS}, s = {"L$0", "L$1"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GalleryViewModel.this.executeEntitlementRequest(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.gallery.ui.GalleryViewModel$executeMediaRequest$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.gallery.ui.GalleryViewModel", f = "GalleryViewModel.kt", i = {0, 0, 0}, l = {423}, m = "executeMediaRequest", n = {"filterOptions", "cacheAction", "galleryMedia"}, s = {"L$0", "L$1", "L$2"}, v = 1)
    static final class C00801 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C00801(Continuation<? super C00801> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GalleryViewModel.this.executeMediaRequest(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.gallery.ui.GalleryViewModel$executeVPWRequest$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.gallery.ui.GalleryViewModel", f = "GalleryViewModel.kt", i = {0, 0}, l = {437}, m = "executeVPWRequest", n = {"cacheAction", "vpwAsync"}, s = {"L$0", "L$1"}, v = 1)
    static final class C00811 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00811(Continuation<? super C00811> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GalleryViewModel.this.executeVPWRequest(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.gallery.ui.GalleryViewModel$getGuestMedia$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.gallery.ui.GalleryViewModel$getGuestMedia$1", f = "GalleryViewModel.kt", i = {0}, l = {153}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = 1)
    static final class C00821 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ PhotoPassCacheRequestAction $cacheAction;
        final /* synthetic */ PhotoPassFilterOptions $filterOptions;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.gallery.ui.GalleryViewModel$getGuestMedia$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.photopasslib.gallery.ui.GalleryViewModel$getGuestMedia$1$1", f = "GalleryViewModel.kt", i = {}, l = {154}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00271 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ PhotoPassCacheRequestAction $cacheAction;
            final /* synthetic */ PhotoPassFilterOptions $filterOptions;
            int label;
            final /* synthetic */ GalleryViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00271(GalleryViewModel galleryViewModel, PhotoPassFilterOptions photoPassFilterOptions, PhotoPassCacheRequestAction photoPassCacheRequestAction, Continuation<? super C00271> continuation) {
                super(2, continuation);
                this.this$0 = galleryViewModel;
                this.$filterOptions = photoPassFilterOptions;
                this.$cacheAction = photoPassCacheRequestAction;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00271(this.this$0, this.$filterOptions, this.$cacheAction, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    GalleryViewModel galleryViewModel = this.this$0;
                    PhotoPassFilterOptions photoPassFilterOptions = this.$filterOptions;
                    PhotoPassCacheRequestAction photoPassCacheRequestAction = this.$cacheAction;
                    this.label = 1;
                    if (galleryViewModel.executeMediaRequest(photoPassFilterOptions, photoPassCacheRequestAction, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00821(PhotoPassFilterOptions photoPassFilterOptions, PhotoPassCacheRequestAction photoPassCacheRequestAction, Continuation<? super C00821> continuation) {
            super(2, continuation);
            this.$filterOptions = photoPassFilterOptions;
            this.$cacheAction = photoPassCacheRequestAction;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C00821 c00821 = GalleryViewModel.this.new C00821(this.$filterOptions, this.$cacheAction, continuation);
            c00821.L$0 = obj;
            return c00821;
        }

        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineContext coroutineContext = p0Var.getCoroutineContext();
                C00271 c00271 = new C00271(GalleryViewModel.this, this.$filterOptions, this.$cacheAction, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.label = 1;
                if (kotlinx.coroutines.i.g(coroutineContext, c00271, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.gallery.ui.GalleryViewModel$getGuestMediaAndEntitlements$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.gallery.ui.GalleryViewModel$getGuestMediaAndEntitlements$1", f = "GalleryViewModel.kt", i = {0}, l = {159}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = 1)
    static final class C00831 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ PhotoPassCacheRequestAction $cacheAction;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.gallery.ui.GalleryViewModel$getGuestMediaAndEntitlements$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.photopasslib.gallery.ui.GalleryViewModel$getGuestMediaAndEntitlements$1$1", f = "GalleryViewModel.kt", i = {}, l = {160, 161}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00281 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ PhotoPassCacheRequestAction $cacheAction;
            int label;
            final /* synthetic */ GalleryViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00281(GalleryViewModel galleryViewModel, PhotoPassCacheRequestAction photoPassCacheRequestAction, Continuation<? super C00281> continuation) {
                super(2, continuation);
                this.this$0 = galleryViewModel;
                this.$cacheAction = photoPassCacheRequestAction;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00281(this.this$0, this.$cacheAction, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
            
                if (r6.executeEntitlementRequest(r1, r5) == r0) goto L15;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    this.this$0._showLoader.setValue(Boxing.boxBoolean(false));
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                GalleryViewModel galleryViewModel = this.this$0;
                PhotoPassFilterOptions photoPassFilterOptions = (PhotoPassFilterOptions) galleryViewModel.getCurrentFilterOptions().getValue();
                PhotoPassCacheRequestAction photoPassCacheRequestAction = this.$cacheAction;
                this.label = 1;
                if (galleryViewModel.executeMediaRequest(photoPassFilterOptions, photoPassCacheRequestAction, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
                GalleryViewModel galleryViewModel2 = this.this$0;
                PhotoPassCacheRequestAction photoPassCacheRequestAction2 = this.$cacheAction;
                this.label = 2;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00831(PhotoPassCacheRequestAction photoPassCacheRequestAction, Continuation<? super C00831> continuation) {
            super(2, continuation);
            this.$cacheAction = photoPassCacheRequestAction;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C00831 c00831 = GalleryViewModel.this.new C00831(this.$cacheAction, continuation);
            c00831.L$0 = obj;
            return c00831;
        }

        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineContext coroutineContext = p0Var.getCoroutineContext();
                C00281 c00281 = new C00281(GalleryViewModel.this, this.$cacheAction, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.label = 1;
                if (kotlinx.coroutines.i.g(coroutineContext, c00281, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.gallery.ui.GalleryViewModel$getGuestMediaAndVPW$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.gallery.ui.GalleryViewModel$getGuestMediaAndVPW$1", f = "GalleryViewModel.kt", i = {0}, l = {173}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = 1)
    static final class C00841 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ PhotoPassCacheRequestAction $cacheAction;
        final /* synthetic */ PhotoPassFilterOptions $filterOptions;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.gallery.ui.GalleryViewModel$getGuestMediaAndVPW$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.photopasslib.gallery.ui.GalleryViewModel$getGuestMediaAndVPW$1$1", f = "GalleryViewModel.kt", i = {}, l = {174, 175}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00291 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ PhotoPassCacheRequestAction $cacheAction;
            final /* synthetic */ PhotoPassFilterOptions $filterOptions;
            int label;
            final /* synthetic */ GalleryViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00291(GalleryViewModel galleryViewModel, PhotoPassFilterOptions photoPassFilterOptions, PhotoPassCacheRequestAction photoPassCacheRequestAction, Continuation<? super C00291> continuation) {
                super(2, continuation);
                this.this$0 = galleryViewModel;
                this.$filterOptions = photoPassFilterOptions;
                this.$cacheAction = photoPassCacheRequestAction;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00291(this.this$0, this.$filterOptions, this.$cacheAction, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x003a, code lost:
            
                if (r6.executeVPWRequest(r1, r5) == r0) goto L15;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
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
                GalleryViewModel galleryViewModel = this.this$0;
                PhotoPassFilterOptions photoPassFilterOptions = this.$filterOptions;
                PhotoPassCacheRequestAction photoPassCacheRequestAction = this.$cacheAction;
                this.label = 1;
                if (galleryViewModel.executeMediaRequest(photoPassFilterOptions, photoPassCacheRequestAction, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
                GalleryViewModel galleryViewModel2 = this.this$0;
                PhotoPassCacheRequestAction photoPassCacheRequestAction2 = this.$cacheAction;
                this.label = 2;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00841(PhotoPassFilterOptions photoPassFilterOptions, PhotoPassCacheRequestAction photoPassCacheRequestAction, Continuation<? super C00841> continuation) {
            super(2, continuation);
            this.$filterOptions = photoPassFilterOptions;
            this.$cacheAction = photoPassCacheRequestAction;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C00841 c00841 = GalleryViewModel.this.new C00841(this.$filterOptions, this.$cacheAction, continuation);
            c00841.L$0 = obj;
            return c00841;
        }

        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineContext coroutineContext = p0Var.getCoroutineContext();
                C00291 c00291 = new C00291(GalleryViewModel.this, this.$filterOptions, this.$cacheAction, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.label = 1;
                if (kotlinx.coroutines.i.g(coroutineContext, c00291, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.gallery.ui.GalleryViewModel$getVirtualPreviewWallItems$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.gallery.ui.GalleryViewModel$getVirtualPreviewWallItems$1", f = "GalleryViewModel.kt", i = {0}, l = {180}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = 1)
    static final class C00851 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ PhotoPassCacheRequestAction $cacheAction;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.gallery.ui.GalleryViewModel$getVirtualPreviewWallItems$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.photopasslib.gallery.ui.GalleryViewModel$getVirtualPreviewWallItems$1$1", f = "GalleryViewModel.kt", i = {}, l = {181}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00301 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ PhotoPassCacheRequestAction $cacheAction;
            int label;
            final /* synthetic */ GalleryViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00301(GalleryViewModel galleryViewModel, PhotoPassCacheRequestAction photoPassCacheRequestAction, Continuation<? super C00301> continuation) {
                super(2, continuation);
                this.this$0 = galleryViewModel;
                this.$cacheAction = photoPassCacheRequestAction;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00301(this.this$0, this.$cacheAction, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    GalleryViewModel galleryViewModel = this.this$0;
                    PhotoPassCacheRequestAction photoPassCacheRequestAction = this.$cacheAction;
                    this.label = 1;
                    if (galleryViewModel.executeVPWRequest(photoPassCacheRequestAction, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.this$0._showLoader.setValue(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00851(PhotoPassCacheRequestAction photoPassCacheRequestAction, Continuation<? super C00851> continuation) {
            super(2, continuation);
            this.$cacheAction = photoPassCacheRequestAction;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C00851 c00851 = GalleryViewModel.this.new C00851(this.$cacheAction, continuation);
            c00851.L$0 = obj;
            return c00851;
        }

        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineContext coroutineContext = p0Var.getCoroutineContext();
                C00301 c00301 = new C00301(GalleryViewModel.this, this.$cacheAction, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.label = 1;
                if (kotlinx.coroutines.i.g(coroutineContext, c00301, this) == coroutine_suspended) {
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

    @Inject
    public GalleryViewModel(@NotNull GalleryManager galleryManager, @NotNull PhotoPassGalleryInAppFiltering photoPassGalleryInAppFiltering, @NotNull EntitlementManager entitlementManager, @NotNull AttractionPreviewWallManager attractionPreviewWallManager, @NotNull PhotoPassServicesConfig photoPassServicesConfig, @NotNull CoroutineContext coroutineContext, @NotNull CBPhotoPassDocumentRepository<CBPhotopassGalleryScreenDocument> cBPhotoPassDocumentRepository, @NotNull SharedPreferences sharedPreferences, @NotNull Gson gson, @NotNull com.disney.wdpro.analytics.k kVar) {
        Intrinsics.checkNotNullParameter(galleryManager, "galleryManager");
        Intrinsics.checkNotNullParameter(photoPassGalleryInAppFiltering, "galleryInAppFiltering");
        Intrinsics.checkNotNullParameter(entitlementManager, "entitlementManager");
        Intrinsics.checkNotNullParameter(attractionPreviewWallManager, "attractionPreviewWallManager");
        Intrinsics.checkNotNullParameter(photoPassServicesConfig, "servicesConfig");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(cBPhotoPassDocumentRepository, "galleryScreenDocument");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPrefs");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.galleryManager = galleryManager;
        this.galleryInAppFiltering = photoPassGalleryInAppFiltering;
        this.entitlementManager = entitlementManager;
        this.attractionPreviewWallManager = attractionPreviewWallManager;
        this.servicesConfig = photoPassServicesConfig;
        this.coroutineContext = coroutineContext;
        this.galleryScreenDocument = cBPhotoPassDocumentRepository;
        this.sharedPrefs = sharedPreferences;
        this.gson = gson;
        this.analyticsHelper = kVar;
        this.gallerySuccessLiveData = new r0<>();
        this.galleryErrorLiveData = new r0<>();
        this._mediasFiltered = new r0<>();
        this.entitlementSuccessLiveData = new r0<>();
        this.entitlementErrorLiveData = new r0<>();
        this.vpwSuccessLiveData = new r0<>();
        this.vpwErrorLiveData = new r0<>();
        this._showLoader = new r0<>();
        this._overflowMenuState = new r0<>();
        this._filterDrawerState = new r0<>();
        this._galleryScreenInfo = new r0<>();
        this._galleryButtonsState = new r0<>();
        this._locationsAvailable = new SnapshotStateList<>();
        this._sortSelected = new r0<>();
        this._currentFilterOptions = s0.a(PhotoPassExtensionsUtils.defaultFilterOptions(this.servicesConfig.getParkAffiliation()));
        this._showToolbarLocationsFiltered = s0.a(Boolean.FALSE);
        com.disney.wdpro.commons.livedata.b<Boolean> bVar = new com.disney.wdpro.commons.livedata.b<>();
        this._navigateToVPW = bVar;
        this.navigateToVPW = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object executeEntitlementRequest(PhotoPassCacheRequestAction photoPassCacheRequestAction, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objAwait = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwait);
            w0 w0VarB = kotlinx.coroutines.i.b(s1.a(this), this.coroutineContext, (kotlinx.coroutines.r0) null, new GalleryViewModel$executeEntitlementRequest$entitlements$1(this, photoPassCacheRequestAction, null), 2, (Object) null);
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(photoPassCacheRequestAction);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(w0VarB);
            anonymousClass1.L$2 = this;
            anonymousClass1.label = 1;
            objAwait = w0VarB.await(anonymousClass1);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (GalleryViewModel) anonymousClass1.L$2;
            ResultKt.throwOnFailure(objAwait);
        }
        this.processEntitlementResponse((com.disney.wdpro.photopasscommons.ext.m) objAwait);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object executeMediaRequest(PhotoPassFilterOptions photoPassFilterOptions, PhotoPassCacheRequestAction photoPassCacheRequestAction, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        C00801 c00801;
        if (continuation instanceof C00801) {
            c00801 = (C00801) continuation;
            int i = c00801.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00801.label = i - Integer.MIN_VALUE;
            } else {
                c00801 = new C00801(continuation);
            }
        } else {
            c00801 = new C00801(continuation);
        }
        Object objAwait = c00801.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00801.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwait);
            w0 w0VarB = kotlinx.coroutines.i.b(s1.a(this), this.coroutineContext, (kotlinx.coroutines.r0) null, new GalleryViewModel$executeMediaRequest$galleryMedia$1(this, photoPassFilterOptions, photoPassCacheRequestAction, null), 2, (Object) null);
            c00801.L$0 = SpillingKt.nullOutSpilledVariable(photoPassFilterOptions);
            c00801.L$1 = SpillingKt.nullOutSpilledVariable(photoPassCacheRequestAction);
            c00801.L$2 = SpillingKt.nullOutSpilledVariable(w0VarB);
            c00801.L$3 = this;
            c00801.label = 1;
            objAwait = w0VarB.await(c00801);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (GalleryViewModel) c00801.L$3;
            ResultKt.throwOnFailure(objAwait);
        }
        this.processGalleryResponse((com.disney.wdpro.photopasscommons.ext.m) objAwait);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object executeVPWRequest(PhotoPassCacheRequestAction photoPassCacheRequestAction, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        C00811 c00811;
        if (continuation instanceof C00811) {
            c00811 = (C00811) continuation;
            int i = c00811.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00811.label = i - Integer.MIN_VALUE;
            } else {
                c00811 = new C00811(continuation);
            }
        } else {
            c00811 = new C00811(continuation);
        }
        Object objAwait = c00811.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00811.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwait);
            w0 w0VarB = kotlinx.coroutines.i.b(s1.a(this), this.coroutineContext, (kotlinx.coroutines.r0) null, new GalleryViewModel$executeVPWRequest$vpwAsync$1(this, photoPassCacheRequestAction, null), 2, (Object) null);
            c00811.L$0 = SpillingKt.nullOutSpilledVariable(photoPassCacheRequestAction);
            c00811.L$1 = SpillingKt.nullOutSpilledVariable(w0VarB);
            c00811.L$2 = this;
            c00811.label = 1;
            objAwait = w0VarB.await(c00811);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (GalleryViewModel) c00811.L$2;
            ResultKt.throwOnFailure(objAwait);
        }
        this.processVPWResponse((com.disney.wdpro.photopasscommons.ext.m) objAwait);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0053  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b1  */
    private final void fillLocationsAvailable(List<String> parks) {
        boolean zIsSelected;
        boolean zIsSelected2;
        Object next;
        Object next2;
        if (parks != null) {
            this._locationsAvailable.clear();
            SnapshotStateList<PhotoPassFilterLocation> snapshotStateList = this._locationsAvailable;
            PhotoPassFilterLocation default_filter_location = PhotoPassFilterLocation.Companion.getDEFAULT_FILTER_LOCATION();
            List locations = ((PhotoPassFilterOptions) getCurrentFilterOptions().getValue()).getLocations();
            if (locations != null) {
                Iterator it = locations.iterator();
                do {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                } while (!Intrinsics.areEqual(((PhotoPassFilterLocation) next2).getId(), PhotoPassFilterLocation.Companion.getDEFAULT_FILTER_LOCATION().getId()));
                PhotoPassFilterLocation photoPassFilterLocation = (PhotoPassFilterLocation) next2;
                if (photoPassFilterLocation != null) {
                    zIsSelected = photoPassFilterLocation.isSelected();
                } else {
                    zIsSelected = false;
                }
            } else {
                zIsSelected = false;
            }
            default_filter_location.setSelected(zIsSelected);
            snapshotStateList.add(default_filter_location);
            SnapshotStateList<PhotoPassFilterLocation> snapshotStateList2 = this._locationsAvailable;
            List<String> list = parks;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (String str : list) {
                List locations2 = ((PhotoPassFilterOptions) getCurrentFilterOptions().getValue()).getLocations();
                if (locations2 != null) {
                    Iterator it2 = locations2.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!Intrinsics.areEqual(((PhotoPassFilterLocation) next).getId(), str));
                    PhotoPassFilterLocation photoPassFilterLocation2 = (PhotoPassFilterLocation) next;
                    if (photoPassFilterLocation2 != null) {
                        zIsSelected2 = photoPassFilterLocation2.isSelected();
                    } else {
                        zIsSelected2 = false;
                    }
                } else {
                    zIsSelected2 = false;
                }
                arrayList.add(new PhotoPassFilterLocation(str, str, zIsSelected2));
            }
            snapshotStateList2.addAll(arrayList);
        }
    }

    public static /* synthetic */ f2 getGuestMedia$default(GalleryViewModel galleryViewModel, PhotoPassFilterOptions photoPassFilterOptions, PhotoPassCacheRequestAction photoPassCacheRequestAction, int i, Object obj) {
        if ((i & 1) != 0) {
            photoPassFilterOptions = PhotoPassExtensionsUtils.defaultFilterOptions(galleryViewModel.servicesConfig.getParkAffiliation());
        }
        if ((i & 2) != 0) {
            photoPassCacheRequestAction = PhotoPassCacheRequestAction.USE_CACHE;
        }
        return galleryViewModel.getGuestMedia(photoPassFilterOptions, photoPassCacheRequestAction);
    }

    public static /* synthetic */ f2 getGuestMediaAndEntitlements$default(GalleryViewModel galleryViewModel, PhotoPassCacheRequestAction photoPassCacheRequestAction, int i, Object obj) {
        if ((i & 1) != 0) {
            photoPassCacheRequestAction = PhotoPassCacheRequestAction.USE_CACHE;
        }
        return galleryViewModel.getGuestMediaAndEntitlements(photoPassCacheRequestAction);
    }

    public static /* synthetic */ f2 getGuestMediaAndVPW$default(GalleryViewModel galleryViewModel, PhotoPassFilterOptions photoPassFilterOptions, PhotoPassCacheRequestAction photoPassCacheRequestAction, int i, Object obj) {
        if ((i & 1) != 0) {
            photoPassFilterOptions = PhotoPassExtensionsUtils.defaultFilterOptions(galleryViewModel.servicesConfig.getParkAffiliation());
        }
        if ((i & 2) != 0) {
            photoPassCacheRequestAction = PhotoPassCacheRequestAction.USE_CACHE;
        }
        return galleryViewModel.getGuestMediaAndVPW(photoPassFilterOptions, photoPassCacheRequestAction);
    }

    public static /* synthetic */ f2 getVirtualPreviewWallItems$default(GalleryViewModel galleryViewModel, PhotoPassCacheRequestAction photoPassCacheRequestAction, int i, Object obj) {
        if ((i & 1) != 0) {
            photoPassCacheRequestAction = PhotoPassCacheRequestAction.USE_CACHE;
        }
        return galleryViewModel.getVirtualPreviewWallItems(photoPassCacheRequestAction);
    }

    private final void handleToolbarLocationAndSortVisibility() {
        List locations;
        zm0.d0<Boolean> d0Var = this._showToolbarLocationsFiltered;
        boolean z = true;
        if (((PhotoPassFilterOptions) getCurrentFilterOptions().getValue()).getShowNewestFirst() == null && (((PhotoPassFilterOptions) getCurrentFilterOptions().getValue()).getLocations() == null || (locations = ((PhotoPassFilterOptions) getCurrentFilterOptions().getValue()).getLocations()) == null || !(!locations.isEmpty()))) {
            z = false;
        }
        d0Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void processEntitlementResponse(com.disney.wdpro.photopasscommons.ext.m<? extends List<EntitlementUI>> entitlementResponse) throws NoWhenBranchMatchedException {
        String message;
        if (entitlementResponse instanceof com.disney.wdpro.photopasscommons.ext.m.c) {
            this.entitlementSuccessLiveData.setValue(((com.disney.wdpro.photopasscommons.ext.m.c) entitlementResponse).a());
            return;
        }
        if (!(entitlementResponse instanceof com.disney.wdpro.photopasscommons.ext.m.a)) {
            if (!(entitlementResponse instanceof com.disney.wdpro.photopasscommons.ext.m.b)) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        com.disney.wdpro.photopasscommons.ext.m.a aVar = (com.disney.wdpro.photopasscommons.ext.m.a) entitlementResponse;
        Throwable thA = aVar.a();
        if (thA != null) {
            thA.getMessage();
        }
        r0<String> r0Var = this.entitlementErrorLiveData;
        Throwable thA2 = aVar.a();
        if (thA2 == null || (message = thA2.getMessage()) == null) {
            message = "Error Gallery Response";
        }
        r0Var.setValue(message);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void processGalleryResponse(com.disney.wdpro.photopasscommons.ext.m<GalleryUIModel> galleryResponse) throws NoWhenBranchMatchedException {
        String message;
        if (galleryResponse instanceof com.disney.wdpro.photopasscommons.ext.m.c) {
            com.disney.wdpro.photopasscommons.ext.m.c cVar = (com.disney.wdpro.photopasscommons.ext.m.c) galleryResponse;
            this.gallerySuccessLiveData.setValue(cVar.a());
            r0<List<MediaItemUI>> r0Var = this._mediasFiltered;
            PhotoPassGalleryInAppFiltering photoPassGalleryInAppFiltering = this.galleryInAppFiltering;
            List<PhotoPassFilterLocation> locations = ((PhotoPassFilterOptions) getCurrentFilterOptions().getValue()).getLocations();
            if (locations == null) {
                locations = CollectionsKt.emptyList();
            }
            photoPassGalleryInAppFiltering.filterByLocations(locations);
            PhotoPassFilterSort.Companion companion = PhotoPassFilterSort.INSTANCE;
            Boolean showNewestFirst = ((PhotoPassFilterOptions) getCurrentFilterOptions().getValue()).getShowNewestFirst();
            r0Var.setValue(photoPassGalleryInAppFiltering.sortMedias(companion.toFilterSortValue(showNewestFirst != null ? showNewestFirst.booleanValue() : companion.toBoolValue(companion.getDEFAULT_VALUE()))));
            MetadataUI metadataUI = ((GalleryUIModel) cVar.a()).getMetadataUI();
            fillLocationsAvailable(metadataUI != null ? metadataUI.getParks() : null);
            return;
        }
        if (!(galleryResponse instanceof com.disney.wdpro.photopasscommons.ext.m.a)) {
            if (!(galleryResponse instanceof com.disney.wdpro.photopasscommons.ext.m.b)) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        com.disney.wdpro.photopasscommons.ext.m.a aVar = (com.disney.wdpro.photopasscommons.ext.m.a) galleryResponse;
        Throwable thA = aVar.a();
        if (thA != null) {
            thA.getMessage();
        }
        r0<String> r0Var2 = this.galleryErrorLiveData;
        Throwable thA2 = aVar.a();
        if (thA2 == null || (message = thA2.getMessage()) == null) {
            message = "Error Gallery Response";
        }
        r0Var2.setValue(message);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void processVPWResponse(com.disney.wdpro.photopasscommons.ext.m<? extends List<AttractionPreviewWall>> vpwResponse) throws NoWhenBranchMatchedException {
        String message;
        if (vpwResponse instanceof com.disney.wdpro.photopasscommons.ext.m.c) {
            this.vpwSuccessLiveData.setValue(((com.disney.wdpro.photopasscommons.ext.m.c) vpwResponse).a());
            return;
        }
        if (!(vpwResponse instanceof com.disney.wdpro.photopasscommons.ext.m.a)) {
            if (!(vpwResponse instanceof com.disney.wdpro.photopasscommons.ext.m.b)) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        com.disney.wdpro.photopasscommons.ext.m.a aVar = (com.disney.wdpro.photopasscommons.ext.m.a) vpwResponse;
        Throwable thA = aVar.a();
        if (thA != null) {
            thA.getMessage();
        }
        r0<String> r0Var = this.vpwErrorLiveData;
        Throwable thA2 = aVar.a();
        if (thA2 == null || (message = thA2.getMessage()) == null) {
            message = "Error VPW Response in Gallery";
        }
        r0Var.setValue(message);
    }

    private final void sendFamilyFriendsFilterAnalytics() {
        com.disney.wdpro.analytics.m mVarD = new com.disney.wdpro.analytics.m.a(((PhotoPassFilterOptions) getCurrentFilterOptions().getValue()).getOnlyMine().length() == 0 ? AnalyticsTrackActions.TRACK_ACTION_INCLUDE_FAMILY_FRIENDS : AnalyticsTrackActions.TRACK_ACTION_HIDE_FAMILY_FRIENDS).c("link.category", AnalyticsTrackActions.PHOTOPASS_CATEGORY).d();
        this.analyticsHelper.l(mVarD);
        this.analyticsHelper.d(AnalyticsTrackActions.TRACK_STATE_PHOTO_PASS_HOME, GalleryViewModel.class.getSimpleName(), mVarD.b());
    }

    public final void addMissingLocationFilterIfNeeded() {
        List locations = ((PhotoPassFilterOptions) getCurrentFilterOptions().getValue()).getLocations();
        if (locations == null) {
            locations = CollectionsKt.emptyList();
        }
        List<PhotoPassFilterLocation> locationsAvailable = getLocationsAvailable();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(locationsAvailable, 10));
        Iterator<T> it = locationsAvailable.iterator();
        while (it.hasNext()) {
            arrayList.add(((PhotoPassFilterLocation) it.next()).getId());
        }
        Set set = CollectionsKt.toSet(arrayList);
        List<PhotoPassFilterLocation> list = locations;
        for (PhotoPassFilterLocation photoPassFilterLocation : list) {
            if (!set.contains(photoPassFilterLocation.getId())) {
                this._locationsAvailable.add(photoPassFilterLocation);
            }
        }
        if (this._locationsAvailable.size() == 1) {
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    if (Intrinsics.areEqual(((PhotoPassFilterLocation) it2.next()).getId(), ((PhotoPassFilterLocation) CollectionsKt.first(this._locationsAvailable)).getId())) {
                        return;
                    }
                }
            }
            this._locationsAvailable.clear();
        }
    }

    public final void applyFilter() {
        Boolean boolValueOf = this._sortSelected.getValue() == null ? null : Boolean.valueOf(this._sortSelected.getValue() == PhotoPassFilterSort.NEWEST_FIRST);
        SnapshotStateList<PhotoPassFilterLocation> snapshotStateList = this._locationsAvailable;
        ArrayList arrayList = new ArrayList();
        for (Object obj : snapshotStateList) {
            if (((PhotoPassFilterLocation) obj).isSelected()) {
                arrayList.add(obj);
            }
        }
        this._currentFilterOptions.setValue(PhotoPassFilterOptions.copy$default((PhotoPassFilterOptions) getCurrentFilterOptions().getValue(), boolValueOf, (String) null, arrayList, false, 10, (Object) null));
        saveFilterOptions();
        handleToolbarLocationAndSortVisibility();
        r0<List<MediaItemUI>> r0Var = this._mediasFiltered;
        PhotoPassGalleryInAppFiltering photoPassGalleryInAppFiltering = this.galleryInAppFiltering;
        List<PhotoPassFilterLocation> locations = ((PhotoPassFilterOptions) getCurrentFilterOptions().getValue()).getLocations();
        if (locations == null) {
            locations = CollectionsKt.emptyList();
        }
        photoPassGalleryInAppFiltering.filterByLocations(locations);
        PhotoPassFilterSort.Companion companion = PhotoPassFilterSort.INSTANCE;
        Boolean showNewestFirst = ((PhotoPassFilterOptions) getCurrentFilterOptions().getValue()).getShowNewestFirst();
        r0Var.setValue(photoPassGalleryInAppFiltering.sortMedias(companion.toFilterSortValue(showNewestFirst != null ? showNewestFirst.booleanValue() : companion.toBoolValue(companion.getDEFAULT_VALUE()))));
    }

    public final void clickedFilterLocation(@NotNull PhotoPassFilterLocation locationClicked) {
        Intrinsics.checkNotNullParameter(locationClicked, "locationClicked");
        androidx.compose.runtime.snapshots.b bVarO = androidx.compose.runtime.snapshots.g.a.o(androidx.compose.runtime.snapshots.g.e, (Function1) null, (Function1) null, 3, (Object) null);
        try {
            androidx.compose.runtime.snapshots.g gVarL = bVarO.l();
            try {
                if (Intrinsics.areEqual(locationClicked.getId(), PhotoPassFilterLocation.Companion.getDEFAULT_FILTER_LOCATION().getId())) {
                    SnapshotStateList<PhotoPassFilterLocation> snapshotStateList = this._locationsAvailable;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(snapshotStateList, 10));
                    for (PhotoPassFilterLocation photoPassFilterLocation : snapshotStateList) {
                        arrayList.add(Intrinsics.areEqual(photoPassFilterLocation.getId(), PhotoPassFilterLocation.Companion.getDEFAULT_FILTER_LOCATION().getId()) ? PhotoPassFilterLocation.copy$default(photoPassFilterLocation, (String) null, (String) null, true, 3, (Object) null) : PhotoPassFilterLocation.copy$default(photoPassFilterLocation, (String) null, (String) null, false, 3, (Object) null));
                    }
                    this._locationsAvailable.clear();
                    this._locationsAvailable.addAll(arrayList);
                } else {
                    Iterator it = this._locationsAvailable.iterator();
                    int i = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i = -1;
                            break;
                        } else if (Intrinsics.areEqual(((PhotoPassFilterLocation) it.next()).getId(), locationClicked.getId())) {
                            break;
                        } else {
                            i++;
                        }
                    }
                    if (i != -1) {
                        this._locationsAvailable.set(i, PhotoPassFilterLocation.copy$default(locationClicked, (String) null, (String) null, !locationClicked.isSelected(), 3, (Object) null));
                        SnapshotStateList<PhotoPassFilterLocation> snapshotStateList2 = this._locationsAvailable;
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : snapshotStateList2) {
                            if (!Intrinsics.areEqual(((PhotoPassFilterLocation) obj).getId(), PhotoPassFilterLocation.Companion.getDEFAULT_FILTER_LOCATION().getId())) {
                                arrayList2.add(obj);
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            Iterator it2 = arrayList2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (!((PhotoPassFilterLocation) it2.next()).isSelected()) {
                                        unSelectLocationFilter(PhotoPassFilterLocation.Companion.getDEFAULT_FILTER_LOCATION(), false);
                                        break;
                                    }
                                }
                            }
                        }
                        clickedFilterLocation(PhotoPassFilterLocation.Companion.getDEFAULT_FILTER_LOCATION());
                        break;
                    }
                    Unit unit = Unit.INSTANCE;
                }
                bVarO.s(gVarL);
                bVarO.C().a();
                bVarO.d();
            } catch (Throwable th) {
                bVarO.s(gVarL);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                bVarO.d();
                throw th3;
            }
        }
    }

    public final void fetchScreenInfo() {
        CBPhotopassGalleryScreenDocument document = this.galleryScreenDocument.getDocument();
        if (document != null) {
            this._galleryScreenInfo.setValue(document);
        }
    }

    @NotNull
    public final StateFlow<PhotoPassFilterOptions> getCurrentFilterOptions() {
        return this._currentFilterOptions;
    }

    @NotNull
    public final r0<String> getEntitlementErrorLiveData() {
        return this.entitlementErrorLiveData;
    }

    @NotNull
    public final r0<List<EntitlementUI>> getEntitlementSuccessLiveData() {
        return this.entitlementSuccessLiveData;
    }

    @NotNull
    public final androidx.lifecycle.m0<Boolean> getFilterDrawerState() {
        return this._filterDrawerState;
    }

    @NotNull
    public final androidx.lifecycle.m0<PhotoPassGalleryButtonsState> getGalleryButtonsState() {
        return this._galleryButtonsState;
    }

    @NotNull
    public final r0<String> getGalleryErrorLiveData() {
        return this.galleryErrorLiveData;
    }

    @NotNull
    public final androidx.lifecycle.m0<CBPhotopassGalleryScreenDocument> getGalleryScreenInfo() {
        return this._galleryScreenInfo;
    }

    @NotNull
    public final r0<GalleryUIModel> getGallerySuccessLiveData() {
        return this.gallerySuccessLiveData;
    }

    @NotNull
    public final f2 getGuestMedia(@NotNull PhotoPassFilterOptions filterOptions, @NotNull PhotoPassCacheRequestAction cacheAction) {
        Intrinsics.checkNotNullParameter(filterOptions, "filterOptions");
        Intrinsics.checkNotNullParameter(cacheAction, "cacheAction");
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00821(filterOptions, cacheAction, null), 3, (Object) null);
    }

    @NotNull
    public final f2 getGuestMediaAndEntitlements(@NotNull PhotoPassCacheRequestAction cacheAction) {
        Intrinsics.checkNotNullParameter(cacheAction, "cacheAction");
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00831(cacheAction, null), 3, (Object) null);
    }

    @NotNull
    public final f2 getGuestMediaAndVPW(@NotNull PhotoPassFilterOptions filterOptions, @NotNull PhotoPassCacheRequestAction cacheAction) {
        Intrinsics.checkNotNullParameter(filterOptions, "filterOptions");
        Intrinsics.checkNotNullParameter(cacheAction, "cacheAction");
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00841(filterOptions, cacheAction, null), 3, (Object) null);
    }

    @NotNull
    public final List<PhotoPassFilterLocation> getLocationsAvailable() {
        return this._locationsAvailable;
    }

    @NotNull
    public final androidx.lifecycle.m0<List<MediaItemUI>> getMediasFiltered() {
        return this._mediasFiltered;
    }

    @NotNull
    public final androidx.lifecycle.m0<Boolean> getNavigateToVPW() {
        return this.navigateToVPW;
    }

    @NotNull
    public final androidx.lifecycle.m0<PhotoPassModalUIState<CBOverflowMenuV1>> getOverflowMenuState() {
        return this._overflowMenuState;
    }

    @NotNull
    public final androidx.lifecycle.m0<Boolean> getShowLoader() {
        return this._showLoader;
    }

    @NotNull
    public final StateFlow<Boolean> getShowToolbarLocationsFiltered() {
        return this._showToolbarLocationsFiltered;
    }

    @NotNull
    public final androidx.lifecycle.m0<PhotoPassFilterSort> getSortSelected() {
        return this._sortSelected;
    }

    @NotNull
    public final f2 getVirtualPreviewWallItems(@NotNull PhotoPassCacheRequestAction cacheAction) {
        Intrinsics.checkNotNullParameter(cacheAction, "cacheAction");
        return kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00851(cacheAction, null), 3, (Object) null);
    }

    @NotNull
    public final r0<String> getVpwErrorLiveData() {
        return this.vpwErrorLiveData;
    }

    @NotNull
    public final r0<List<AttractionPreviewWall>> getVpwSuccessLiveData() {
        return this.vpwSuccessLiveData;
    }

    public final void handleButtonsState(int mediasLength) {
        if (mediasLength > 0) {
            this._galleryButtonsState.setValue(new PhotoPassGalleryButtonsState(true, true));
        } else {
            this._galleryButtonsState.setValue(new PhotoPassGalleryButtonsState(Intrinsics.areEqual(((PhotoPassFilterOptions) getCurrentFilterOptions().getValue()).getOnlyMine(), PhotoPassExtensionsUtils.FILTER_ITEM_OWN_ID), false));
        }
    }

    public final void handleSortAndFilterDrawerVisibility(boolean show) {
        this._filterDrawerState.setValue(Boolean.valueOf(show));
    }

    public final void hideOverflowMenu() {
        this._overflowMenuState.setValue(PhotoPassModalUIState.Hide.INSTANCE);
    }

    public final void initPhotoPassFilterOptions() {
        PhotoPassFilterOptions photoPassFilterOptionsDefaultFilterOptions;
        String string = this.sharedPrefs.getString(PhotoPassExtensionsUtils.GUEST_FILTER_OPTIONS, "");
        zm0.d0<PhotoPassFilterOptions> d0Var = this._currentFilterOptions;
        if (string == null || string.length() == 0) {
            this._sortSelected.setValue((Object) null);
            photoPassFilterOptionsDefaultFilterOptions = PhotoPassExtensionsUtils.defaultFilterOptions(this.servicesConfig.getParkAffiliation());
        } else {
            try {
                Gson gson = this.gson;
                if (gson == null) {
                    gson.fromJson(string, PhotoPassFilterOptions.class);
                } else {
                    GsonInstrumentation.fromJson(gson, string, PhotoPassFilterOptions.class);
                }
                photoPassFilterOptionsDefaultFilterOptions = PhotoPassFilterOptions.copy$default((PhotoPassFilterOptions) getCurrentFilterOptions().getValue(), (Boolean) null, friendsFamilyIncluded, (List) null, false, 13, (Object) null);
            } catch (JsonSyntaxException unused) {
                this._sortSelected.setValue((Object) null);
                photoPassFilterOptionsDefaultFilterOptions = PhotoPassExtensionsUtils.defaultFilterOptions(this.servicesConfig.getParkAffiliation());
            }
        }
        d0Var.setValue(photoPassFilterOptionsDefaultFilterOptions);
        handleToolbarLocationAndSortVisibility();
    }

    public final void navigateToVPW() {
        this._navigateToVPW.setValue(Boolean.TRUE);
    }

    public final void resetFilter(boolean keepFamilyAndFriendsValue) {
        this._sortSelected.setValue((Object) null);
        unSelectAllLocationFilter(false);
        if (!keepFamilyAndFriendsValue) {
            friendsFamilyIncluded = "";
            this._currentFilterOptions.setValue(PhotoPassFilterOptions.copy$default((PhotoPassFilterOptions) getCurrentFilterOptions().getValue(), (Boolean) null, "", (List) null, false, 13, (Object) null));
        }
        applyFilter();
    }

    public final void saveFilterOptions() {
        SharedPreferences.Editor editorEdit = this.sharedPrefs.edit();
        Gson gson = this.gson;
        Object value = getCurrentFilterOptions().getValue();
        editorEdit.putString(PhotoPassExtensionsUtils.GUEST_FILTER_OPTIONS, gson == null ? gson.toJson(value) : GsonInstrumentation.toJson(gson, value));
        editorEdit.apply();
    }

    public final void selectFilterLocations(@NotNull List<PhotoPassFilterLocation> locations) {
        Object next;
        Intrinsics.checkNotNullParameter(locations, "locations");
        androidx.compose.runtime.snapshots.b bVarO = androidx.compose.runtime.snapshots.g.a.o(androidx.compose.runtime.snapshots.g.e, (Function1) null, (Function1) null, 3, (Object) null);
        try {
            androidx.compose.runtime.snapshots.g gVarL = bVarO.l();
            try {
                int i = 0;
                for (Object obj : this._locationsAvailable) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    PhotoPassFilterLocation photoPassFilterLocation = (PhotoPassFilterLocation) obj;
                    SnapshotStateList<PhotoPassFilterLocation> snapshotStateList = this._locationsAvailable;
                    Iterator<T> it = locations.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((PhotoPassFilterLocation) next).getId(), photoPassFilterLocation.getId()));
                    snapshotStateList.set(i, PhotoPassFilterLocation.copy$default(photoPassFilterLocation, (String) null, (String) null, next != null, 3, (Object) null));
                    i = i2;
                }
                Unit unit = Unit.INSTANCE;
                bVarO.s(gVarL);
                bVarO.C().a();
                bVarO.d();
            } catch (Throwable th) {
                bVarO.s(gVarL);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                bVarO.d();
                throw th3;
            }
        }
    }

    public final void selectFilterSort(@NotNull PhotoPassFilterSort sort) {
        Intrinsics.checkNotNullParameter(sort, "sort");
        this._sortSelected.setValue(sort);
    }

    public final void sendPhotoPassMenuAnalytics(@Nullable CBAnalytics analytics) {
        if (analytics != null) {
            this.analyticsHelper.l(new com.disney.wdpro.analytics.m.a(analytics.getAction()).c("link.category", AnalyticsTrackActions.PHOTOPASS_CATEGORY).d());
        }
    }

    public final void showOverflowMenu() {
        CBPhotoGalleryScreen photoGalleryScreen;
        CBOverflowMenu overflowMenu;
        CBOverflowMenuV1 v1;
        CBPhotopassGalleryScreenDocument document = this.galleryScreenDocument.getDocument();
        if (document == null || (photoGalleryScreen = document.getPhotoGalleryScreen()) == null || (overflowMenu = photoGalleryScreen.getOverflowMenu()) == null || (v1 = overflowMenu.getV1()) == null) {
            return;
        }
        this._overflowMenuState.setValue(new PhotoPassModalUIState.Show(v1));
    }

    public final void toggleFamilyAndFriendsFilter() {
        friendsFamilyIncluded = friendsFamilyIncluded.length() == 0 ? PhotoPassExtensionsUtils.FILTER_ITEM_OWN_ID : "";
        this._currentFilterOptions.setValue(PhotoPassFilterOptions.copy$default((PhotoPassFilterOptions) getCurrentFilterOptions().getValue(), (Boolean) null, friendsFamilyIncluded, (List) null, false, 13, (Object) null));
        saveFilterOptions();
        this._showLoader.setValue(Boolean.TRUE);
        getGuestMediaAndEntitlements(PhotoPassCacheRequestAction.FORCE_INVALIDATE_CACHE);
        sendFamilyFriendsFilterAnalytics();
    }

    public final void unSelectAllLocationFilter(boolean applyFilter) {
        Iterator it = this._locationsAvailable.iterator();
        while (it.hasNext()) {
            ((PhotoPassFilterLocation) it.next()).setSelected(false);
        }
        if (applyFilter) {
            applyFilter();
        }
    }

    public final void unSelectLocationFilter(@NotNull PhotoPassFilterLocation location, boolean applyFilter) {
        Object next;
        Intrinsics.checkNotNullParameter(location, "location");
        Iterator it = this._locationsAvailable.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((PhotoPassFilterLocation) next).getId(), location.getId()));
        PhotoPassFilterLocation photoPassFilterLocation = (PhotoPassFilterLocation) next;
        if (photoPassFilterLocation != null) {
            photoPassFilterLocation.setSelected(false);
        }
        if (applyFilter) {
            applyFilter();
        }
    }

    public final void unSelectSortFilter() {
        this._sortSelected.setValue((Object) null);
        applyFilter();
    }
}
