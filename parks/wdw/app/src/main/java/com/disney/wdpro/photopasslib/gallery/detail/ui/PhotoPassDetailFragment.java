package com.disney.wdpro.photopasslib.gallery.detail.ui;

import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.lifecycle.z0;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.photopasslib.ActivationParams;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.analytics.AnalyticsTrackActions;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensActivity;
import com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider;
import com.disney.wdpro.photopasslib.domain.EntitlementStatus;
import com.disney.wdpro.photopasslib.domain.EntitlementUI;
import com.disney.wdpro.photopasslib.download.DownloadMediaWorker;
import com.disney.wdpro.photopasslib.gallery.detail.ui.manager.PhotoPassServicesAnalyticsManager;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaItemUI;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaResolution;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaType;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaWorker;
import com.disney.wdpro.photopasslib.gallery.ui.model.UIDisplayState;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.playback.PlayerUiEvent;
import com.disney.wdpro.photopasslib.ui.playback.PlayerUiState;
import com.disney.wdpro.photopasslib.ui.playback.PlayerViewModel;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBanner;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerHelper;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassNewRelic;
import com.disney.wdpro.photopasslib.ui.view.ScalableImageView;
import com.disney.wdpro.photopasslib.ui.view.VideoCardView;
import com.disney.wdpro.photopasslib.ui.view.VideoControlsView;
import com.disney.wdpro.photopasslib.ui.view.VideoPlayerListener;
import com.disney.wdpro.photopasslib.util.AnalyticsReportingUtil;
import com.disney.wdpro.photopasslib.util.PhotoPassEdgeToEdgeExt;
import com.disney.wdpro.support.views.GlueTextView;
import com.disney.wdpro.support.views.HyperionButton;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000Ä\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 ×\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0006Ø\u0001×\u0001Ù\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0005J\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0005J\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u0005J\u0011\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010\u0005J\u000f\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010\u0005J\u0017\u0010)\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u001cH\u0002¢\u0006\u0004\b)\u0010\u001fJ\u000f\u0010*\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010\u0005J\u000f\u0010+\u001a\u00020\bH\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\u00062\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J\u001f\u00104\u001a\u0002032\u0006\u0010.\u001a\u00020-2\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0006H\u0002¢\u0006\u0004\b6\u0010\u0005J\u0017\u00109\u001a\u00020\u00062\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\u00062\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b;\u0010:J#\u0010?\u001a\u00020\u00062\b\b\u0002\u0010=\u001a\u00020<2\b\b\u0002\u0010>\u001a\u00020<H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020\u00062\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\bA\u0010BJ\u0017\u0010E\u001a\u00020\u00062\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bE\u0010FJ\u0019\u0010I\u001a\u00020\u00062\b\u0010H\u001a\u0004\u0018\u00010GH\u0016¢\u0006\u0004\bI\u0010JJ-\u0010P\u001a\u0004\u0018\u00010O2\u0006\u0010L\u001a\u00020K2\b\u0010N\u001a\u0004\u0018\u00010M2\b\u0010H\u001a\u0004\u0018\u00010GH\u0016¢\u0006\u0004\bP\u0010QJ\u0019\u0010R\u001a\u00020\u00062\b\u0010H\u001a\u0004\u0018\u00010GH\u0016¢\u0006\u0004\bR\u0010JJ!\u0010T\u001a\u00020\u00062\u0006\u0010S\u001a\u00020O2\b\u0010H\u001a\u0004\u0018\u00010GH\u0016¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\u0006H\u0016¢\u0006\u0004\bV\u0010\u0005J\u000f\u0010W\u001a\u00020\u0006H\u0016¢\u0006\u0004\bW\u0010\u0005J\u000f\u0010X\u001a\u00020\u0006H\u0016¢\u0006\u0004\bX\u0010\u0005J-\u0010_\u001a\u00020\u00062\u0006\u0010Z\u001a\u00020Y2\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u001c0[2\u0006\u0010^\u001a\u00020]H\u0016¢\u0006\u0004\b_\u0010`J\u0017\u0010c\u001a\u00020\u00062\u0006\u0010b\u001a\u00020aH\u0016¢\u0006\u0004\bc\u0010dJ\u0017\u0010e\u001a\u00020\u00062\u0006\u0010b\u001a\u00020aH\u0016¢\u0006\u0004\be\u0010dJ\u000f\u0010f\u001a\u00020\u001cH\u0016¢\u0006\u0004\bf\u0010gR\u001b\u0010l\u001a\u00020Y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR\u001b\u0010o\u001a\u00020Y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bm\u0010i\u001a\u0004\bn\u0010kR\u001b\u00102\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bp\u0010i\u001a\u0004\bq\u0010rR!\u0010x\u001a\b\u0012\u0004\u0012\u00020t0s8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bu\u0010i\u001a\u0004\bv\u0010wR\u001b\u0010}\u001a\u00020y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bz\u0010i\u001a\u0004\b{\u0010|R\u001e\u0010\u0082\u0001\u001a\u00020~8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0004\b\u007f\u0010i\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R \u0010\u0087\u0001\u001a\u00030\u0083\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0084\u0001\u0010i\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0017\u0010\u0088\u0001\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0017\u0010\u008a\u0001\u001a\u00020Y8\u0002X\u0082D¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001a\u0010\u008d\u0001\u001a\u00030\u008c\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001a\u0010\u0090\u0001\u001a\u00030\u008f\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001a\u0010\u0093\u0001\u001a\u00030\u0092\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0019\u0010\u0095\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0019\u0010\u0097\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0096\u0001R\u001b\u0010\u0098\u0001\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R*\u0010\u009b\u0001\u001a\u00030\u009a\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001\"\u0006\b\u009f\u0001\u0010 \u0001R*\u0010¢\u0001\u001a\u00030¡\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¢\u0001\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001R*\u0010©\u0001\u001a\u00030¨\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0006\b\u00ad\u0001\u0010®\u0001R*\u0010°\u0001\u001a\u00030¯\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b°\u0001\u0010±\u0001\u001a\u0006\b²\u0001\u0010³\u0001\"\u0006\b´\u0001\u0010µ\u0001R\u001a\u0010·\u0001\u001a\u00030¶\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R\u001a\u0010º\u0001\u001a\u00030¹\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R\u0019\u0010¼\u0001\u001a\u00020O8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R\u001a\u0010¿\u0001\u001a\u00030¾\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001R\u001a\u0010Á\u0001\u001a\u00030¾\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÁ\u0001\u0010À\u0001R\u001a\u0010Â\u0001\u001a\u00030¾\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÂ\u0001\u0010À\u0001R\u001a\u0010Ã\u0001\u001a\u00030¾\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÃ\u0001\u0010À\u0001R\u001a\u0010Å\u0001\u001a\u00030Ä\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R\u001a\u0010È\u0001\u001a\u00030Ç\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÈ\u0001\u0010É\u0001R\u001a\u0010Ê\u0001\u001a\u00030¹\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÊ\u0001\u0010»\u0001R\u001a\u0010Ì\u0001\u001a\u00030Ë\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÌ\u0001\u0010Í\u0001R\u001a\u0010Ï\u0001\u001a\u00030Î\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÏ\u0001\u0010Ð\u0001R\u001a\u0010Ò\u0001\u001a\u00030Ñ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÒ\u0001\u0010Ó\u0001R\u001a\u0010Ô\u0001\u001a\u00030¹\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÔ\u0001\u0010»\u0001R\u001a\u0010Õ\u0001\u001a\u00030Î\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÕ\u0001\u0010Ð\u0001R\u001a\u0010Ö\u0001\u001a\u00030Î\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÖ\u0001\u0010Ð\u0001¨\u0006Ú\u0001"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/detail/ui/PhotoPassDetailFragment;", "Lcom/disney/wdpro/commons/f;", "Lcom/disney/wdpro/support/permissions/s;", "Lcom/disney/wdpro/photopasslib/ui/view/VideoPlayerListener;", "<init>", "()V", "", "observePlayerState", "", "isCurrentPage", "handlePageVisibility", "(Z)V", "Lcom/disney/wdpro/photopasslib/ui/playback/PlayerUiState;", "state", "renderPlayerState", "(Lcom/disney/wdpro/photopasslib/ui/playback/PlayerUiState;)V", "showVideoControlUI", "hideControlUI", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/UIDisplayState;", "uiDisplayState", "processUiDisplayState", "(Lcom/disney/wdpro/photopasslib/gallery/ui/model/UIDisplayState;)V", "showDownloadButton", "showActivationButton", "setupImageZoom", "pauseVideoCard", "setupClickListeners", "setupPhotoGiftsButton", "", "url", "openShutterfly", "(Ljava/lang/String;)V", "launchExternalUrl", "(Ljava/lang/String;)Z", "applyShutterflyButtonStyle", "Landroid/graphics/drawable/Drawable;", "buildPortraitShutterflyLogo", "()Landroid/graphics/drawable/Drawable;", "downloadMediaValidation", "observeDownloadWork", "trackAction", "sendAnalyticsMetadata", "sendAnalyticsStateContext", "requestPermission", "()Z", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/PhotoPassDetailFragment$MediaDialogResolution;", "mediaDialogRes", "downloadMediaRequest", "(Lcom/disney/wdpro/photopasslib/gallery/detail/ui/PhotoPassDetailFragment$MediaDialogResolution;)V", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaItemUI;", PhotoPassDetailViewActivity.MEDIA_ITEM_UI, "Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaWorker;", "buildDownloadData", "(Lcom/disney/wdpro/photopasslib/gallery/detail/ui/PhotoPassDetailFragment$MediaDialogResolution;Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaItemUI;)Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaWorker;", "onCancel", "Landroidx/work/s0;", "workInfo", "onSuccess", "(Landroidx/work/s0;)V", "onFailure", "", "downloadedBytes", "totalBytes", "updateDownloadProgressContainer", "(JJ)V", "showDownloadMediaPrompt", "(Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaItemUI;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onPlayClicked", "onPauseClicked", "onDestroyView", "", "requestCode", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "Lcn/f;", ARPlusLensActivity.PERMISSION_PARAM_ID, "granted", "(Lcn/f;)V", "denied", "getAnalyticsPageName", "()Ljava/lang/String;", "mediaItemListSize$delegate", "Lkotlin/Lazy;", "getMediaItemListSize", "()I", "mediaItemListSize", "mediaItemPosition$delegate", "getMediaItemPosition", "mediaItemPosition", "mediaItemUI$delegate", "getMediaItemUI", "()Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaItemUI;", "", "Lcom/disney/wdpro/photopasslib/domain/EntitlementUI;", "entitlements$delegate", "getEntitlements", "()Ljava/util/List;", PhotoPassDetailViewActivity.KEY_ENTITLEMENTS, "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/DetailFragmentViewModel;", "detailFragmentViewModel$delegate", "getDetailFragmentViewModel", "()Lcom/disney/wdpro/photopasslib/gallery/detail/ui/DetailFragmentViewModel;", "detailFragmentViewModel", "Lcom/disney/wdpro/photopasslib/ui/playback/PlayerViewModel;", "playerViewModel$delegate", "getPlayerViewModel", "()Lcom/disney/wdpro/photopasslib/ui/playback/PlayerViewModel;", "playerViewModel", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/DetailActivityViewModel;", "activityViewModel$delegate", "getActivityViewModel", "()Lcom/disney/wdpro/photopasslib/gallery/detail/ui/DetailActivityViewModel;", "activityViewModel", "permissionRequested", "Lcn/f;", "REQUEST_STORAGE_FOR_SAVE", "I", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/PhotoPassDetailActions;", "detailActions", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/PhotoPassDetailActions;", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/PhotoPassDetailFragment$MediaGuestAction;", "guestAction", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/PhotoPassDetailFragment$MediaGuestAction;", "Landroidx/work/t0;", "workManager", "Landroidx/work/t0;", "wasPlaying", "Z", "isPlayerAttached", "mediaMetadata", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaWorker;", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "bannerHelper", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "getBannerHelper", "()Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "setBannerHelper", "(Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;)V", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/manager/PhotoPassServicesAnalyticsManager;", "photoPassServicesAnalyticsManagerImpl", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/manager/PhotoPassServicesAnalyticsManager;", "getPhotoPassServicesAnalyticsManagerImpl", "()Lcom/disney/wdpro/photopasslib/gallery/detail/ui/manager/PhotoPassServicesAnalyticsManager;", "setPhotoPassServicesAnalyticsManagerImpl", "(Lcom/disney/wdpro/photopasslib/gallery/detail/ui/manager/PhotoPassServicesAnalyticsManager;)V", "Lcom/disney/wdpro/photopasslib/ui/view/ScalableImageView;", "currentMedia", "Lcom/disney/wdpro/photopasslib/ui/view/ScalableImageView;", "Landroid/widget/LinearLayout;", "detailButtonsContainer", "Landroid/widget/LinearLayout;", "detailBaseLayout", "Landroid/view/View;", "Lcom/disney/wdpro/support/views/GlueTextView;", "btnPurchase", "Lcom/disney/wdpro/support/views/GlueTextView;", "btnDownload", "btnPhotoGifts", "btnMore", "Lcom/disney/wdpro/photopasslib/ui/view/VideoControlsView;", "videoControlsView", "Lcom/disney/wdpro/photopasslib/ui/view/VideoControlsView;", "Lcom/disney/wdpro/photopasslib/ui/view/VideoCardView;", "videoCardView", "Lcom/disney/wdpro/photopasslib/ui/view/VideoCardView;", "downloadProgressContainer", "Landroid/widget/ProgressBar;", "downloadProgressBar", "Landroid/widget/ProgressBar;", "Landroid/widget/ImageButton;", "cancelDownloadButton", "Landroid/widget/ImageButton;", "Landroid/widget/TextView;", "downloadPercentTextView", "Landroid/widget/TextView;", "downloadCompleteToast", "downloadCompleteToastDismiss", "dismissButton", "Companion", "MediaGuestAction", "MediaDialogResolution", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nPhotoPassDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassDetailFragment.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/PhotoPassDetailFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Uri.kt\nandroidx/core/net/UriKt\n+ 5 OneTimeWorkRequest.kt\nandroidx/work/OneTimeWorkRequestKt\n+ 6 Data.kt\nandroidx/work/DataKt\n+ 7 ColorDrawable.kt\nandroidx/core/graphics/drawable/ColorDrawableKt\n+ 8 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt\n+ 9 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt$getViewModel$2\n+ 10 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt$getViewModel$1\n*L\n1#1,921:1\n774#2:922\n865#2,2:923\n1563#2:925\n1634#2,3:926\n295#2,2:948\n295#2,2:950\n1#3:929\n29#4:930\n105#5:931\n31#6,5:932\n27#7:937\n32#8,3:938\n35#8:942\n23#8,3:943\n26#8:947\n32#9:941\n23#10:946\n*S KotlinDebug\n*F\n+ 1 PhotoPassDetailFragment.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/PhotoPassDetailFragment\n*L\n279#1:922\n279#1:923,2\n279#1:925\n279#1:926,3\n575#1:948,2\n701#1:950,2\n658#1:930\n750#1:931\n752#1:932,5\n849#1:937\n125#1:938,3\n125#1:942\n129#1:943,3\n129#1:947\n125#1:941\n129#1:946\n*E\n"})
public final class PhotoPassDetailFragment extends com.disney.wdpro.commons.f implements com.disney.wdpro.support.permissions.s, VideoPlayerListener {

    @NotNull
    public static final String EXPIRATION_DATE_FORMAT = "MMMM dd, yyyy";

    @Inject
    public PhotoPassBannerHelper bannerHelper;
    private GlueTextView btnDownload;
    private GlueTextView btnMore;
    private GlueTextView btnPhotoGifts;
    private GlueTextView btnPurchase;
    private ImageButton cancelDownloadButton;
    private ScalableImageView currentMedia;
    private PhotoPassDetailActions detailActions;
    private View detailBaseLayout;
    private LinearLayout detailButtonsContainer;
    private ImageButton dismissButton;
    private LinearLayout downloadCompleteToast;
    private ImageButton downloadCompleteToastDismiss;
    private TextView downloadPercentTextView;
    private ProgressBar downloadProgressBar;
    private LinearLayout downloadProgressContainer;
    private MediaGuestAction guestAction;
    private boolean isPlayerAttached;

    @Nullable
    private MediaWorker mediaMetadata;

    @Inject
    public PhotoPassServicesAnalyticsManager photoPassServicesAnalyticsManagerImpl;

    @Inject
    public com.disney.wdpro.commons.x time;
    private VideoCardView videoCardView;
    private VideoControlsView videoControlsView;

    @Inject
    public u1.c viewModelFactory;
    private boolean wasPlaying;
    private androidx.work.t0 workManager;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: mediaItemListSize$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mediaItemListSize = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.d0
        public final Object invoke() {
            return Integer.valueOf(PhotoPassDetailFragment.mediaItemListSize_delegate$lambda$0(this.a));
        }
    });

    /* JADX INFO: renamed from: mediaItemPosition$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mediaItemPosition = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.e0
        public final Object invoke() {
            return Integer.valueOf(PhotoPassDetailFragment.mediaItemPosition_delegate$lambda$0(this.a));
        }
    });

    /* JADX INFO: renamed from: mediaItemUI$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mediaItemUI = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.f0
        public final Object invoke() {
            return PhotoPassDetailFragment.mediaItemUI_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: entitlements$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy entitlements = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.g0
        public final Object invoke() {
            return PhotoPassDetailFragment.entitlements_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: detailFragmentViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy detailFragmentViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.i0
        public final Object invoke() {
            return PhotoPassDetailFragment.detailFragmentViewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: playerViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy playerViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.j0
        public final Object invoke() {
            return PhotoPassDetailFragment.playerViewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: activityViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy activityViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.k0
        public final Object invoke() {
            return PhotoPassDetailFragment.activityViewModel_delegate$lambda$0(this.a);
        }
    });

    @NotNull
    private final cn.f permissionRequested = cn.f.STORAGE;
    private final int REQUEST_STORAGE_FOR_SAVE = 10111;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/detail/ui/PhotoPassDetailFragment$Companion;", "", "<init>", "()V", "EXPIRATION_DATE_FORMAT", "", "newInstance", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/PhotoPassDetailFragment;", "params", "Landroid/os/Bundle;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPhotoPassDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassDetailFragment.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/PhotoPassDetailFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,921:1\n1#2:922\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PhotoPassDetailFragment newInstance(@NotNull Bundle params) {
            Intrinsics.checkNotNullParameter(params, "params");
            PhotoPassDetailFragment photoPassDetailFragment = new PhotoPassDetailFragment();
            photoPassDetailFragment.setArguments(params);
            return photoPassDetailFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/detail/ui/PhotoPassDetailFragment$MediaDialogResolution;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "MEDIUM_RES_OPTION", "HIGH_RES_OPTION", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private enum MediaDialogResolution {
        MEDIUM_RES_OPTION(0),
        HIGH_RES_OPTION(1);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final int value;

        MediaDialogResolution(int i) {
            this.value = i;
        }

        @NotNull
        public static EnumEntries<MediaDialogResolution> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/detail/ui/PhotoPassDetailFragment$MediaGuestAction;", "", "<init>", "(Ljava/lang/String;I)V", "SAVE_MEDIA", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum MediaGuestAction {
        SAVE_MEDIA;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<MediaGuestAction> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[MediaType.values().length];
            try {
                iArr[MediaType.PICTURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MediaType.VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MediaType.INVALID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[androidx.work.s0.c.values().length];
            try {
                iArr2[androidx.work.s0.c.ENQUEUED.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[androidx.work.s0.c.RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[androidx.work.s0.c.SUCCEEDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[androidx.work.s0.c.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[androidx.work.s0.c.BLOCKED.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[androidx.work.s0.c.CANCELLED.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailFragment$observePlayerState$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailFragment$observePlayerState$1", f = "PhotoPassDetailFragment.kt", i = {}, l = {314}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailFragment$observePlayerState$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailFragment$observePlayerState$1$1", f = "PhotoPassDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00201 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PhotoPassDetailFragment this$0;

            /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailFragment$observePlayerState$1$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailFragment$observePlayerState$1$1$1", f = "PhotoPassDetailFragment.kt", i = {}, l = {316}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C00211 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ PhotoPassDetailFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00211(PhotoPassDetailFragment photoPassDetailFragment, Continuation<? super C00211> continuation) {
                    super(2, continuation);
                    this.this$0 = photoPassDetailFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C00211(this.this$0, continuation);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
                public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        po0.h0<PlayerUiEvent> playerEvents = this.this$0.getPlayerViewModel().getPlayerEvents();
                        final PhotoPassDetailFragment photoPassDetailFragment = this.this$0;
                        po0.j jVar = new po0.j() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailFragment.observePlayerState.1.1.1.1
                            public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                                return emit((PlayerUiEvent) obj2, (Continuation<? super Unit>) continuation);
                            }

                            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                            public final Object emit(PlayerUiEvent playerUiEvent, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                                if (playerUiEvent instanceof PlayerUiEvent.ShowControls) {
                                    photoPassDetailFragment.showVideoControlUI();
                                    photoPassDetailFragment.getDetailFragmentViewModel().setDetailsCtasVisible(true);
                                } else {
                                    if (!(playerUiEvent instanceof PlayerUiEvent.HideControls)) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    photoPassDetailFragment.hideControlUI();
                                    if (photoPassDetailFragment.getPlayerViewModel().getHasStartedPlayback()) {
                                        VideoCardView videoCardView = photoPassDetailFragment.videoCardView;
                                        if (videoCardView == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("videoCardView");
                                            videoCardView = null;
                                        }
                                        videoCardView.hidePlayAndPause();
                                        photoPassDetailFragment.getDetailFragmentViewModel().setDetailsCtasVisible(false);
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        this.label = 1;
                        if (playerEvents.collect(jVar, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    throw new KotlinNothingValueException();
                }

                public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailFragment$observePlayerState$1$1$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailFragment$observePlayerState$1$1$2", f = "PhotoPassDetailFragment.kt", i = {}, l = {334}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ PhotoPassDetailFragment this$0;

                /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailFragment$observePlayerState$1$1$2$1, reason: invalid class name and collision with other inner class name */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                static final /* synthetic */ class C00231 implements po0.j, FunctionAdapter {
                    final /* synthetic */ PhotoPassDetailFragment $tmp0;

                    C00231(PhotoPassDetailFragment photoPassDetailFragment) {
                        this.$tmp0 = photoPassDetailFragment;
                    }

                    public final Object emit(PlayerUiState playerUiState, Continuation<? super Unit> continuation) {
                        Object objInvokeSuspend$renderPlayerState = AnonymousClass2.invokeSuspend$renderPlayerState(this.$tmp0, playerUiState, continuation);
                        return objInvokeSuspend$renderPlayerState == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvokeSuspend$renderPlayerState : Unit.INSTANCE;
                    }

                    public final boolean equals(Object obj) {
                        if ((obj instanceof po0.j) && (obj instanceof FunctionAdapter)) {
                            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                        }
                        return false;
                    }

                    public final Function<?> getFunctionDelegate() {
                        return new AdaptedFunctionReference(2, this.$tmp0, PhotoPassDetailFragment.class, "renderPlayerState", "renderPlayerState(Lcom/disney/wdpro/photopasslib/ui/playback/PlayerUiState;)V", 4);
                    }

                    public final int hashCode() {
                        return getFunctionDelegate().hashCode();
                    }

                    public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                        return emit((PlayerUiState) obj, (Continuation<? super Unit>) continuation);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass2(PhotoPassDetailFragment photoPassDetailFragment, Continuation<? super AnonymousClass2> continuation) {
                    super(2, continuation);
                    this.this$0 = photoPassDetailFragment;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final /* synthetic */ Object invokeSuspend$renderPlayerState(PhotoPassDetailFragment photoPassDetailFragment, PlayerUiState playerUiState, Continuation continuation) {
                    photoPassDetailFragment.renderPlayerState(playerUiState);
                    return Unit.INSTANCE;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass2(this.this$0, continuation);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
                public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow<PlayerUiState> uiState = this.this$0.getPlayerViewModel().getUiState();
                        C00231 c00231 = new C00231(this.this$0);
                        this.label = 1;
                        if (uiState.collect(c00231, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    throw new KotlinNothingValueException();
                }

                public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00201(PhotoPassDetailFragment photoPassDetailFragment, Continuation<? super C00201> continuation) {
                super(2, continuation);
                this.this$0 = photoPassDetailFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00201 c00201 = new C00201(this.this$0, continuation);
                c00201.L$0 = obj;
                return c00201;
            }

            public final Object invokeSuspend(Object obj) {
                kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00211(this.this$0, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass2(this.this$0, null), 3, (Object) null);
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhotoPassDetailFragment.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.lifecycle.e0 viewLifecycleOwner = PhotoPassDetailFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                androidx.lifecycle.u.b bVar = androidx.lifecycle.u.b.STARTED;
                C00201 c00201 = new C00201(PhotoPassDetailFragment.this, null);
                this.label = 1;
                if (z0.b(viewLifecycleOwner, bVar, c00201, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailFragment$observePlayerState$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailFragment$observePlayerState$2", f = "PhotoPassDetailFragment.kt", i = {}, l = {339}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailFragment$observePlayerState$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailFragment$observePlayerState$2$1", f = "PhotoPassDetailFragment.kt", i = {}, l = {340}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ PhotoPassDetailFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(PhotoPassDetailFragment photoPassDetailFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = photoPassDetailFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
            public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow<Integer> activePage = this.this$0.getPlayerViewModel().getActivePage();
                    final PhotoPassDetailFragment photoPassDetailFragment = this.this$0;
                    po0.j jVar = new po0.j() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailFragment.observePlayerState.2.1.1
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((Integer) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(Integer num, Continuation<? super Unit> continuation) {
                            boolean z = num != null && num.intValue() == photoPassDetailFragment.getMediaItemPosition();
                            VideoControlsView videoControlsView = null;
                            if (z && !photoPassDetailFragment.isPlayerAttached) {
                                photoPassDetailFragment.isPlayerAttached = true;
                                photoPassDetailFragment.getPlayerViewModel().setMedia(Uri.parse(photoPassDetailFragment.getMediaItemUI().getImageThumbUrl()));
                                VideoCardView videoCardView = photoPassDetailFragment.videoCardView;
                                if (videoCardView == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("videoCardView");
                                    videoCardView = null;
                                }
                                videoCardView.attachPlayer(photoPassDetailFragment.getPlayerViewModel().getPlayer());
                                VideoControlsView videoControlsView2 = photoPassDetailFragment.videoControlsView;
                                if (videoControlsView2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("videoControlsView");
                                } else {
                                    videoControlsView = videoControlsView2;
                                }
                                videoControlsView.attachPlayer(photoPassDetailFragment.getPlayerViewModel().getPlayer());
                            } else if (!z && photoPassDetailFragment.isPlayerAttached) {
                                photoPassDetailFragment.isPlayerAttached = false;
                                VideoCardView videoCardView2 = photoPassDetailFragment.videoCardView;
                                if (videoCardView2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("videoCardView");
                                    videoCardView2 = null;
                                }
                                videoCardView2.detachPlayer();
                                VideoControlsView videoControlsView3 = photoPassDetailFragment.videoControlsView;
                                if (videoControlsView3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("videoControlsView");
                                } else {
                                    videoControlsView = videoControlsView3;
                                }
                                videoControlsView.detachPlayer();
                                if (!photoPassDetailFragment.getPlayerViewModel().getWasPlayingBeforeRotating()) {
                                    photoPassDetailFragment.getPlayerViewModel().pause();
                                }
                            }
                            photoPassDetailFragment.handlePageVisibility(z);
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (activePage.collect(jVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhotoPassDetailFragment.this.new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.lifecycle.e0 viewLifecycleOwner = PhotoPassDetailFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                androidx.lifecycle.u.b bVar = androidx.lifecycle.u.b.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(PhotoPassDetailFragment.this, null);
                this.label = 1;
                if (z0.b(viewLifecycleOwner, bVar, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailFragment$onViewCreated$6, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailFragment$onViewCreated$6", f = "PhotoPassDetailFragment.kt", i = {}, l = {292}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass6 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailFragment$onViewCreated$6$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailFragment$onViewCreated$6$1", f = "PhotoPassDetailFragment.kt", i = {}, l = {293}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ PhotoPassDetailFragment this$0;

            /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailFragment$onViewCreated$6$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            static final /* synthetic */ class C00251 extends AdaptedFunctionReference implements Function2<UIDisplayState, Continuation<? super Unit>, Object>, SuspendFunction {
                C00251(Object obj) {
                    super(2, obj, PhotoPassDetailFragment.class, "processUiDisplayState", "processUiDisplayState(Lcom/disney/wdpro/photopasslib/gallery/ui/model/UIDisplayState;)V", 4);
                }

                public final Object invoke(UIDisplayState uIDisplayState, Continuation<? super Unit> continuation) {
                    return AnonymousClass1.invokeSuspend$processUiDisplayState((PhotoPassDetailFragment) ((AdaptedFunctionReference) this).receiver, uIDisplayState, continuation);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(PhotoPassDetailFragment photoPassDetailFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = photoPassDetailFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public static final /* synthetic */ Object invokeSuspend$processUiDisplayState(PhotoPassDetailFragment photoPassDetailFragment, UIDisplayState uIDisplayState, Continuation continuation) throws NoWhenBranchMatchedException {
                photoPassDetailFragment.processUiDisplayState(uIDisplayState);
                return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow<UIDisplayState> uiDisplayState = this.this$0.getDetailFragmentViewModel().getUiDisplayState();
                    C00251 c00251 = new C00251(this.this$0);
                    this.label = 1;
                    if (po0.k.l(uiDisplayState, c00251, this) == coroutine_suspended) {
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

        AnonymousClass6(Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhotoPassDetailFragment.this.new AnonymousClass6(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.lifecycle.e0 viewLifecycleOwner = PhotoPassDetailFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                androidx.lifecycle.u.b bVar = androidx.lifecycle.u.b.RESUMED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(PhotoPassDetailFragment.this, null);
                this.label = 1;
                if (z0.b(viewLifecycleOwner, bVar, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailFragment$onViewCreated$7, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailFragment$onViewCreated$7", f = "PhotoPassDetailFragment.kt", i = {}, l = {298}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass7 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailFragment$onViewCreated$7$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailFragment$onViewCreated$7$1", f = "PhotoPassDetailFragment.kt", i = {}, l = {302}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nPhotoPassDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassDetailFragment.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/PhotoPassDetailFragment$onViewCreated$7$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,921:1\n49#2:922\n51#2:926\n46#3:923\n51#3:925\n105#4:924\n*S KotlinDebug\n*F\n+ 1 PhotoPassDetailFragment.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/PhotoPassDetailFragment$onViewCreated$7$1\n*L\n300#1:922\n300#1:926\n300#1:923\n300#1:925\n300#1:924\n*E\n"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ PhotoPassDetailFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(PhotoPassDetailFragment photoPassDetailFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = photoPassDetailFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    final StateFlow<UIDisplayState> uiDisplayState = this.this$0.getDetailFragmentViewModel().getUiDisplayState();
                    po0.i iVarT = po0.k.t(new po0.i<Boolean>() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailFragment$onViewCreated$7$1$invokeSuspend$$inlined$map$1

                        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailFragment$onViewCreated$7$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 PhotoPassDetailFragment.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/PhotoPassDetailFragment$onViewCreated$7$1\n*L\n1#1,49:1\n50#2:50\n300#3:51\n*E\n"})
                        public static final class AnonymousClass2<T> implements po0.j {
                            final /* synthetic */ po0.j $this_unsafeFlow;

                            /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailFragment$onViewCreated$7$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                            @DebugMetadata(c = "com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailFragment$onViewCreated$7$1$invokeSuspend$$inlined$map$1$2", f = "PhotoPassDetailFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
                            public static final class AnonymousClass1 extends ContinuationImpl {
                                int I$0;
                                Object L$0;
                                Object L$1;
                                Object L$2;
                                Object L$3;
                                int label;
                                /* synthetic */ Object result;

                                public AnonymousClass1(Continuation continuation) {
                                    super(continuation);
                                }

                                public final Object invokeSuspend(Object obj) {
                                    this.result = obj;
                                    this.label |= Integer.MIN_VALUE;
                                    return AnonymousClass2.this.emit(null, this);
                                }
                            }

                            public AnonymousClass2(po0.j jVar) {
                                this.$this_unsafeFlow = jVar;
                            }

                            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                            public final Object emit(Object obj, Continuation continuation) {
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
                                Object obj2 = anonymousClass1.result;
                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                int i2 = anonymousClass1.label;
                                if (i2 == 0) {
                                    ResultKt.throwOnFailure(obj2);
                                    po0.j jVar = this.$this_unsafeFlow;
                                    Boolean boolBoxBoolean = Boxing.boxBoolean(((UIDisplayState) obj).getDetailCtasVisible());
                                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(jVar);
                                    anonymousClass1.I$0 = 0;
                                    anonymousClass1.label = 1;
                                    if (jVar.emit(boolBoxBoolean, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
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

                        public Object collect(po0.j jVar, Continuation continuation) {
                            Object objCollect = uiDisplayState.collect(new AnonymousClass2(jVar), continuation);
                            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                        }
                    });
                    final PhotoPassDetailFragment photoPassDetailFragment = this.this$0;
                    po0.j jVar = new po0.j() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailFragment.onViewCreated.7.1.2
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                            if (photoPassDetailFragment.getPlayerViewModel().getHasStartedPlayback()) {
                                photoPassDetailFragment.getPlayerViewModel().setControlVisible$photopass_release(z);
                                photoPassDetailFragment.getPlayerViewModel().onUserInteractionToggle();
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (iVarT.collect(jVar, this) == coroutine_suspended) {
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

        AnonymousClass7(Continuation<? super AnonymousClass7> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhotoPassDetailFragment.this.new AnonymousClass7(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.lifecycle.e0 viewLifecycleOwner = PhotoPassDetailFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                androidx.lifecycle.u.b bVar = androidx.lifecycle.u.b.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(PhotoPassDetailFragment.this, null);
                this.label = 1;
                if (z0.b(viewLifecycleOwner, bVar, anonymousClass1, this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final DetailActivityViewModel activityViewModel_delegate$lambda$0(PhotoPassDetailFragment photoPassDetailFragment) {
        androidx.fragment.app.r rVarRequireActivity = photoPassDetailFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        return (DetailActivityViewModel) v1.f(rVarRequireActivity, photoPassDetailFragment.getViewModelFactory()).a(DetailActivityViewModel.class);
    }

    private final void applyShutterflyButtonStyle() {
        AppCompatTextView appCompatTextView = null;
        if (getResources().getConfiguration().orientation != 2) {
            AppCompatTextView appCompatTextView2 = this.btnPhotoGifts;
            if (appCompatTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnPhotoGifts");
                appCompatTextView2 = null;
            }
            appCompatTextView2.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, buildPortraitShutterflyLogo(), (Drawable) null, (Drawable) null);
            return;
        }
        TextView textView = this.btnPhotoGifts;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnPhotoGifts");
            textView = null;
        }
        textView.setFreezesText(false);
        TextView textView2 = this.btnPhotoGifts;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnPhotoGifts");
            textView2 = null;
        }
        textView2.setText("");
        AppCompatTextView appCompatTextView3 = this.btnPhotoGifts;
        if (appCompatTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnPhotoGifts");
        } else {
            appCompatTextView = appCompatTextView3;
        }
        appCompatTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_shutterfly, 0, 0, 0);
    }

    private final MediaWorker buildDownloadData(MediaDialogResolution mediaDialogRes, MediaItemUI mediaItemUI) {
        String videoThumbnailUrl = mediaItemUI.getMediaType() == MediaType.VIDEO ? mediaItemUI.getVideoThumbnailUrl() : mediaItemUI.getImageThumbUrl();
        MediaDialogResolution mediaDialogResolution = MediaDialogResolution.HIGH_RES_OPTION;
        String mediaBaseUrl = mediaDialogRes == mediaDialogResolution ? mediaItemUI.getMediaBaseUrl() : mediaItemUI.getMediaMediumUrl();
        String value = (mediaDialogRes == mediaDialogResolution ? MediaResolution.BASE : MediaResolution.MEDIUM).getValue();
        String mediaId = mediaItemUI.getMediaId();
        String guestMediaId = mediaItemUI.getGuestMediaId();
        String mimeType = mediaItemUI.getMimeType();
        MediaType mediaType = mediaItemUI.getMediaType();
        MediaGuestAction mediaGuestAction = this.guestAction;
        if (mediaGuestAction == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guestAction");
            mediaGuestAction = null;
        }
        return new MediaWorker(mediaBaseUrl, videoThumbnailUrl, mediaId, guestMediaId, mimeType, value, mediaType, mediaGuestAction, mediaItemUI.getCaptureDate().getTime());
    }

    private final Drawable buildPortraitShutterflyLogo() {
        int iCoerceAtLeast;
        Drawable drawable = androidx.core.content.a.getDrawable(requireContext(), R.drawable.ic_shutterfly);
        if (drawable == null) {
            return null;
        }
        Drawable drawable2 = androidx.core.content.a.getDrawable(requireContext(), R.drawable.ic_ezprints);
        return (drawable2 == null || (iCoerceAtLeast = RangesKt.coerceAtLeast((drawable2.getIntrinsicHeight() - drawable.getIntrinsicHeight()) / 2, 0)) <= 0) ? drawable : new InsetDrawable(drawable, 0, iCoerceAtLeast, 0, iCoerceAtLeast);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DetailFragmentViewModel detailFragmentViewModel_delegate$lambda$0(PhotoPassDetailFragment photoPassDetailFragment) {
        return (DetailFragmentViewModel) v1.d(photoPassDetailFragment, photoPassDetailFragment.getViewModelFactory()).a(DetailFragmentViewModel.class);
    }

    private final void downloadMediaRequest(MediaDialogResolution mediaDialogRes) {
        androidx.work.e eVarA = new androidx.work.e.a().b(androidx.work.b0.CONNECTED).a();
        this.mediaMetadata = buildDownloadData(mediaDialogRes, getMediaItemUI());
        androidx.work.d0.a aVarJ = new androidx.work.d0.a(DownloadMediaWorker.class).j(eVarA);
        Pair[] pairArr = {TuplesKt.to(DownloadMediaWorker.MEDIA_WORKER_KEY, GsonInstrumentation.toJson(new Gson(), this.mediaMetadata))};
        androidx.work.f.a aVar = new androidx.work.f.a();
        Pair pair = pairArr[0];
        aVar.b((String) pair.getFirst(), pair.getSecond());
        androidx.work.d0 d0VarB = aVarJ.m(aVar.a()).a(getMediaItemUI().getMediaId()).b();
        androidx.work.t0 t0Var = this.workManager;
        if (t0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("workManager");
            t0Var = null;
        }
        t0Var.i(getMediaItemUI().getMediaId(), androidx.work.m.KEEP, d0VarB);
    }

    private final void downloadMediaValidation() {
        if (PhotoPassExtensionsUtils.isSDK33OrAbove()) {
            showDownloadMediaPrompt(getMediaItemUI());
        } else {
            requestPermission();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List entitlements_delegate$lambda$0(PhotoPassDetailFragment photoPassDetailFragment) {
        List list;
        Bundle arguments = photoPassDetailFragment.getArguments();
        Parcelable[] parcelableArray = arguments != null ? arguments.getParcelableArray(PhotoPassDetailViewActivity.KEY_ENTITLEMENTS) : null;
        EntitlementUI[] entitlementUIArr = parcelableArray instanceof EntitlementUI[] ? (EntitlementUI[]) parcelableArray : null;
        return (entitlementUIArr == null || (list = ArraysKt.toList(entitlementUIArr)) == null) ? CollectionsKt.emptyList() : list;
    }

    private final DetailActivityViewModel getActivityViewModel() {
        return (DetailActivityViewModel) this.activityViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DetailFragmentViewModel getDetailFragmentViewModel() {
        return (DetailFragmentViewModel) this.detailFragmentViewModel.getValue();
    }

    private final List<EntitlementUI> getEntitlements() {
        return (List) this.entitlements.getValue();
    }

    private final int getMediaItemListSize() {
        return ((Number) this.mediaItemListSize.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getMediaItemPosition() {
        return ((Number) this.mediaItemPosition.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediaItemUI getMediaItemUI() {
        return (MediaItemUI) this.mediaItemUI.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PlayerViewModel getPlayerViewModel() {
        return (PlayerViewModel) this.playerViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handlePageVisibility(boolean isCurrentPage) {
        VideoCardView videoCardView = null;
        VideoControlsView videoControlsView = null;
        if (!isCurrentPage) {
            hideControlUI();
            VideoCardView videoCardView2 = this.videoCardView;
            if (videoCardView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoCardView");
                videoCardView2 = null;
            }
            videoCardView2.detachPlayer();
            VideoControlsView videoControlsView2 = this.videoControlsView;
            if (videoControlsView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoControlsView");
                videoControlsView2 = null;
            }
            videoControlsView2.detachPlayer();
            VideoCardView videoCardView3 = this.videoCardView;
            if (videoCardView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoCardView");
                videoCardView3 = null;
            }
            videoCardView3.showOrHideVideoView(false);
            VideoCardView videoCardView4 = this.videoCardView;
            if (videoCardView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoCardView");
                videoCardView4 = null;
            }
            videoCardView4.showOrHideArtCardView(true);
            VideoCardView videoCardView5 = this.videoCardView;
            if (videoCardView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoCardView");
            } else {
                videoCardView = videoCardView5;
            }
            videoCardView.resetPlaybackState();
            return;
        }
        if (getPlayerViewModel().getWasPlayingBeforeRotating()) {
            getPlayerViewModel().setWasPlayingBeforeRotating(false);
            getPlayerViewModel().setHasStartedPlayback$photopass_release(true);
            VideoCardView videoCardView6 = this.videoCardView;
            if (videoCardView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoCardView");
                videoCardView6 = null;
            }
            videoCardView6.attachPlayer(getPlayerViewModel().getPlayer());
            getPlayerViewModel().play();
        } else if (getPlayerViewModel().getHasStartedPlayback()) {
            VideoCardView videoCardView7 = this.videoCardView;
            if (videoCardView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoCardView");
                videoCardView7 = null;
            }
            videoCardView7.attachPlayer(getPlayerViewModel().getPlayer());
        } else {
            VideoCardView videoCardView8 = this.videoCardView;
            if (videoCardView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoCardView");
                videoCardView8 = null;
            }
            videoCardView8.showOrHideVideoView(false);
            VideoCardView videoCardView9 = this.videoCardView;
            if (videoCardView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoCardView");
                videoCardView9 = null;
            }
            videoCardView9.showOrHideArtCardView(true);
            VideoCardView videoCardView10 = this.videoCardView;
            if (videoCardView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoCardView");
                videoCardView10 = null;
            }
            videoCardView10.resetPlaybackState();
        }
        VideoControlsView videoControlsView3 = this.videoControlsView;
        if (videoControlsView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControlsView");
        } else {
            videoControlsView = videoControlsView3;
        }
        videoControlsView.attachPlayer(getPlayerViewModel().getPlayer());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideControlUI() {
        VideoControlsView videoControlsView = this.videoControlsView;
        if (videoControlsView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControlsView");
            videoControlsView = null;
        }
        videoControlsView.setVisibility(8);
    }

    private final boolean launchExternalUrl(String url) {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)).addFlags(268435456));
            return true;
        } catch (ActivityNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int mediaItemListSize_delegate$lambda$0(PhotoPassDetailFragment photoPassDetailFragment) {
        Bundle arguments = photoPassDetailFragment.getArguments();
        if (arguments != null) {
            return arguments.getInt(PhotoPassDetailViewActivity.KEY_MEDIA_LIST_SIZE);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int mediaItemPosition_delegate$lambda$0(PhotoPassDetailFragment photoPassDetailFragment) {
        Bundle arguments = photoPassDetailFragment.getArguments();
        if (arguments != null) {
            return arguments.getInt(PhotoPassDetailViewActivity.KEY_CURRENT_ITEM_POSITION);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediaItemUI mediaItemUI_delegate$lambda$0(PhotoPassDetailFragment photoPassDetailFragment) {
        Bundle arguments = photoPassDetailFragment.getArguments();
        MediaItemUI mediaItemUI = arguments != null ? (MediaItemUI) arguments.getParcelable(PhotoPassDetailViewActivity.KEY_MEDIA_ITEM) : null;
        Intrinsics.checkNotNull(mediaItemUI);
        return mediaItemUI;
    }

    private final void observeDownloadWork() {
        androidx.work.t0 t0Var = this.workManager;
        if (t0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("workManager");
            t0Var = null;
        }
        t0Var.p(getMediaItemUI().getMediaId()).observe(getViewLifecycleOwner(), new PhotoPassDetailFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.w
            public final Object invoke(Object obj) {
                return PhotoPassDetailFragment.observeDownloadWork$lambda$0(this.a, (List) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeDownloadWork$lambda$0(PhotoPassDetailFragment photoPassDetailFragment, List list) {
        androidx.work.s0 s0Var;
        androidx.work.s0 s0Var2 = null;
        Object obj = null;
        if (list != null) {
            for (Object obj2 : list) {
                if (!((androidx.work.s0) obj2).c().isFinished()) {
                    obj = obj2;
                    break;
                }
            }
            s0Var2 = (androidx.work.s0) obj;
        }
        if (s0Var2 != null) {
            photoPassDetailFragment.getDetailFragmentViewModel().setDownloadState(s0Var2.c());
            if (s0Var2.c() == androidx.work.s0.c.RUNNING) {
                long jF = s0Var2.b().f(DownloadMediaWorker.DOWNLOAD_PROGRESS_KEY, -1L);
                if (jF > -1) {
                    photoPassDetailFragment.getDetailFragmentViewModel().setDownloadProgress((int) jF);
                }
            }
        } else {
            androidx.work.s0.c downloadState = ((UIDisplayState) photoPassDetailFragment.getDetailFragmentViewModel().getUiDisplayState().getValue()).getDownloadState();
            if (downloadState != null && !downloadState.isFinished()) {
                if (list == null || (s0Var = (androidx.work.s0) CollectionsKt.lastOrNull(list)) == null) {
                    return Unit.INSTANCE;
                }
                photoPassDetailFragment.getDetailFragmentViewModel().setDownloadState(s0Var.c());
                int i = WhenMappings.$EnumSwitchMapping$1[s0Var.c().ordinal()];
                if (i == 3) {
                    photoPassDetailFragment.onSuccess(s0Var);
                } else if (i == 4) {
                    photoPassDetailFragment.onFailure(s0Var);
                } else if (i == 6) {
                    photoPassDetailFragment.onCancel();
                }
            }
        }
        return Unit.INSTANCE;
    }

    private final void observePlayerState() {
        androidx.lifecycle.e0 viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(viewLifecycleOwner), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 3, (Object) null);
        androidx.lifecycle.e0 viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(viewLifecycleOwner2), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass2(null), 3, (Object) null);
    }

    private final void onCancel() {
        String strAsPhotoPassGlueText = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.download_guest_cancelled));
        MediaWorker mediaWorker = this.mediaMetadata;
        if (mediaWorker != null) {
            com.disney.wdpro.analytics.o oVar = ((com.disney.wdpro.commons.f) this).crashHelper;
            AuthenticationManager authenticationManager = ((com.disney.wdpro.commons.f) this).authenticationManager;
            Intrinsics.checkNotNullExpressionValue(authenticationManager, "authenticationManager");
            oVar.recordCustomEvent(PhotoPassNewRelic.EVENT_TYPE_DOWNLOAD, PhotoPassNewRelic.EVENT_NAME_SAVE, PhotoPassExtensionsUtils.buildMapRequest(mediaWorker, PhotoPassNewRelic.DownloadStatus.CANCELLED, PhotoPassExtensionsUtils.getVisitorSwid(authenticationManager)));
        }
        com.disney.wdpro.analytics.o oVar2 = ((com.disney.wdpro.commons.f) this).crashHelper;
        Intrinsics.checkNotNullExpressionValue(oVar2, "crashHelper");
        com.disney.wdpro.photopasscommons.ext.q.b(oVar2, "onCancel() " + strAsPhotoPassGlueText, (Throwable) null, 2, (Object) null);
        androidx.fragment.app.r activity = getActivity();
        if (activity != null) {
            PhotoPassBannerHelper.showErrorBanner$default(getBannerHelper(), strAsPhotoPassGlueText, activity, null, 4, null);
        }
    }

    private final void onFailure(androidx.work.s0 workInfo) {
        String strG = workInfo.a().g(DownloadMediaWorker.DOWNLOAD_ERROR_KEY);
        if (strG == null) {
            strG = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.media_save_network_error));
        }
        androidx.fragment.app.r activity = getActivity();
        if (activity != null) {
            PhotoPassBannerHelper.showErrorBanner$default(getBannerHelper(), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.media_save_network_error)), activity, null, 4, null);
        }
        com.disney.wdpro.analytics.o oVar = ((com.disney.wdpro.commons.f) this).crashHelper;
        Intrinsics.checkNotNullExpressionValue(oVar, "crashHelper");
        com.disney.wdpro.photopasscommons.ext.q.b(oVar, "onFailure() - Failed to download: " + strG, (Throwable) null, 2, (Object) null);
        MediaWorker mediaWorker = this.mediaMetadata;
        if (mediaWorker != null) {
            com.disney.wdpro.analytics.o oVar2 = ((com.disney.wdpro.commons.f) this).crashHelper;
            AuthenticationManager authenticationManager = ((com.disney.wdpro.commons.f) this).authenticationManager;
            Intrinsics.checkNotNullExpressionValue(authenticationManager, "authenticationManager");
            oVar2.recordCustomEvent(PhotoPassNewRelic.EVENT_TYPE_DOWNLOAD, PhotoPassNewRelic.EVENT_NAME_SAVE, PhotoPassExtensionsUtils.buildMapRequest(mediaWorker, PhotoPassNewRelic.DownloadStatus.FAILED, PhotoPassExtensionsUtils.getVisitorSwid(authenticationManager)));
        }
    }

    private final void onSuccess(androidx.work.s0 workInfo) {
        updateDownloadProgressContainer$default(this, 100L, 0L, 2, null);
        String strG = workInfo.a().g(DownloadMediaWorker.DOWNLOAD_DONE_KEY);
        if (strG == null) {
            strG = "";
        }
        if (strG.length() == 0) {
            com.disney.wdpro.analytics.o oVar = ((com.disney.wdpro.commons.f) this).crashHelper;
            Intrinsics.checkNotNullExpressionValue(oVar, "crashHelper");
            com.disney.wdpro.photopasscommons.ext.q.b(oVar, "onSuccess() - uriString is empty", (Throwable) null, 2, (Object) null);
            androidx.fragment.app.r activity = getActivity();
            if (activity != null) {
                PhotoPassBannerHelper.showErrorBanner$default(getBannerHelper(), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.download_failed_message)), activity, null, 4, null);
                return;
            }
            return;
        }
        MediaWorker mediaWorker = this.mediaMetadata;
        if (mediaWorker != null) {
            com.disney.wdpro.analytics.o oVar2 = ((com.disney.wdpro.commons.f) this).crashHelper;
            AuthenticationManager authenticationManager = ((com.disney.wdpro.commons.f) this).authenticationManager;
            Intrinsics.checkNotNullExpressionValue(authenticationManager, "authenticationManager");
            oVar2.recordCustomEvent(PhotoPassNewRelic.EVENT_TYPE_DOWNLOAD, PhotoPassNewRelic.EVENT_NAME_SAVE, PhotoPassExtensionsUtils.buildMapRequest(mediaWorker, PhotoPassNewRelic.DownloadStatus.COMPLETED, PhotoPassExtensionsUtils.getVisitorSwid(authenticationManager)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(PhotoPassDetailFragment photoPassDetailFragment, View view) {
        androidx.activity.t0 onBackPressedDispatcher;
        androidx.fragment.app.r activity = photoPassDetailFragment.getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(PhotoPassDetailFragment photoPassDetailFragment, View view) {
        photoPassDetailFragment.pauseVideoCard();
        PhotoPassDetailActions photoPassDetailActions = photoPassDetailFragment.detailActions;
        if (photoPassDetailActions == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailActions");
            photoPassDetailActions = null;
        }
        photoPassDetailActions.openMediaMetaDataModal();
    }

    private final void openShutterfly(String url) {
        if (launchExternalUrl(url)) {
            return;
        }
        launchExternalUrl(DetailActivityViewModel.SHUTTERFLY_WEB_FALLBACK_URL);
    }

    private final void pauseVideoCard() {
        getPlayerViewModel().pause();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlayerViewModel playerViewModel_delegate$lambda$0(PhotoPassDetailFragment photoPassDetailFragment) {
        androidx.fragment.app.r rVarRequireActivity = photoPassDetailFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        return (PlayerViewModel) new u1(rVarRequireActivity, photoPassDetailFragment.getViewModelFactory()).c(Reflection.getOrCreateKotlinClass(PlayerViewModel.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:9:0x001b  */
    public final void processUiDisplayState(UIDisplayState uiDisplayState) throws NoWhenBranchMatchedException {
        boolean z;
        PhotoPassDetailFragment photoPassDetailFragment;
        androidx.work.s0.c downloadState = uiDisplayState.getDownloadState();
        if (downloadState != null) {
            switch (WhenMappings.$EnumSwitchMapping$1[downloadState.ordinal()]) {
                case 1:
                case 2:
                    z = false;
                    break;
                case 3:
                case 4:
                case 5:
                case 6:
                    z = true;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } else {
            z = true;
        }
        LinearLayout linearLayout = this.detailButtonsContainer;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailButtonsContainer");
            linearLayout = null;
        }
        linearLayout.setVisibility((z && uiDisplayState.getDetailCtasVisible()) ? 0 : 4);
        ImageButton imageButton = this.dismissButton;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dismissButton");
            imageButton = null;
        }
        com.disney.wdpro.photopasscommons.ext.r.e(imageButton, uiDisplayState.getDetailCtasVisible());
        LinearLayout linearLayout3 = this.downloadProgressContainer;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadProgressContainer");
            linearLayout3 = null;
        }
        com.disney.wdpro.photopasscommons.ext.r.e(linearLayout3, !z);
        if (z) {
            photoPassDetailFragment = this;
        } else {
            photoPassDetailFragment = this;
            updateDownloadProgressContainer$default(photoPassDetailFragment, uiDisplayState.getDownloadProgress(), 0L, 2, null);
        }
        LinearLayout linearLayout4 = photoPassDetailFragment.downloadCompleteToast;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadCompleteToast");
        } else {
            linearLayout2 = linearLayout4;
        }
        com.disney.wdpro.photopasscommons.ext.r.e(linearLayout2, uiDisplayState.getDownloadState() == androidx.work.s0.c.SUCCEEDED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void renderPlayerState(PlayerUiState state) {
        boolean z = false;
        VideoCardView videoCardView = null;
        if (!getPlayerViewModel().getHasStartedPlayback()) {
            hideControlUI();
            VideoCardView videoCardView2 = this.videoCardView;
            if (videoCardView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoCardView");
                videoCardView2 = null;
            }
            videoCardView2.showOrHideVideoView(false);
            VideoCardView videoCardView3 = this.videoCardView;
            if (videoCardView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoCardView");
            } else {
                videoCardView = videoCardView3;
            }
            videoCardView.showOrHideArtCardView(true);
            return;
        }
        if (state.getPlaybackState() == 3 && (state.isPlaying() || state.getCurrentPosition() > 0)) {
            z = true;
        }
        VideoCardView videoCardView4 = this.videoCardView;
        if (videoCardView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoCardView");
            videoCardView4 = null;
        }
        videoCardView4.showOrHideVideoView(z);
        VideoCardView videoCardView5 = this.videoCardView;
        if (videoCardView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoCardView");
            videoCardView5 = null;
        }
        videoCardView5.showOrHideArtCardView(!z);
        VideoCardView videoCardView6 = this.videoCardView;
        if (videoCardView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoCardView");
            videoCardView6 = null;
        }
        videoCardView6.setIsBuffering(state.isBuffering(), state.isPlaying());
        if (state.getPlaybackState() == 3) {
            VideoCardView videoCardView7 = this.videoCardView;
            if (videoCardView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoCardView");
                videoCardView7 = null;
            }
            videoCardView7.isVideoReady();
            VideoControlsView videoControlsView = this.videoControlsView;
            if (videoControlsView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoControlsView");
                videoControlsView = null;
            }
            videoControlsView.isVideoReady();
        }
        if (state.getPlaybackState() == 4) {
            VideoCardView videoCardView8 = this.videoCardView;
            if (videoCardView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoCardView");
                videoCardView8 = null;
            }
            videoCardView8.videoEnded();
            VideoControlsView videoControlsView2 = this.videoControlsView;
            if (videoControlsView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoControlsView");
                videoControlsView2 = null;
            }
            videoControlsView2.videoEnded();
            hideControlUI();
            getDetailFragmentViewModel().setDetailsCtasVisible(true);
        }
        if (state.isPlaying() != this.wasPlaying) {
            VideoCardView videoCardView9 = this.videoCardView;
            if (videoCardView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoCardView");
                videoCardView9 = null;
            }
            videoCardView9.updatedPlayPause(state.isPlaying());
        }
        this.wasPlaying = state.isPlaying();
        VideoControlsView videoControlsView3 = this.videoControlsView;
        if (videoControlsView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControlsView");
            videoControlsView3 = null;
        }
        videoControlsView3.updateDuration(state.getDuration());
        VideoControlsView videoControlsView4 = this.videoControlsView;
        if (videoControlsView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControlsView");
            videoControlsView4 = null;
        }
        videoControlsView4.updateProgressControls((int) state.getCurrentPosition(), state.getBufferedPercentage());
        if (state.getVideoRatio() != 1.0d) {
            VideoCardView videoCardView10 = this.videoCardView;
            if (videoCardView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoCardView");
            } else {
                videoCardView = videoCardView10;
            }
            videoCardView.updateAspectRatio(state.getVideoRatio());
        }
        if (state.getErrorMessage() != null) {
            hideControlUI();
            View view = getView();
            if (view != null) {
                PhotoPassBanner photoPassBannerMake = PhotoPassBanner.INSTANCE.make(view);
                String string = getString(R.string.video_playback_generic_error);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                PhotoPassBanner message = photoPassBannerMake.setMessage(string);
                String string2 = getString(R.string.video_playback_generic_error);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                message.setContentDescription(string2).show();
            }
        }
    }

    private final boolean requestPermission() {
        return com.disney.wdpro.support.permissions.z.i(this, this.REQUEST_STORAGE_FOR_SAVE, this, new cn.f[]{this.permissionRequested});
    }

    private final void sendAnalyticsMetadata(String trackAction) {
        ((com.disney.wdpro.commons.f) this).analyticsHelper.b(trackAction, AnalyticsReportingUtil.trackAttractionAnalytics(getMediaItemUI(), getMediaItemListSize(), getMediaItemPosition()));
    }

    private final void sendAnalyticsStateContext() {
        Map<String, String> mapTrackAttractionAnalytics = AnalyticsReportingUtil.trackAttractionAnalytics(getMediaItemUI(), getMediaItemListSize(), getMediaItemPosition());
        com.disney.wdpro.analytics.m.a aVar = new com.disney.wdpro.analytics.m.a(AnalyticsTrackActions.PHOTOPASS_GALLERY);
        aVar.c(AnalyticsTrackActions.PHOTO_PASS_SCREEN_VARIANT, getMediaItemUI().getMimeType());
        aVar.c("entity.type", AnalyticsTrackActions.PHOTO_PASS_INDEX_LINK_CATEGORY);
        aVar.c(AnalyticsTrackActions.SUBJECTS, (String) MapsKt.getValue(mapTrackAttractionAnalytics, AnalyticsTrackActions.SUBJECTS));
        ((com.disney.wdpro.commons.f) this).analyticsHelper.d(AnalyticsTrackActions.PHOTO_PASS_PHOTO_DETAIL, PhotoPassDetailFragment.class.getSimpleName(), aVar.d().b());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void setupClickListeners() throws NoWhenBranchMatchedException {
        ImageButton imageButton = this.cancelDownloadButton;
        ImageButton imageButton2 = null;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cancelDownloadButton");
            imageButton = null;
        }
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PhotoPassDetailFragment.setupClickListeners$lambda$0(this.a, view);
            }
        });
        View view = this.btnPurchase;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnPurchase");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.r0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PhotoPassDetailFragment.setupClickListeners$lambda$1(this.a, view2);
            }
        });
        if (getMediaItemUI().getMediaType() == MediaType.VIDEO) {
            VideoCardView videoCardView = this.videoCardView;
            if (videoCardView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoCardView");
                videoCardView = null;
            }
            videoCardView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.s0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    PhotoPassDetailFragment.setupClickListeners$lambda$2(this.a, view2);
                }
            });
        }
        View view2 = this.detailBaseLayout;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailBaseLayout");
            view2 = null;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                PhotoPassDetailFragment.setupClickListeners$lambda$3(this.a, view3);
            }
        });
        setupPhotoGiftsButton();
        LinearLayout linearLayout = this.downloadCompleteToast;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadCompleteToast");
            linearLayout = null;
        }
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                PhotoPassDetailFragment.setupClickListeners$lambda$4(this.a, view3);
            }
        });
        ImageButton imageButton3 = this.downloadCompleteToastDismiss;
        if (imageButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadCompleteToastDismiss");
        } else {
            imageButton2 = imageButton3;
        }
        imageButton2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                PhotoPassDetailFragment.setupClickListeners$lambda$5(this.a, view3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupClickListeners$lambda$0(PhotoPassDetailFragment photoPassDetailFragment, View view) {
        androidx.work.t0 t0Var = photoPassDetailFragment.workManager;
        if (t0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("workManager");
            t0Var = null;
        }
        t0Var.d(photoPassDetailFragment.getMediaItemUI().getMediaId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupClickListeners$lambda$1(PhotoPassDetailFragment photoPassDetailFragment, View view) {
        PhotoPassDetailActions photoPassDetailActions;
        Object next;
        photoPassDetailFragment.pauseVideoCard();
        Iterator<T> it = photoPassDetailFragment.getEntitlements().iterator();
        while (true) {
            photoPassDetailActions = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            EntitlementUI entitlementUI = (EntitlementUI) next;
            if (entitlementUI.getStatus() == EntitlementStatus.ACTIVE && entitlementUI.getEntitlementType().isMemoryMaker()) {
                break;
            }
        }
        boolean z = ((EntitlementUI) next) != null;
        photoPassDetailFragment.sendAnalyticsMetadata(AnalyticsTrackActions.TRACK_WATERMARK_DETAIL_PAYWAL_ENTRY);
        PhotoPassDetailActions photoPassDetailActions2 = photoPassDetailFragment.detailActions;
        if (photoPassDetailActions2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailActions");
        } else {
            photoPassDetailActions = photoPassDetailActions2;
        }
        photoPassDetailActions.navigateToPurchaseFlow(photoPassDetailFragment.getMediaItemUI(), z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupClickListeners$lambda$2(PhotoPassDetailFragment photoPassDetailFragment, View view) {
        photoPassDetailFragment.getDetailFragmentViewModel().toggleFooterVisibility();
        PhotoPassDetailActions photoPassDetailActions = photoPassDetailFragment.detailActions;
        if (photoPassDetailActions == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailActions");
            photoPassDetailActions = null;
        }
        photoPassDetailActions.dismissMediaMetaDataModal();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupClickListeners$lambda$3(PhotoPassDetailFragment photoPassDetailFragment, View view) {
        photoPassDetailFragment.getDetailFragmentViewModel().toggleFooterVisibility();
        PhotoPassDetailActions photoPassDetailActions = photoPassDetailFragment.detailActions;
        if (photoPassDetailActions == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailActions");
            photoPassDetailActions = null;
        }
        photoPassDetailActions.dismissMediaMetaDataModal();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupClickListeners$lambda$4(PhotoPassDetailFragment photoPassDetailFragment, View view) {
        photoPassDetailFragment.getDetailFragmentViewModel().setDownloadState(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupClickListeners$lambda$5(PhotoPassDetailFragment photoPassDetailFragment, View view) {
        photoPassDetailFragment.getDetailFragmentViewModel().setDownloadState(null);
    }

    private final void setupImageZoom() {
        ScalableImageView scalableImageView = this.currentMedia;
        if (scalableImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMedia");
            scalableImageView = null;
        }
        scalableImageView.setImageZoomInListener(new ScalableImageView.ImageZoomInListener() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailFragment.setupImageZoom.1
            @Override // com.disney.wdpro.photopasslib.ui.view.ScalableImageView.ImageZoomInListener
            public void onImageTapped(boolean visibleDetails) {
                PhotoPassDetailFragment.this.getDetailFragmentViewModel().toggleFooterVisibility();
                PhotoPassDetailActions photoPassDetailActions = PhotoPassDetailFragment.this.detailActions;
                if (photoPassDetailActions == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("detailActions");
                    photoPassDetailActions = null;
                }
                photoPassDetailActions.dismissMediaMetaDataModal();
            }

            @Override // com.disney.wdpro.photopasslib.ui.view.ScalableImageView.ImageZoomInListener
            public void onImageZoomed() {
                PhotoPassDetailFragment.this.getDetailFragmentViewModel().setDetailsCtasVisible(false);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void setupPhotoGiftsButton() throws NoWhenBranchMatchedException {
        final boolean zFetchShutterFlyToggle = getActivityViewModel().fetchShutterFlyToggle();
        boolean zFetchEzPrintsToggle = getActivityViewModel().fetchEzPrintsToggle();
        View view = null;
        if (!zFetchShutterFlyToggle && !zFetchEzPrintsToggle) {
            View view2 = this.btnPhotoGifts;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnPhotoGifts");
            } else {
                view = view2;
            }
            com.disney.wdpro.photopasscommons.ext.r.e(view, false);
            return;
        }
        View view3 = this.btnPhotoGifts;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnPhotoGifts");
            view3 = null;
        }
        com.disney.wdpro.photopasscommons.ext.r.e(view3, true);
        if (zFetchShutterFlyToggle) {
            applyShutterflyButtonStyle();
            LinearLayout linearLayout = this.detailButtonsContainer;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("detailButtonsContainer");
                linearLayout = null;
            }
            View view4 = this.btnPhotoGifts;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnPhotoGifts");
                view4 = null;
            }
            linearLayout.removeView(view4);
            LinearLayout linearLayout2 = this.detailButtonsContainer;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("detailButtonsContainer");
                linearLayout2 = null;
            }
            View view5 = this.btnPhotoGifts;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnPhotoGifts");
                view5 = null;
            }
            linearLayout2.addView(view5);
        }
        View view6 = this.btnPhotoGifts;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnPhotoGifts");
        } else {
            view = view6;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view7) {
                PhotoPassDetailFragment.setupPhotoGiftsButton$lambda$0(this.a, zFetchShutterFlyToggle, view7);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupPhotoGiftsButton$lambda$0(PhotoPassDetailFragment photoPassDetailFragment, boolean z, View view) {
        photoPassDetailFragment.pauseVideoCard();
        ((com.disney.wdpro.commons.f) photoPassDetailFragment).analyticsHelper.l(new com.disney.wdpro.analytics.m.a(AnalyticsTrackActions.TRACK_EZPRINTS_CTA).c("link.category", AnalyticsTrackActions.EZPRINTS_CATEGORY).d());
        if (z) {
            photoPassDetailFragment.openShutterfly(photoPassDetailFragment.getActivityViewModel().getShutterflyUrl());
            return;
        }
        PhotoPassDetailActions photoPassDetailActions = photoPassDetailFragment.detailActions;
        if (photoPassDetailActions == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailActions");
            photoPassDetailActions = null;
        }
        photoPassDetailActions.navigateToEzPrint();
    }

    private final void showActivationButton() {
        View view;
        View view2;
        View view3 = this.btnPurchase;
        View view4 = null;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnPurchase");
            view = null;
        } else {
            view = view3;
        }
        com.disney.wdpro.photopasscommons.ext.r.d(view, false, 0L, 3, (Object) null);
        View view5 = this.btnDownload;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnDownload");
            view2 = null;
        } else {
            view2 = view5;
        }
        com.disney.wdpro.photopasscommons.ext.r.g(view2, false, 0L, 3, (Object) null);
        View view6 = this.btnDownload;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnDownload");
        } else {
            view4 = view6;
        }
        view4.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view7) {
                PhotoPassDetailFragment.showActivationButton$lambda$0(this.a, view7);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showActivationButton$lambda$0(PhotoPassDetailFragment photoPassDetailFragment, View view) {
        photoPassDetailFragment.pauseVideoCard();
        photoPassDetailFragment.sendAnalyticsMetadata(AnalyticsTrackActions.TRACK_LOAD_TIME_ACTIVATE_ENTITLEMENT);
        PhotoPassDetailActions photoPassDetailActions = photoPassDetailFragment.detailActions;
        if (photoPassDetailActions == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailActions");
            photoPassDetailActions = null;
        }
        photoPassDetailActions.navigateToActivation(new ActivationParams(photoPassDetailFragment.getEntitlements(), photoPassDetailFragment.getMediaItemUI()));
    }

    private final void showDownloadButton() {
        View view;
        View view2;
        View view3 = this.btnPurchase;
        View view4 = null;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnPurchase");
            view = null;
        } else {
            view = view3;
        }
        com.disney.wdpro.photopasscommons.ext.r.d(view, false, 0L, 3, (Object) null);
        View view5 = this.btnDownload;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnDownload");
            view2 = null;
        } else {
            view2 = view5;
        }
        com.disney.wdpro.photopasscommons.ext.r.g(view2, false, 0L, 3, (Object) null);
        View view6 = this.btnDownload;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnDownload");
        } else {
            view4 = view6;
        }
        view4.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view7) {
                PhotoPassDetailFragment.showDownloadButton$lambda$0(this.a, view7);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDownloadButton$lambda$0(PhotoPassDetailFragment photoPassDetailFragment, View view) {
        photoPassDetailFragment.pauseVideoCard();
        photoPassDetailFragment.guestAction = MediaGuestAction.SAVE_MEDIA;
        photoPassDetailFragment.downloadMediaValidation();
    }

    private final void showDownloadMediaPrompt(final MediaItemUI mediaItemUI) {
        View viewInflate = LayoutInflater.from(requireActivity()).inflate(R.layout.download_media_prompt, (ViewGroup) null);
        final Dialog dialog = new Dialog(requireActivity(), R.style.CustomAlertDialog);
        dialog.setContentView(viewInflate);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        HyperionButton hyperionButtonFindViewById = viewInflate.findViewById(R.id.download_prompt_medium_button);
        Intrinsics.checkNotNullExpressionValue(hyperionButtonFindViewById, "findViewById(...)");
        HyperionButton hyperionButton = hyperionButtonFindViewById;
        HyperionButton hyperionButtonFindViewById2 = viewInflate.findViewById(R.id.download_prompt_high_button);
        Intrinsics.checkNotNullExpressionValue(hyperionButtonFindViewById2, "findViewById(...)");
        HyperionButton hyperionButton2 = hyperionButtonFindViewById2;
        HyperionButton hyperionButtonFindViewById3 = viewInflate.findViewById(R.id.download_prompt_cancel_button);
        Intrinsics.checkNotNullExpressionValue(hyperionButtonFindViewById3, "findViewById(...)");
        HyperionButton hyperionButton3 = hyperionButtonFindViewById3;
        ConstraintLayout constraintLayoutFindViewById = viewInflate.findViewById(R.id.download_prompt_container);
        hyperionButton.setText(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.detail_view_download_prompt_medium_button)));
        hyperionButton2.setText(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.detail_view_download_prompt_high_button)));
        hyperionButton3.setText(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.detail_view_download_prompt_cancel_button)));
        constraintLayoutFindViewById.setClickable(true);
        constraintLayoutFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.h0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialog.dismiss();
            }
        });
        final Map mutableMap = MapsKt.toMutableMap(AnalyticsReportingUtil.trackAttractionAnalytics(mediaItemUI, getMediaItemListSize(), getMediaItemPosition()));
        if (mediaItemUI.getMediaType() == MediaType.VIDEO) {
            mutableMap.put("link.category", AnalyticsTrackActions.LINK_DOWNLOAD_PHOTOPASS_VIDEO);
        } else {
            mutableMap.put("link.category", AnalyticsTrackActions.LINK_DOWNLOAD_PHOTOPASS_PICTURE);
        }
        hyperionButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.l0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws IOException {
                PhotoPassDetailFragment.showDownloadMediaPrompt$lambda$2(this.a, dialog, mediaItemUI, mutableMap, view);
            }
        });
        hyperionButton2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.m0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PhotoPassDetailFragment.showDownloadMediaPrompt$lambda$3(this.a, dialog, mediaItemUI, mutableMap, view);
            }
        });
        hyperionButton3.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.n0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PhotoPassDetailFragment.showDownloadMediaPrompt$lambda$4(dialog, mediaItemUI, this, mutableMap, view);
            }
        });
        dialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDownloadMediaPrompt$lambda$2(PhotoPassDetailFragment photoPassDetailFragment, Dialog dialog, MediaItemUI mediaItemUI, Map map, View view) throws IOException {
        photoPassDetailFragment.downloadMediaRequest(MediaDialogResolution.MEDIUM_RES_OPTION);
        dialog.dismiss();
        ((com.disney.wdpro.commons.f) photoPassDetailFragment).analyticsHelper.b(mediaItemUI.getMediaType() == MediaType.VIDEO ? AnalyticsTrackActions.TRACK_DOWNLOAD_MED_RES_VID : AnalyticsTrackActions.TRACK_DOWNLOAD_MED_RES_PIC, map);
        photoPassDetailFragment.getPhotoPassServicesAnalyticsManagerImpl().sendMediumResolutionDownloadAnalytics(mediaItemUI.getAnalyticsUri());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDownloadMediaPrompt$lambda$3(PhotoPassDetailFragment photoPassDetailFragment, Dialog dialog, MediaItemUI mediaItemUI, Map map, View view) {
        photoPassDetailFragment.downloadMediaRequest(MediaDialogResolution.HIGH_RES_OPTION);
        dialog.dismiss();
        ((com.disney.wdpro.commons.f) photoPassDetailFragment).analyticsHelper.b(mediaItemUI.getMediaType() == MediaType.VIDEO ? AnalyticsTrackActions.TRACK_DOWNLOAD_HIGH_RES_VID : AnalyticsTrackActions.TRACK_DOWNLOAD_HIGH_RES_PIC, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDownloadMediaPrompt$lambda$4(Dialog dialog, MediaItemUI mediaItemUI, PhotoPassDetailFragment photoPassDetailFragment, Map map, View view) {
        dialog.dismiss();
        ((com.disney.wdpro.commons.f) photoPassDetailFragment).analyticsHelper.b(mediaItemUI.getMediaType() == MediaType.VIDEO ? AnalyticsTrackActions.TRACK_DOWNLOAD_CANCEL_VID : AnalyticsTrackActions.TRACK_DOWNLOAD_CANCEL_PIC, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showVideoControlUI() {
        VideoControlsView videoControlsView = this.videoControlsView;
        VideoCardView videoCardView = null;
        if (videoControlsView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControlsView");
            videoControlsView = null;
        }
        videoControlsView.setVisibility(0);
        VideoCardView videoCardView2 = this.videoCardView;
        if (videoCardView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoCardView");
        } else {
            videoCardView = videoCardView2;
        }
        videoCardView.showPlayOrPause();
    }

    private final void updateDownloadProgressContainer(long downloadedBytes, long totalBytes) {
        long j = totalBytes > 0 ? (downloadedBytes * 100) / totalBytes : 0L;
        ProgressBar progressBar = this.downloadProgressBar;
        TextView textView = null;
        if (progressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadProgressBar");
            progressBar = null;
        }
        int i = (int) j;
        progressBar.setProgress(i);
        TextView textView2 = this.downloadPercentTextView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadPercentTextView");
            textView2 = null;
        }
        String strAsPhotoPassGlueTextFormatted = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(textView2.getContext().getString(R.string.download_percent_text_format), Integer.valueOf(i));
        TextView textView3 = this.downloadPercentTextView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadPercentTextView");
            textView3 = null;
        }
        textView3.setText(strAsPhotoPassGlueTextFormatted);
        TextView textView4 = this.downloadPercentTextView;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadPercentTextView");
        } else {
            textView = textView4;
        }
        textView.setContentDescription(strAsPhotoPassGlueTextFormatted);
    }

    static /* synthetic */ void updateDownloadProgressContainer$default(PhotoPassDetailFragment photoPassDetailFragment, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 0;
        }
        if ((i & 2) != 0) {
            j2 = 100;
        }
        photoPassDetailFragment.updateDownloadProgressContainer(j, j2);
    }

    public void denied(@NotNull cn.f permission) {
        Intrinsics.checkNotNullParameter(permission, ARPlusLensActivity.PERMISSION_PARAM_ID);
        super.denied(permission);
        androidx.fragment.app.r activity = getActivity();
        if (activity != null) {
            PhotoPassBannerHelper.showErrorBanner$default(getBannerHelper(), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.download_requires_storage_permission)), activity, null, 4, null);
        }
    }

    public /* bridge */ void deniedPermanently(@NotNull cn.f fVar) {
        super.deniedPermanently(fVar);
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final PhotoPassBannerHelper getBannerHelper() {
        PhotoPassBannerHelper photoPassBannerHelper = this.bannerHelper;
        if (photoPassBannerHelper != null) {
            return photoPassBannerHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerHelper");
        return null;
    }

    @NotNull
    public final PhotoPassServicesAnalyticsManager getPhotoPassServicesAnalyticsManagerImpl() {
        PhotoPassServicesAnalyticsManager photoPassServicesAnalyticsManager = this.photoPassServicesAnalyticsManagerImpl;
        if (photoPassServicesAnalyticsManager != null) {
            return photoPassServicesAnalyticsManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("photoPassServicesAnalyticsManagerImpl");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.commons.x getTime() {
        com.disney.wdpro.commons.x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    @NotNull
    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void granted(@NotNull cn.f permission) {
        Intrinsics.checkNotNullParameter(permission, ARPlusLensActivity.PERMISSION_PARAM_ID);
        super.granted(permission);
        sendAnalyticsMetadata(AnalyticsTrackActions.TRACK_SAVE_PHOTO);
        showDownloadMediaPrompt(getMediaItemUI());
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        sendAnalyticsStateContext();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.detailActions = (PhotoPassDetailActions) context;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        androidx.fragment.app.r activity = getActivity();
        Object applicationContext = activity != null ? activity.getApplicationContext() : null;
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider");
        ((PhotoPassComponentProvider) applicationContext).getPhotoPassComponent().inject(this);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.detail_media_item, container, false);
    }

    public void onDestroyView() {
        super.onDestroyView();
        VideoCardView videoCardView = this.videoCardView;
        if (videoCardView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoCardView");
            videoCardView = null;
        }
        videoCardView.releaseSurface();
    }

    @Override // com.disney.wdpro.photopasslib.ui.view.VideoPlayerListener
    public void onPauseClicked() {
        getPlayerViewModel().pause();
    }

    @Override // com.disney.wdpro.photopasslib.ui.view.VideoPlayerListener
    public void onPlayClicked() {
        VideoCardView videoCardView = this.videoCardView;
        if (videoCardView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoCardView");
            videoCardView = null;
        }
        videoCardView.attachPlayer(getPlayerViewModel().getPlayer());
        getPlayerViewModel().play();
    }

    public void onRequestPermissionsResult(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super/*androidx.fragment.app.Fragment*/.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == this.REQUEST_STORAGE_FOR_SAVE) {
            com.disney.wdpro.support.permissions.r rVarBuildPermissionsDialogInfo = PhotoPassExtensionsUtils.buildPermissionsDialogInfo("", PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.photo_pass_permission_denied_storage_message)), this.permissionRequested);
            com.disney.wdpro.analytics.k kVar = ((com.disney.wdpro.commons.f) this).analyticsHelper;
            Intrinsics.checkNotNullExpressionValue(kVar, "analyticsHelper");
            com.disney.wdpro.support.permissions.z.m(this, permissions, grantResults, rVarBuildPermissionsDialogInfo, kVar, this);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(R.id.imgDetailMediaItem);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.currentMedia = (ScalableImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.detail_base_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.detailBaseLayout = viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.detail_buttons_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.detailButtonsContainer = (LinearLayout) viewFindViewById3;
        GlueTextView glueTextViewFindViewById = view.findViewById(R.id.detail_buy_photos_button);
        Intrinsics.checkNotNullExpressionValue(glueTextViewFindViewById, "findViewById(...)");
        this.btnPurchase = glueTextViewFindViewById;
        GlueTextView glueTextViewFindViewById2 = view.findViewById(R.id.detail_download_button);
        Intrinsics.checkNotNullExpressionValue(glueTextViewFindViewById2, "findViewById(...)");
        this.btnDownload = glueTextViewFindViewById2;
        GlueTextView glueTextViewFindViewById3 = view.findViewById(R.id.detail_ezprints_button);
        Intrinsics.checkNotNullExpressionValue(glueTextViewFindViewById3, "findViewById(...)");
        this.btnPhotoGifts = glueTextViewFindViewById3;
        GlueTextView glueTextViewFindViewById4 = view.findViewById(R.id.detail_more_button);
        Intrinsics.checkNotNullExpressionValue(glueTextViewFindViewById4, "findViewById(...)");
        this.btnMore = glueTextViewFindViewById4;
        View viewFindViewById4 = view.findViewById(R.id.detail_video_controller);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.videoControlsView = (VideoControlsView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.detail_media_video_card);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.videoCardView = (VideoCardView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R.id.detail_view_close_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.dismissButton = (ImageButton) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(R.id.detail_download_media_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.downloadProgressContainer = (LinearLayout) viewFindViewById7;
        View viewFindViewById8 = view.findViewById(R.id.detail_download_progress_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.downloadProgressBar = (ProgressBar) viewFindViewById8;
        View viewFindViewById9 = view.findViewById(R.id.detail_cancel_download_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.cancelDownloadButton = (ImageButton) viewFindViewById9;
        View viewFindViewById10 = view.findViewById(R.id.detail_download_percent_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.downloadPercentTextView = (TextView) viewFindViewById10;
        View viewFindViewById11 = view.findViewById(R.id.detail_download_complete_toast);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.downloadCompleteToast = (LinearLayout) viewFindViewById11;
        View viewFindViewById12 = view.findViewById(R.id.download_complete_toast_dismiss);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.downloadCompleteToastDismiss = (ImageButton) viewFindViewById12;
        PhotoPassEdgeToEdgeExt photoPassEdgeToEdgeExt = PhotoPassEdgeToEdgeExt.INSTANCE;
        LinearLayout linearLayout = this.downloadCompleteToast;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadCompleteToast");
            linearLayout = null;
        }
        photoPassEdgeToEdgeExt.applyEdgeToEdgeMarginInsets(linearLayout);
        androidx.work.t0.a aVar = androidx.work.t0.a;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.workManager = aVar.a(contextRequireContext);
        observeDownloadWork();
        setupImageZoom();
        ImageButton imageButton = this.dismissButton;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dismissButton");
            imageButton = null;
        }
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.o0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PhotoPassDetailFragment.onViewCreated$lambda$0(this.a, view2);
            }
        });
        View view2 = this.btnMore;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnMore");
            view2 = null;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.p0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                PhotoPassDetailFragment.onViewCreated$lambda$1(this.a, view3);
            }
        });
        ScalableImageView scalableImageView = this.currentMedia;
        if (scalableImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMedia");
            scalableImageView = null;
        }
        String str = String.format(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.image_media_position_accessibility)), Arrays.copyOf(new Object[]{Integer.valueOf(getMediaItemPosition() + 1)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        scalableImageView.setContentDescription(str);
        ImageButton imageButton2 = this.dismissButton;
        if (imageButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dismissButton");
            imageButton2 = null;
        }
        imageButton2.setContentDescription(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.detail_view_header_close)));
        int i = WhenMappings.$EnumSwitchMapping$0[getMediaItemUI().getMediaType().ordinal()];
        if (i == 1) {
            ScalableImageView scalableImageView2 = this.currentMedia;
            if (scalableImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentMedia");
                scalableImageView2 = null;
            }
            scalableImageView2.setTag(getMediaItemUI().getGuestMediaId());
            VideoCardView videoCardView = this.videoCardView;
            if (videoCardView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoCardView");
                videoCardView = null;
            }
            videoCardView.setVisibility(8);
            VideoControlsView videoControlsView = this.videoControlsView;
            if (videoControlsView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoControlsView");
                videoControlsView = null;
            }
            videoControlsView.setVisibility(8);
            ScalableImageView scalableImageView3 = this.currentMedia;
            if (scalableImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentMedia");
                scalableImageView3 = null;
            }
            PhotoPassExtensionsUtils.loadImageMediaWithGlide(scalableImageView3, getMediaItemUI().getMediaMediumUrl(), MediaType.PICTURE);
        } else if (i == 2) {
            VideoCardView videoCardView2 = this.videoCardView;
            if (videoCardView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoCardView");
                videoCardView2 = null;
            }
            videoCardView2.setTag(getMediaItemUI().getGuestMediaId());
            ScalableImageView scalableImageView4 = this.currentMedia;
            if (scalableImageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentMedia");
                scalableImageView4 = null;
            }
            scalableImageView4.setVisibility(8);
            VideoCardView videoCardView3 = this.videoCardView;
            if (videoCardView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoCardView");
                videoCardView3 = null;
            }
            videoCardView3.setVideoPlayerListener(this);
            videoCardView3.setVisibility(0);
            videoCardView3.setContentDescription(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.viewer_show_full_video_accessibility)));
            PhotoPassExtensionsUtils.loadImageMediaWithGlide(videoCardView3.getArtCardView(), getMediaItemUI().getVideoThumbnailUrl(), MediaType.VIDEO);
            if (!getPlayerViewModel().getWasPlayingBeforeRotating() && getPlayerViewModel().getPlayer().getCurrentPosition() > 0) {
                com.disney.wdpro.photopasscommons.ext.r.e(videoCardView3.getArtCardView(), false);
            }
            observePlayerState();
            if (!getMediaItemUI().getGuestEntitledToMedia()) {
                VideoCardView videoCardView4 = this.videoCardView;
                if (videoCardView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoCardView");
                    videoCardView4 = null;
                }
                videoCardView4.showWatermark();
            }
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            ScalableImageView scalableImageView5 = this.currentMedia;
            if (scalableImageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentMedia");
                scalableImageView5 = null;
            }
            scalableImageView5.setImageResource(R.drawable.no_image);
        }
        if (getMediaItemUI().getGuestEntitledToMedia()) {
            showDownloadButton();
        } else {
            List<EntitlementUI> entitlements = getEntitlements();
            ArrayList<EntitlementUI> arrayList = new ArrayList();
            for (Object obj : entitlements) {
                EntitlementUI entitlementUI = (EntitlementUI) obj;
                if (entitlementUI.getStatus().unRedeemedEntitlements() && !entitlementUI.getEntitlementType().isAulaniMemoryMaker()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            for (EntitlementUI entitlementUI2 : arrayList) {
                if (!getMediaItemUI().getGuestEntitledToMedia()) {
                    showActivationButton();
                }
                arrayList2.add(Unit.INSTANCE);
            }
        }
        setupClickListeners();
        androidx.lifecycle.e0 viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(viewLifecycleOwner), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass6(null), 3, (Object) null);
        androidx.lifecycle.e0 viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(viewLifecycleOwner2), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass7(null), 3, (Object) null);
    }

    public final void setBannerHelper(@NotNull PhotoPassBannerHelper photoPassBannerHelper) {
        Intrinsics.checkNotNullParameter(photoPassBannerHelper, "<set-?>");
        this.bannerHelper = photoPassBannerHelper;
    }

    public final void setPhotoPassServicesAnalyticsManagerImpl(@NotNull PhotoPassServicesAnalyticsManager photoPassServicesAnalyticsManager) {
        Intrinsics.checkNotNullParameter(photoPassServicesAnalyticsManager, "<set-?>");
        this.photoPassServicesAnalyticsManagerImpl = photoPassServicesAnalyticsManager;
    }

    public final void setTime(@NotNull com.disney.wdpro.commons.x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }
}
