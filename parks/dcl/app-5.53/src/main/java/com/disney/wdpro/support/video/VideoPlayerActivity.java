package com.disney.wdpro.support.video;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.util.Patterns;
import android.view.Display;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.CaptioningManager;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.animation.AccelerateInterpolator;
import androidx.core.animation.Animator;
import androidx.core.animation.AnimatorListenerAdapter;
import androidx.core.animation.AnimatorSet;
import androidx.core.animation.ObjectAnimator;
import androidx.core.graphics.Insets;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.media3.common.util.Util;
import com.airbnb.lottie.LottieAnimationView;
import com.braze.Constants;
import com.couchbase.lite.CBLError;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.deeplink.DeepLinkUtils;
import com.disney.wdpro.commons.monitor.ReachabilityMonitor;
import com.disney.wdpro.commons.utils.GlueTextUtil;
import com.disney.wdpro.commons.utils.GlueTextUtilKt;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.facility.model.RotationCue;
import com.disney.wdpro.facility.model.TheaterMode;
import com.disney.wdpro.facility.model.VideoPlayer;
import com.disney.wdpro.facility.model.VideoProgressBar;
import com.disney.wdpro.facility.repository.ExperienceRepository;
import com.disney.wdpro.support.R$color;
import com.disney.wdpro.support.R$plurals;
import com.disney.wdpro.support.R$string;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.databinding.ActivityVideoPlayerBinding;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.AnimUtils;
import com.disney.wdpro.support.util.IconUtilKt;
import com.disney.wdpro.support.util.ImageCallback;
import com.disney.wdpro.support.util.ImageUtils;
import com.disney.wdpro.support.util.ViewUtil;
import com.disney.wdpro.support.widget.video.DisneyVideoPlayerConfig;
import com.disney.wdpro.support.widget.video.PlayerTouchDelegate;
import com.disney.wdpro.support.widget.video.PlayerTouchListener;
import com.disney.wdpro.support.widget.video.SwipeCallback;
import com.disney.wdpro.support.widget.video.SwipeToCloseHelper;
import com.disney.wdpro.support.widget.video.VideoDisneyView;
import com.disney.wdpro.support.widget.video.VideoMediaStreamListener;
import com.disney.wdpro.support.widget.video.VideoMediaStreamPlayable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: VideoPlayerActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010%\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 \u0086\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0004\u0086\u0002\u0087\u0002B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u0006J\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0014\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0018\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0015J\u0019\u0010\u001b\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ/\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010(\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020 H\u0002¢\u0006\u0004\b(\u0010%J\u000f\u0010)\u001a\u00020\u0007H\u0002¢\u0006\u0004\b)\u0010\u0006J\u000f\u0010*\u001a\u00020\u0007H\u0002¢\u0006\u0004\b*\u0010\u0006J\u001b\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0+H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0007H\u0002¢\u0006\u0004\b.\u0010\u0006J\u001f\u00101\u001a\u00020\u00072\u0006\u0010/\u001a\u00020\n2\u0006\u00100\u001a\u00020 H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0007H\u0002¢\u0006\u0004\b3\u0010\u0006J\u0019\u00105\u001a\u00020\u00072\b\b\u0002\u00104\u001a\u00020 H\u0002¢\u0006\u0004\b5\u0010#J\u000f\u00106\u001a\u00020\u0007H\u0002¢\u0006\u0004\b6\u0010\u0006J\u000f\u00107\u001a\u00020\u0007H\u0002¢\u0006\u0004\b7\u0010\u0006J\u0017\u00109\u001a\u00020 2\u0006\u00108\u001a\u00020\nH\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020\u00072\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0007H\u0002¢\u0006\u0004\b?\u0010\u0006J\u0019\u0010A\u001a\u00020\u00072\b\b\u0002\u0010@\u001a\u00020 H\u0002¢\u0006\u0004\bA\u0010#J\u0017\u0010B\u001a\u00020\u00072\u0006\u0010@\u001a\u00020 H\u0002¢\u0006\u0004\bB\u0010#J\u0017\u0010E\u001a\u00020\u00072\u0006\u0010D\u001a\u00020CH\u0002¢\u0006\u0004\bE\u0010FJ\u001f\u0010I\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010H\u001a\u00020GH\u0002¢\u0006\u0004\bI\u0010JJ'\u0010M\u001a\u00020\u00072\u0006\u0010K\u001a\u00020\u000e2\u0006\u0010H\u001a\u00020G2\u0006\u0010L\u001a\u00020GH\u0002¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020 H\u0002¢\u0006\u0004\bO\u0010PJ\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010Q\u001a\u00020 H\u0002¢\u0006\u0004\b\b\u0010#J\u000f\u0010R\u001a\u00020 H\u0002¢\u0006\u0004\bR\u0010PJ\u000f\u0010S\u001a\u00020 H\u0002¢\u0006\u0004\bS\u0010PJ\u000f\u0010T\u001a\u00020 H\u0002¢\u0006\u0004\bT\u0010PJ\u000f\u0010U\u001a\u00020\u0007H\u0002¢\u0006\u0004\bU\u0010\u0006J\u000f\u0010V\u001a\u00020\u0007H\u0002¢\u0006\u0004\bV\u0010\u0006J/\u0010[\u001a\u00020\u00072\u0006\u0010W\u001a\u00020\u000e2\u0006\u0010X\u001a\u00020\u000e2\u0006\u0010Y\u001a\u00020\u000e2\u0006\u0010Z\u001a\u00020\u000eH\u0002¢\u0006\u0004\b[\u0010\\J\u000f\u0010]\u001a\u00020\u0007H\u0002¢\u0006\u0004\b]\u0010\u0006J\u000f\u0010^\u001a\u00020\u0007H\u0002¢\u0006\u0004\b^\u0010\u0006J\u000f\u0010_\u001a\u00020\u0007H\u0002¢\u0006\u0004\b_\u0010\u0006J\u000f\u0010`\u001a\u00020 H\u0002¢\u0006\u0004\b`\u0010PJ\u0019\u0010b\u001a\u00020\n2\b\u0010a\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bb\u0010cJ\u000f\u0010d\u001a\u00020\nH\u0002¢\u0006\u0004\bd\u0010\fJ\u000f\u0010e\u001a\u00020\u0007H\u0002¢\u0006\u0004\be\u0010\u0006J\u000f\u0010f\u001a\u00020 H\u0002¢\u0006\u0004\bf\u0010PJ\u000f\u0010g\u001a\u00020\u0007H\u0002¢\u0006\u0004\bg\u0010\u0006J\u000f\u0010h\u001a\u00020\u0007H\u0002¢\u0006\u0004\bh\u0010\u0006J\u000f\u0010i\u001a\u00020\u0007H\u0003¢\u0006\u0004\bi\u0010\u0006J\u000f\u0010j\u001a\u00020\u0007H\u0002¢\u0006\u0004\bj\u0010\u0006J\u0017\u0010l\u001a\u00020\n2\u0006\u0010k\u001a\u00020GH\u0002¢\u0006\u0004\bl\u0010mJ\u0017\u0010o\u001a\u00020\u00072\u0006\u0010n\u001a\u00020\nH\u0002¢\u0006\u0004\bo\u0010pJ\u000f\u0010q\u001a\u00020\u0007H\u0002¢\u0006\u0004\bq\u0010\u0006J\u000f\u0010r\u001a\u00020 H\u0002¢\u0006\u0004\br\u0010PJ\u000f\u0010s\u001a\u00020\u0007H\u0002¢\u0006\u0004\bs\u0010\u0006J\u000f\u0010t\u001a\u00020\u0007H\u0002¢\u0006\u0004\bt\u0010\u0006J\u000f\u0010u\u001a\u00020\u0007H\u0002¢\u0006\u0004\bu\u0010\u0006J\u000f\u0010v\u001a\u00020\u0007H\u0002¢\u0006\u0004\bv\u0010\u0006J\u000f\u0010w\u001a\u00020\u0007H\u0002¢\u0006\u0004\bw\u0010\u0006J\u0019\u0010z\u001a\u00020\u00072\b\u0010y\u001a\u0004\u0018\u00010xH\u0014¢\u0006\u0004\bz\u0010{J\u0017\u0010~\u001a\u00020\u00072\u0006\u0010}\u001a\u00020|H\u0016¢\u0006\u0004\b~\u0010\u007fJ\u0011\u0010\u0080\u0001\u001a\u00020\u0007H\u0014¢\u0006\u0005\b\u0080\u0001\u0010\u0006J\u0011\u0010\u0081\u0001\u001a\u00020\u0007H\u0014¢\u0006\u0005\b\u0081\u0001\u0010\u0006J\u0011\u0010\u0082\u0001\u001a\u00020\u0007H\u0014¢\u0006\u0005\b\u0082\u0001\u0010\u0006J\u0011\u0010\u0083\u0001\u001a\u00020\u0007H\u0014¢\u0006\u0005\b\u0083\u0001\u0010\u0006J\u0011\u0010\u0084\u0001\u001a\u00020\u0007H\u0014¢\u0006\u0005\b\u0084\u0001\u0010\u0006J\u0011\u0010\u0085\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b\u0085\u0001\u0010\u0006J\u0011\u0010\u0086\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b\u0086\u0001\u0010\u0006J\u0011\u0010\u0087\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b\u0087\u0001\u0010\u0006J\u0011\u0010\u0088\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b\u0088\u0001\u0010\u0006J\u001a\u0010\u008a\u0001\u001a\u00020\u00072\u0007\u0010\u0089\u0001\u001a\u00020;H\u0014¢\u0006\u0005\b\u008a\u0001\u0010>J\u0011\u0010\u008b\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b\u008b\u0001\u0010\u0006J\u0011\u0010\u008c\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b\u008c\u0001\u0010\u0006J\u001b\u0010\u008e\u0001\u001a\u00020\u00072\u0007\u0010\u008d\u0001\u001a\u00020GH\u0016¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u0011\u0010\u0090\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b\u0090\u0001\u0010\u0006J\u001a\u0010\u0092\u0001\u001a\u00020\u00072\u0007\u0010\u0091\u0001\u001a\u00020 H\u0016¢\u0006\u0005\b\u0092\u0001\u0010#J\u001a\u0010\u0094\u0001\u001a\u00020\u00072\u0007\u0010\u0093\u0001\u001a\u00020 H\u0016¢\u0006\u0005\b\u0094\u0001\u0010#J\u0011\u0010\u0095\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b\u0095\u0001\u0010\u0006J'\u0010\u0099\u0001\u001a\u00020 2\u0007\u0010\u0096\u0001\u001a\u00020C2\n\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0097\u0001H\u0016¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u0011\u0010\u009b\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b\u009b\u0001\u0010\u0006J%\u0010\u009f\u0001\u001a\u00020\u00072\u0011\u0010\u009e\u0001\u001a\f\u0018\u00010\u009c\u0001j\u0005\u0018\u0001`\u009d\u0001H\u0016¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u0011\u0010¡\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b¡\u0001\u0010\u0006J\u0011\u0010¢\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b¢\u0001\u0010\u0006J\u0011\u0010£\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b£\u0001\u0010\u0006R*\u0010¥\u0001\u001a\u00030¤\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¥\u0001\u0010¦\u0001\u001a\u0006\b§\u0001\u0010¨\u0001\"\u0006\b©\u0001\u0010ª\u0001R*\u0010¬\u0001\u001a\u00030«\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¬\u0001\u0010\u00ad\u0001\u001a\u0006\b®\u0001\u0010¯\u0001\"\u0006\b°\u0001\u0010±\u0001R*\u0010³\u0001\u001a\u00030²\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b³\u0001\u0010´\u0001\u001a\u0006\bµ\u0001\u0010¶\u0001\"\u0006\b·\u0001\u0010¸\u0001R*\u0010º\u0001\u001a\u00030¹\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bº\u0001\u0010»\u0001\u001a\u0006\b¼\u0001\u0010½\u0001\"\u0006\b¾\u0001\u0010¿\u0001R\u001a\u0010Á\u0001\u001a\u00030À\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R\u001a\u0010Ä\u0001\u001a\u00030Ã\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÄ\u0001\u0010Å\u0001R\u0019\u0010Æ\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010Ç\u0001R\u0019\u0010È\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010Ç\u0001R\u001b\u0010É\u0001\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010Ê\u0001R\u001b\u0010Ë\u0001\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0001\u0010Ê\u0001R\u001b\u0010Ì\u0001\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010Í\u0001R\u0019\u0010Î\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010Ç\u0001R\u0019\u0010Ï\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010Ç\u0001R\u001a\u0010Ñ\u0001\u001a\u00030Ð\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÑ\u0001\u0010Ò\u0001R\u0019\u0010Ó\u0001\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001R\u001a\u0010Ö\u0001\u001a\u00030Õ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R\u001a\u0010Ù\u0001\u001a\u00030Ø\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÙ\u0001\u0010Ú\u0001R\u001a\u0010Ü\u0001\u001a\u00030Û\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÜ\u0001\u0010Ý\u0001R\u0019\u0010Þ\u0001\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÞ\u0001\u0010Ê\u0001R\u0019\u0010ß\u0001\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bß\u0001\u0010Ê\u0001R\u0019\u0010à\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bà\u0001\u0010Ç\u0001R\u0019\u0010á\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bá\u0001\u0010Ç\u0001R\u0019\u0010â\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bâ\u0001\u0010Ç\u0001R\u0019\u0010ã\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bã\u0001\u0010Ç\u0001R\u0019\u0010ä\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bä\u0001\u0010Ç\u0001R\u0019\u0010å\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bå\u0001\u0010Ç\u0001R\u0019\u0010æ\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bæ\u0001\u0010Ê\u0001R\u0019\u0010ç\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bç\u0001\u0010Ê\u0001R\u0019\u0010è\u0001\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bè\u0001\u0010Ô\u0001R\u0019\u0010é\u0001\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bé\u0001\u0010Ê\u0001R\u0019\u0010ê\u0001\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bê\u0001\u0010Ê\u0001R\u0019\u0010ë\u0001\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bë\u0001\u0010Ê\u0001R\u0019\u0010ì\u0001\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bì\u0001\u0010Ê\u0001R\u0018\u0010î\u0001\u001a\u00030í\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bî\u0001\u0010ï\u0001R\u0018\u0010ð\u0001\u001a\u00030í\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bð\u0001\u0010ï\u0001R\u001c\u0010ñ\u0001\u001a\u0005\u0018\u00010í\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bñ\u0001\u0010ï\u0001R\u001c\u0010ò\u0001\u001a\u0005\u0018\u00010í\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bò\u0001\u0010ï\u0001R\u001c\u0010ó\u0001\u001a\u0005\u0018\u00010í\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bó\u0001\u0010ï\u0001R\u001c\u0010õ\u0001\u001a\u0005\u0018\u00010ô\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bõ\u0001\u0010ö\u0001R\u001c\u0010÷\u0001\u001a\u0005\u0018\u00010ô\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b÷\u0001\u0010ö\u0001R\u001c\u0010ù\u0001\u001a\u0005\u0018\u00010ø\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bù\u0001\u0010ú\u0001R\u0019\u0010û\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bû\u0001\u0010Ç\u0001R\u001c\u0010ý\u0001\u001a\u0005\u0018\u00010ü\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bý\u0001\u0010þ\u0001R\u0016\u0010ÿ\u0001\u001a\u00020 8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÿ\u0001\u0010PR\u0016\u0010\u0081\u0002\u001a\u00020 8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0080\u0002\u0010PR$\u0010\u0085\u0002\u001a\t\u0012\u0004\u0012\u00020\u000e0\u0082\u0002*\u0004\u0018\u00010\u000e8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0083\u0002\u0010\u0084\u0002¨\u0006\u0088\u0002"}, d2 = {"Lcom/disney/wdpro/support/video/VideoPlayerActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "Lcom/disney/wdpro/support/widget/video/VideoMediaStreamListener;", "Lcom/disney/wdpro/support/util/ImageCallback;", "Lcom/disney/wdpro/support/widget/video/SwipeCallback;", "<init>", "()V", "", "toggleSubtitleDisplay", "trackClosedCaptionAnalytics", "", "getVideoCueTextByOrientation", "()Ljava/lang/String;", "initUIInteraction", "Landroid/view/View;", "view", "hideVideoCtasWithDelay", "(Landroid/view/View;)V", "ctaDeepLinkUrl", "ctaText", "setPrimaryCta", "(Ljava/lang/String;Ljava/lang/String;)V", "additionalCtaText", "additionalCtaDeepLinkUrl", "setSecondaryCta", "Lcom/disney/wdpro/support/video/VideoContentData;", "pushContent", "setDetailInfo", "(Lcom/disney/wdpro/support/video/VideoContentData;)V", "action", "trackActionAccessibilityButton", "(Landroid/view/View;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "isPlaying", "updateContentDescription", "(Z)V", "updateViewPlayPauseContentDescription", "(Landroid/view/View;Z)V", "muteView", "isMuted", "updateViewMuteContentDescription", "checkOrientationFromStart", "initPlayer", "", "buildAnalyticsMap", "()Ljava/util/Map;", "releasePlayer", "text", "displayRetryButton", "displayErrorMessage", "(Ljava/lang/String;Z)V", "hideErrorAndLoadingState", "isDisableTapControls", "displayLoadingState", "enableTapControls", "disableTapControls", Constants.BRAZE_WEBVIEW_URL_EXTRA, "isValidUrl", "(Ljava/lang/String;)Z", "Landroid/content/Intent;", "sourceIntent", "populateVideoContent", "(Landroid/content/Intent;)V", "showVideoControlsIfAccessibilityIsEnabled", "withSwipe", "finishVideo", "sendDismissActionAnalytics", "", "newVolume", "changeVolumeTo", "(I)V", "", "currentTime", "setTrackProgressBarPositionAccessibility", "(Landroid/view/View;J)V", "videoViewTime", "remainingTime", "setTrackCurrentAndRemainingTimeAccessibility", "(Landroid/view/View;JJ)V", "isCaptionManagerEnabled", "()Z", "show", "shouldDisplayCCButton", "shouldDisplayCC", "isAccessibilityEnabled", "updateProgress", "showVideoCtas", "videoProgressCtasView", "videoViewCtas", "closeVideoCta", "videoViewLandscapeCtas", "hideVideoCtas", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;)V", "seekProcessed", "skipToPrevious", "skipToNext", "isSkipNextAvailable", "mediaName", "getAssetId", "(Ljava/lang/String;)Ljava/lang/String;", "numberOfCTAsOnScreen", "pause", "hasFlexSpace", "showFullScreenUIWithFlexSpace", "showFullScreenUIWithoutFlexSpace", "setupVideo", "setupImage", "millis", "convertMillisToHhMmSs", "(J)Ljava/lang/String;", "rotationCueIcon", "showRotationCueMessage", "(Ljava/lang/String;)V", "showOrHideClosedCaptionButton", "isOrientationLandscape", "showPortraitClosedCaptionButton", "hidePortraitClosedCaptionButton", "showLandscapeClosedCaptionButton", "hideLandscapeClosedCaptionButton", "trackVideoProgressAnalytics", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onStart", "onResume", "onPause", "onStop", "onDestroy", "onVideoStateBuffering", "onVideoStateIdle", "onVideoStateEnded", "onPlaybackError", "intent", "onNewIntent", "onVideoStateStarted", "onVideoStateReady", "durationInMs", "onTimelineChanged", "(J)V", "onSeekProcessed", "isLoading", "onLoadingChanged", "hasFocus", "onWindowFocusChanged", "onBackPressed", "keyCode", "Landroid/view/KeyEvent;", "event", "onKeyDown", "(ILandroid/view/KeyEvent;)Z", "onSuccess", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "onError", "(Ljava/lang/Exception;)V", "onSwipeStarted", "onSwipeCancelled", "onSwipeCompleted", "Lcom/disney/wdpro/commons/monitor/ReachabilityMonitor;", "reachabilityMonitor", "Lcom/disney/wdpro/commons/monitor/ReachabilityMonitor;", "getReachabilityMonitor", "()Lcom/disney/wdpro/commons/monitor/ReachabilityMonitor;", "setReachabilityMonitor", "(Lcom/disney/wdpro/commons/monitor/ReachabilityMonitor;)V", "Lcom/disney/wdpro/support/video/VideoPlayerDelegate;", "videoPlayerDelegate", "Lcom/disney/wdpro/support/video/VideoPlayerDelegate;", "getVideoPlayerDelegate", "()Lcom/disney/wdpro/support/video/VideoPlayerDelegate;", "setVideoPlayerDelegate", "(Lcom/disney/wdpro/support/video/VideoPlayerDelegate;)V", "Lcom/disney/wdpro/facility/repository/ExperienceRepository;", "experienceRepository", "Lcom/disney/wdpro/facility/repository/ExperienceRepository;", "getExperienceRepository", "()Lcom/disney/wdpro/facility/repository/ExperienceRepository;", "setExperienceRepository", "(Lcom/disney/wdpro/facility/repository/ExperienceRepository;)V", "Lcom/disney/wdpro/commons/utils/GlueTextUtil;", "glueTextUtil", "Lcom/disney/wdpro/commons/utils/GlueTextUtil;", "getGlueTextUtil", "()Lcom/disney/wdpro/commons/utils/GlueTextUtil;", "setGlueTextUtil", "(Lcom/disney/wdpro/commons/utils/GlueTextUtil;)V", "Lcom/disney/wdpro/support/databinding/ActivityVideoPlayerBinding;", "binding", "Lcom/disney/wdpro/support/databinding/ActivityVideoPlayerBinding;", "Lcom/disney/wdpro/support/util/AccessibilityUtil;", "accessibilityUtil", "Lcom/disney/wdpro/support/util/AccessibilityUtil;", "accessibilityFirstPlay", "Z", "isVideoOnBackground", "videoUrl", "Ljava/lang/String;", "imageUrl", "gifLoopCount", "Ljava/lang/Integer;", "fill", "enableCapture", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "videoLastKnownPosition", "J", "Lcom/disney/wdpro/support/widget/video/VideoMediaStreamPlayable;", "videoMediaStreamPlayable", "Lcom/disney/wdpro/support/widget/video/VideoMediaStreamPlayable;", "Landroid/media/AudioManager;", "audioManager", "Landroid/media/AudioManager;", "Lcom/disney/wdpro/support/video/VideoPlayerActivity$DisplayConfig;", "displayConfig", "Lcom/disney/wdpro/support/video/VideoPlayerActivity$DisplayConfig;", "mediaTitle", "refTitle", "hasVideoMaxProgress", "isPrimaryCTAShowing", "isSecondaryCTAShowing", "isPrimaryLandscapeCTAShowing", "isSecondaryLandscapeCTAShowing", "isVideoMuted", "analyticsDiscoverySource", "analyticsScreenVariant", "videoDurationInSecs", "ctaVideoText", "ctaVideoDeepLinkUrl", "additionalVideoCtaText", "additionalVideoCtaDeepLinkUrl", "Ljava/lang/Runnable;", "updateProgressAction", "Ljava/lang/Runnable;", "seekProcessedAction", "hideAction", "runnableHideLeft", "runnableHideRight", "Lcom/disney/wdpro/support/widget/video/PlayerTouchDelegate;", "leftAreaTouchDelegate", "Lcom/disney/wdpro/support/widget/video/PlayerTouchDelegate;", "rightAreaTouchDelegate", "Lcom/disney/wdpro/support/widget/video/SwipeToCloseHelper;", "swipeToCloseHelper", "Lcom/disney/wdpro/support/widget/video/SwipeToCloseHelper;", "videoHasEnded", "Landroid/database/ContentObserver;", "volumeContentObserver", "Landroid/database/ContentObserver;", "isVideoPlaying", "getHasVideoFinished", "hasVideoFinished", "Lkotlinx/coroutines/flow/Flow;", "getOnClickEvents", "(Landroid/view/View;)Lkotlinx/coroutines/flow/Flow;", "onClickEvents", "Companion", "DisplayConfig", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nVideoPlayerActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoPlayerActivity.kt\ncom/disney/wdpro/support/video/VideoPlayerActivity\n+ 2 ColorDrawable.kt\nandroidx/core/graphics/drawable/ColorDrawableKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,1995:1\n28#2:1996\n1#3:1997\n37#4,2:1998\n*S KotlinDebug\n*F\n+ 1 VideoPlayerActivity.kt\ncom/disney/wdpro/support/video/VideoPlayerActivity\n*L\n343#1:1996\n1631#1:1998,2\n*E\n"})
public class VideoPlayerActivity extends BaseActivity implements VideoMediaStreamListener, ImageCallback, SwipeCallback {
    private static Insets defaultInsets;
    private static boolean isUnmutedByDefault;
    private AccessibilityUtil accessibilityUtil;
    private String additionalVideoCtaDeepLinkUrl;
    private String additionalVideoCtaText;
    private AudioManager audioManager;
    private ActivityVideoPlayerBinding binding;
    private String ctaVideoDeepLinkUrl;
    private String ctaVideoText;
    private boolean enableCapture;

    @Inject
    public ExperienceRepository experienceRepository;
    private boolean fill;
    private Integer gifLoopCount;

    @Inject
    public GlueTextUtil glueTextUtil;
    private Handler handler;
    private boolean hasVideoMaxProgress;
    private Runnable hideAction;
    private String imageUrl;
    private boolean isPrimaryCTAShowing;
    private boolean isPrimaryLandscapeCTAShowing;
    private boolean isSecondaryCTAShowing;
    private boolean isSecondaryLandscapeCTAShowing;
    private boolean isVideoMuted;
    private boolean isVideoOnBackground;
    private PlayerTouchDelegate leftAreaTouchDelegate;
    private String mediaTitle;

    @Inject
    public ReachabilityMonitor reachabilityMonitor;
    private String refTitle;
    private PlayerTouchDelegate rightAreaTouchDelegate;
    private Runnable runnableHideLeft;
    private Runnable runnableHideRight;
    private SwipeToCloseHelper swipeToCloseHelper;
    private long videoDurationInSecs;
    private boolean videoHasEnded;
    private VideoMediaStreamPlayable videoMediaStreamPlayable;

    @Inject
    public VideoPlayerDelegate videoPlayerDelegate;
    private String videoUrl;
    private ContentObserver volumeContentObserver;
    private boolean accessibilityFirstPlay = true;
    private long videoLastKnownPosition = -9223372036854775807L;
    private DisplayConfig displayConfig = DisplayConfig.VIDEO;
    private String analyticsDiscoverySource = "";
    private String analyticsScreenVariant = "";
    private final Runnable updateProgressAction = new Runnable() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$$ExternalSyntheticLambda10
        @Override // java.lang.Runnable
        public final void run() {
            VideoPlayerActivity.updateProgressAction$lambda$0(this.f$0);
        }
    };
    private final Runnable seekProcessedAction = new Runnable() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$$ExternalSyntheticLambda11
        @Override // java.lang.Runnable
        public final void run() {
            VideoPlayerActivity.seekProcessedAction$lambda$1(this.f$0);
        }
    };

    /* JADX INFO: compiled from: VideoPlayerActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/support/video/VideoPlayerActivity$DisplayConfig;", "", "(Ljava/lang/String;I)V", "VIDEO", "IMAGE", "UNKNOWN", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public enum DisplayConfig {
        VIDEO,
        IMAGE,
        UNKNOWN
    }

    /* JADX INFO: compiled from: VideoPlayerActivity.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DisplayConfig.values().length];
            try {
                iArr[DisplayConfig.VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DisplayConfig.IMAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamListener
    public void onVideoStateIdle() {
    }

    public final ReachabilityMonitor getReachabilityMonitor() {
        ReachabilityMonitor reachabilityMonitor = this.reachabilityMonitor;
        if (reachabilityMonitor != null) {
            return reachabilityMonitor;
        }
        Intrinsics.throwUninitializedPropertyAccessException("reachabilityMonitor");
        return null;
    }

    public final VideoPlayerDelegate getVideoPlayerDelegate() {
        VideoPlayerDelegate videoPlayerDelegate = this.videoPlayerDelegate;
        if (videoPlayerDelegate != null) {
            return videoPlayerDelegate;
        }
        Intrinsics.throwUninitializedPropertyAccessException("videoPlayerDelegate");
        return null;
    }

    public final ExperienceRepository getExperienceRepository() {
        ExperienceRepository experienceRepository = this.experienceRepository;
        if (experienceRepository != null) {
            return experienceRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("experienceRepository");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isVideoPlaying() {
        VideoMediaStreamPlayable videoMediaStreamPlayable = this.videoMediaStreamPlayable;
        if (videoMediaStreamPlayable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            videoMediaStreamPlayable = null;
        }
        return videoMediaStreamPlayable.isVideoPlaying();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getHasVideoFinished() {
        VideoMediaStreamPlayable videoMediaStreamPlayable = this.videoMediaStreamPlayable;
        if (videoMediaStreamPlayable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            videoMediaStreamPlayable = null;
        }
        return videoMediaStreamPlayable.isVideoEnded();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateProgressAction$lambda$0(VideoPlayerActivity videoPlayerActivity) {
        Intrinsics.checkNotNullParameter(videoPlayerActivity, "this$0");
        videoPlayerActivity.updateProgress();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void seekProcessedAction$lambda$1(VideoPlayerActivity videoPlayerActivity) {
        Intrinsics.checkNotNullParameter(videoPlayerActivity, "this$0");
        videoPlayerActivity.seekProcessed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity
    protected void onCreate(Bundle savedInstanceState) {
        VideoPlayer videoSection;
        VideoPlayer videoSection2;
        VideoPlayer videoSection3;
        VideoProgressBar progressBar;
        VideoPlayer videoSection4;
        VideoProgressBar progressBar2;
        VideoPlayer videoSection5;
        VideoProgressBar progressBar3;
        super.onCreate(savedInstanceState);
        ActivityVideoPlayerBinding activityVideoPlayerBindingInflate = ActivityVideoPlayerBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityVideoPlayerBindingInflate, "inflate(layoutInflater)");
        this.binding = activityVideoPlayerBindingInflate;
        String backgroundColor = null;
        if (activityVideoPlayerBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBindingInflate = null;
        }
        ConstraintLayout root = activityVideoPlayerBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "binding.root");
        setContentView(root);
        ActivityVideoPlayerBinding activityVideoPlayerBinding = this.binding;
        if (activityVideoPlayerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding = null;
        }
        ViewCompat.setOnApplyWindowInsetsListener(activityVideoPlayerBinding.getRoot(), new OnApplyWindowInsetsListener() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$$ExternalSyntheticLambda0
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return VideoPlayerActivity.onCreate$lambda$3(view, windowInsetsCompat);
            }
        });
        this.hideAction = new Runnable() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                VideoPlayerActivity.onCreate$lambda$4(this.f$0);
            }
        };
        this.runnableHideLeft = new Runnable() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                VideoPlayerActivity.onCreate$lambda$5(this.f$0);
            }
        };
        this.runnableHideRight = new Runnable() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                VideoPlayerActivity.onCreate$lambda$6(this.f$0);
            }
        };
        this.leftAreaTouchDelegate = new PlayerTouchDelegate() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity.onCreate.5
            @Override // com.disney.wdpro.support.widget.video.PlayerTouchDelegate
            public void onClick() {
                VideoPlayerActivity.this.showVideoCtas();
                VideoPlayerActivity videoPlayerActivity = VideoPlayerActivity.this;
                ActivityVideoPlayerBinding activityVideoPlayerBinding2 = videoPlayerActivity.binding;
                if (activityVideoPlayerBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoPlayerBinding2 = null;
                }
                VideoDisneyView videoDisneyView = activityVideoPlayerBinding2.videoPlayerView;
                Intrinsics.checkNotNullExpressionValue(videoDisneyView, "binding.videoPlayerView");
                videoPlayerActivity.hideVideoCtasWithDelay(videoDisneyView);
            }

            @Override // com.disney.wdpro.support.widget.video.PlayerTouchDelegate
            public void onDoubleTap() {
                VideoPlayerActivity.this.skipToPrevious();
            }
        };
        this.rightAreaTouchDelegate = new PlayerTouchDelegate() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity.onCreate.6
            @Override // com.disney.wdpro.support.widget.video.PlayerTouchDelegate
            public void onClick() {
                VideoPlayerActivity.this.showVideoCtas();
                VideoPlayerActivity videoPlayerActivity = VideoPlayerActivity.this;
                ActivityVideoPlayerBinding activityVideoPlayerBinding2 = videoPlayerActivity.binding;
                if (activityVideoPlayerBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoPlayerBinding2 = null;
                }
                VideoDisneyView videoDisneyView = activityVideoPlayerBinding2.videoPlayerView;
                Intrinsics.checkNotNullExpressionValue(videoDisneyView, "binding.videoPlayerView");
                videoPlayerActivity.hideVideoCtasWithDelay(videoDisneyView);
            }

            @Override // com.disney.wdpro.support.widget.video.PlayerTouchDelegate
            public void onDoubleTap() {
                VideoPlayerActivity.this.skipToNext();
            }
        };
        ActivityVideoPlayerBinding activityVideoPlayerBinding2 = this.binding;
        if (activityVideoPlayerBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding2 = null;
        }
        activityVideoPlayerBinding2.uiContainer.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity.onCreate.7
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                ActivityVideoPlayerBinding activityVideoPlayerBinding3 = VideoPlayerActivity.this.binding;
                if (activityVideoPlayerBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoPlayerBinding3 = null;
                }
                activityVideoPlayerBinding3.uiContainer.getViewTreeObserver().removeOnPreDrawListener(this);
                VideoPlayerActivity.this.initUIInteraction();
                return true;
            }
        });
        ActivityVideoPlayerBinding activityVideoPlayerBinding3 = this.binding;
        if (activityVideoPlayerBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding3 = null;
        }
        VideoDisneyView videoDisneyView = activityVideoPlayerBinding3.videoPlayerView;
        Intrinsics.checkNotNull(videoDisneyView, "null cannot be cast to non-null type com.disney.wdpro.support.widget.video.VideoMediaStreamPlayable");
        this.videoMediaStreamPlayable = videoDisneyView;
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "intent");
        populateVideoContent(intent);
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.getInstance(this);
        Intrinsics.checkNotNullExpressionValue(accessibilityUtil, "getInstance(this)");
        this.accessibilityUtil = accessibilityUtil;
        getWindow().addFlags(128);
        ActivityVideoPlayerBinding activityVideoPlayerBinding4 = this.binding;
        if (activityVideoPlayerBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding4 = null;
        }
        activityVideoPlayerBinding4.uiContainer.setBackground(new ColorDrawable(-16777216));
        this.handler = new Handler();
        Object systemService = getSystemService("audio");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.audioManager = (AudioManager) systemService;
        Handler handler = this.handler;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handler");
            handler = null;
        }
        ContentObserver contentObserver = new ContentObserver(handler) { // from class: com.disney.wdpro.support.video.VideoPlayerActivity.onCreate.8
            @Override // android.database.ContentObserver
            public void onChange(boolean selfChange) {
                super.onChange(selfChange);
                AudioManager audioManager = VideoPlayerActivity.this.audioManager;
                if (audioManager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("audioManager");
                    audioManager = null;
                }
                VideoPlayerActivity.this.changeVolumeTo(audioManager.getStreamVolume(3));
            }
        };
        this.volumeContentObserver = contentObserver;
        getApplicationContext().getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, contentObserver);
        ActivityVideoPlayerBinding activityVideoPlayerBinding5 = this.binding;
        if (activityVideoPlayerBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding5 = null;
        }
        activityVideoPlayerBinding5.closedCaptionButton.setTag(Boolean.FALSE);
        ActivityVideoPlayerBinding activityVideoPlayerBinding6 = this.binding;
        if (activityVideoPlayerBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding6 = null;
        }
        activityVideoPlayerBinding6.closeVideoButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoPlayerActivity.onCreate$lambda$8(this.f$0, view);
            }
        });
        ActivityVideoPlayerBinding activityVideoPlayerBinding7 = this.binding;
        if (activityVideoPlayerBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding7 = null;
        }
        activityVideoPlayerBinding7.videoTime.setText(convertMillisToHhMmSs(0L));
        ActivityVideoPlayerBinding activityVideoPlayerBinding8 = this.binding;
        if (activityVideoPlayerBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding8 = null;
        }
        activityVideoPlayerBinding8.videoTotalTime.setText(convertMillisToHhMmSs(0L));
        ActivityVideoPlayerBinding activityVideoPlayerBinding9 = this.binding;
        if (activityVideoPlayerBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding9 = null;
        }
        activityVideoPlayerBinding9.videoSeekbar.setProgress(0);
        ActivityVideoPlayerBinding activityVideoPlayerBinding10 = this.binding;
        if (activityVideoPlayerBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding10 = null;
        }
        Drawable thumb = activityVideoPlayerBinding10.videoSeekbar.getThumb();
        ExperienceInfo.Config configuration = getExperienceRepository().getConfiguration();
        thumb.setTint(ViewUtil.computeEffectiveColor(this, (configuration == null || (videoSection5 = configuration.getVideoSection()) == null || (progressBar3 = videoSection5.getProgressBar()) == null) ? null : progressBar3.getDotColor(), R$color.video_full_screen_default_background_color));
        ActivityVideoPlayerBinding activityVideoPlayerBinding11 = this.binding;
        if (activityVideoPlayerBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding11 = null;
        }
        Drawable progressDrawable = activityVideoPlayerBinding11.videoSeekbar.getProgressDrawable();
        ExperienceInfo.Config configuration2 = getExperienceRepository().getConfiguration();
        progressDrawable.setTint(ViewUtil.computeEffectiveColor(this, (configuration2 == null || (videoSection4 = configuration2.getVideoSection()) == null || (progressBar2 = videoSection4.getProgressBar()) == null) ? null : progressBar2.getBackgroundColor(), R$color.video_full_screen_default_background_color));
        ActivityVideoPlayerBinding activityVideoPlayerBinding12 = this.binding;
        if (activityVideoPlayerBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding12 = null;
        }
        AppCompatSeekBar appCompatSeekBar = activityVideoPlayerBinding12.videoSeekbar;
        ExperienceInfo.Config configuration3 = getExperienceRepository().getConfiguration();
        appCompatSeekBar.setProgressTintList(ColorStateList.valueOf(ViewUtil.computeEffectiveColor(this, (configuration3 == null || (videoSection3 = configuration3.getVideoSection()) == null || (progressBar = videoSection3.getProgressBar()) == null) ? null : progressBar.getFillColor(), R$color.video_full_screen_default_background_color)));
        ActivityVideoPlayerBinding activityVideoPlayerBinding13 = this.binding;
        if (activityVideoPlayerBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding13 = null;
        }
        ProgressBar progressBar4 = activityVideoPlayerBinding13.volumeProgressBar;
        AudioManager audioManager = this.audioManager;
        if (audioManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioManager");
            audioManager = null;
        }
        progressBar4.setMax(audioManager.getStreamMaxVolume(3));
        ActivityVideoPlayerBinding activityVideoPlayerBinding14 = this.binding;
        if (activityVideoPlayerBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding14 = null;
        }
        activityVideoPlayerBinding14.videoRetry.setText(GlueTextUtilKt.asGlueText(getString(R$string.video_full_screen_retry_message)));
        ActivityVideoPlayerBinding activityVideoPlayerBinding15 = this.binding;
        if (activityVideoPlayerBinding15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding15 = null;
        }
        TextView textView = activityVideoPlayerBinding15.videoRetry;
        ActivityVideoPlayerBinding activityVideoPlayerBinding16 = this.binding;
        if (activityVideoPlayerBinding16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding16 = null;
        }
        textView.setPaintFlags(activityVideoPlayerBinding16.videoRetry.getPaintFlags() | 8);
        ActivityVideoPlayerBinding activityVideoPlayerBinding17 = this.binding;
        if (activityVideoPlayerBinding17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding17 = null;
        }
        activityVideoPlayerBinding17.videoRetry.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoPlayerActivity.onCreate$lambda$9(this.f$0, view);
            }
        });
        ActivityVideoPlayerBinding activityVideoPlayerBinding18 = this.binding;
        if (activityVideoPlayerBinding18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding18 = null;
        }
        activityVideoPlayerBinding18.closedCaptionButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoPlayerActivity.onCreate$lambda$10(this.f$0, view);
            }
        });
        ActivityVideoPlayerBinding activityVideoPlayerBinding19 = this.binding;
        if (activityVideoPlayerBinding19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding19 = null;
        }
        activityVideoPlayerBinding19.closedCaptionLandscapeButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoPlayerActivity.onCreate$lambda$11(this.f$0, view);
            }
        });
        ActivityVideoPlayerBinding activityVideoPlayerBinding20 = this.binding;
        if (activityVideoPlayerBinding20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding20 = null;
        }
        ViewCompat.setAccessibilityDelegate(activityVideoPlayerBinding20.closeVideoButton, new AccessibilityDelegateCompat() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity.onCreate.14
            public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                ActivityVideoPlayerBinding activityVideoPlayerBinding21 = VideoPlayerActivity.this.binding;
                if (activityVideoPlayerBinding21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoPlayerBinding21 = null;
                }
                info.setTraversalAfter(activityVideoPlayerBinding21.videoPlayerView);
                super.onInitializeAccessibilityNodeInfo(host, info);
            }
        });
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass15(null), 3, (Object) null);
        ActivityVideoPlayerBinding activityVideoPlayerBinding21 = this.binding;
        if (activityVideoPlayerBinding21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding21 = null;
        }
        activityVideoPlayerBinding21.videoVolume.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoPlayerActivity.onCreate$lambda$12(this.f$0, view);
            }
        });
        ActivityVideoPlayerBinding activityVideoPlayerBinding22 = this.binding;
        if (activityVideoPlayerBinding22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding22 = null;
        }
        activityVideoPlayerBinding22.videoVolumeLandscape.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoPlayerActivity.onCreate$lambda$13(this.f$0, view);
            }
        });
        String strAsGlueText = GlueTextUtilKt.asGlueText(getString(R$string.cb_videoPlayer_rotation_cue_icon));
        if (getVideoPlayerDelegate().isCueAlertEnabled() && strAsGlueText.length() > 0) {
            showRotationCueMessage(strAsGlueText);
        }
        VideoMediaStreamPlayable videoMediaStreamPlayable = this.videoMediaStreamPlayable;
        if (videoMediaStreamPlayable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            videoMediaStreamPlayable = null;
        }
        ExperienceInfo.Config configuration4 = getExperienceRepository().getConfiguration();
        videoMediaStreamPlayable.onVideoShutterBackgroundColor(ViewUtil.computeEffectiveColor(this, (configuration4 == null || (videoSection2 = configuration4.getVideoSection()) == null) ? null : videoSection2.getBackgroundColor(), R$color.video_full_screen_default_background_color));
        VideoMediaStreamPlayable videoMediaStreamPlayable2 = this.videoMediaStreamPlayable;
        if (videoMediaStreamPlayable2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            videoMediaStreamPlayable2 = null;
        }
        ExperienceInfo.Config configuration5 = getExperienceRepository().getConfiguration();
        if (configuration5 != null && (videoSection = configuration5.getVideoSection()) != null) {
            backgroundColor = videoSection.getBackgroundColor();
        }
        videoMediaStreamPlayable2.onVideoBackgroundResource(ViewUtil.computeEffectiveColor(this, backgroundColor, R$color.video_full_screen_default_background_color));
        showVideoCtas();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat onCreate$lambda$3(View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "insets");
        Insets insets = defaultInsets;
        if (insets == null) {
            insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
            defaultInsets = insets;
        }
        defaultInsets = insets;
        return windowInsetsCompat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$4(VideoPlayerActivity videoPlayerActivity) {
        Intrinsics.checkNotNullParameter(videoPlayerActivity, "this$0");
        ActivityVideoPlayerBinding activityVideoPlayerBinding = videoPlayerActivity.binding;
        ActivityVideoPlayerBinding activityVideoPlayerBinding2 = null;
        if (activityVideoPlayerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding = null;
        }
        ConstraintLayout constraintLayout = activityVideoPlayerBinding.videoCtasWrapper;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "binding.videoCtasWrapper");
        ActivityVideoPlayerBinding activityVideoPlayerBinding3 = videoPlayerActivity.binding;
        if (activityVideoPlayerBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding3 = null;
        }
        ConstraintLayout constraintLayout2 = activityVideoPlayerBinding3.ctasWrapper;
        Intrinsics.checkNotNullExpressionValue(constraintLayout2, "binding.ctasWrapper");
        ActivityVideoPlayerBinding activityVideoPlayerBinding4 = videoPlayerActivity.binding;
        if (activityVideoPlayerBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding4 = null;
        }
        TextView textView = activityVideoPlayerBinding4.closeVideoButton;
        Intrinsics.checkNotNullExpressionValue(textView, "binding.closeVideoButton");
        ActivityVideoPlayerBinding activityVideoPlayerBinding5 = videoPlayerActivity.binding;
        if (activityVideoPlayerBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityVideoPlayerBinding2 = activityVideoPlayerBinding5;
        }
        ConstraintLayout constraintLayout3 = activityVideoPlayerBinding2.ctasLandscapeWrapper;
        Intrinsics.checkNotNullExpressionValue(constraintLayout3, "binding.ctasLandscapeWrapper");
        videoPlayerActivity.hideVideoCtas(constraintLayout, constraintLayout2, textView, constraintLayout3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$5(VideoPlayerActivity videoPlayerActivity) {
        Intrinsics.checkNotNullParameter(videoPlayerActivity, "this$0");
        ActivityVideoPlayerBinding activityVideoPlayerBinding = videoPlayerActivity.binding;
        ActivityVideoPlayerBinding activityVideoPlayerBinding2 = null;
        if (activityVideoPlayerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding = null;
        }
        activityVideoPlayerBinding.leftBackwardBackground.setVisibility(8);
        ActivityVideoPlayerBinding activityVideoPlayerBinding3 = videoPlayerActivity.binding;
        if (activityVideoPlayerBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding3 = null;
        }
        activityVideoPlayerBinding3.iconLeftBackward.setVisibility(8);
        ActivityVideoPlayerBinding activityVideoPlayerBinding4 = videoPlayerActivity.binding;
        if (activityVideoPlayerBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityVideoPlayerBinding2 = activityVideoPlayerBinding4;
        }
        activityVideoPlayerBinding2.iconVideoBackward.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$6(VideoPlayerActivity videoPlayerActivity) {
        Intrinsics.checkNotNullParameter(videoPlayerActivity, "this$0");
        ActivityVideoPlayerBinding activityVideoPlayerBinding = videoPlayerActivity.binding;
        ActivityVideoPlayerBinding activityVideoPlayerBinding2 = null;
        if (activityVideoPlayerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding = null;
        }
        activityVideoPlayerBinding.rightForwardBackground.setVisibility(8);
        ActivityVideoPlayerBinding activityVideoPlayerBinding3 = videoPlayerActivity.binding;
        if (activityVideoPlayerBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding3 = null;
        }
        activityVideoPlayerBinding3.iconVideoForward.setVisibility(8);
        ActivityVideoPlayerBinding activityVideoPlayerBinding4 = videoPlayerActivity.binding;
        if (activityVideoPlayerBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityVideoPlayerBinding2 = activityVideoPlayerBinding4;
        }
        activityVideoPlayerBinding2.iconRightForward.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$8(VideoPlayerActivity videoPlayerActivity, View view) {
        Intrinsics.checkNotNullParameter(videoPlayerActivity, "this$0");
        finishVideo$default(videoPlayerActivity, false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$9(VideoPlayerActivity videoPlayerActivity, View view) {
        Intrinsics.checkNotNullParameter(videoPlayerActivity, "this$0");
        videoPlayerActivity.initPlayer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$10(VideoPlayerActivity videoPlayerActivity, View view) {
        Intrinsics.checkNotNullParameter(videoPlayerActivity, "this$0");
        videoPlayerActivity.toggleSubtitleDisplay();
        videoPlayerActivity.trackClosedCaptionAnalytics();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$11(VideoPlayerActivity videoPlayerActivity, View view) {
        Intrinsics.checkNotNullParameter(videoPlayerActivity, "this$0");
        videoPlayerActivity.toggleSubtitleDisplay();
        videoPlayerActivity.trackClosedCaptionAnalytics();
    }

    /* JADX INFO: renamed from: com.disney.wdpro.support.video.VideoPlayerActivity$onCreate$15, reason: invalid class name */
    /* JADX INFO: compiled from: VideoPlayerActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.wdpro.support.video.VideoPlayerActivity$onCreate$15", f = "VideoPlayerActivity.kt", i = {}, l = {425}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass15 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass15(Continuation<? super AnonymousClass15> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VideoPlayerActivity.this.new AnonymousClass15(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VideoPlayerActivity videoPlayerActivity = VideoPlayerActivity.this;
                ActivityVideoPlayerBinding activityVideoPlayerBinding = videoPlayerActivity.binding;
                if (activityVideoPlayerBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoPlayerBinding = null;
                }
                Flow flowDebounce = FlowKt.debounce(videoPlayerActivity.getOnClickEvents(activityVideoPlayerBinding.videoPlayPause), 300L);
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(VideoPlayerActivity.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(flowDebounce, anonymousClass1, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.disney.wdpro.support.video.VideoPlayerActivity$onCreate$15$1, reason: invalid class name */
        /* JADX INFO: compiled from: VideoPlayerActivity.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;"}, k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.wdpro.support.video.VideoPlayerActivity$onCreate$15$1", f = "VideoPlayerActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<View, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ VideoPlayerActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(VideoPlayerActivity videoPlayerActivity, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = videoPlayerActivity;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            public final Object invoke(View view, Continuation<? super Unit> continuation) {
                return create(view, continuation).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Map<String, String> mapBuildAnalyticsMap = this.this$0.buildAnalyticsMap();
                    ActivityVideoPlayerBinding activityVideoPlayerBinding = null;
                    if (this.this$0.isVideoPlaying()) {
                        this.this$0.pause();
                        ActivityVideoPlayerBinding activityVideoPlayerBinding2 = this.this$0.binding;
                        if (activityVideoPlayerBinding2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityVideoPlayerBinding2 = null;
                        }
                        activityVideoPlayerBinding2.videoPlayPause.setText(this.this$0.getString(R$string.icon_video_media_player_play_button));
                        this.this$0.showVideoCtas();
                        this.this$0.getVideoPlayerDelegate().trackAction("VideoPause", mapBuildAnalyticsMap);
                    } else {
                        this.this$0.isVideoOnBackground = false;
                        if (this.this$0.getHasVideoFinished()) {
                            VideoMediaStreamPlayable videoMediaStreamPlayable = this.this$0.videoMediaStreamPlayable;
                            if (videoMediaStreamPlayable == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                                videoMediaStreamPlayable = null;
                            }
                            videoMediaStreamPlayable.seek(0L);
                            ActivityVideoPlayerBinding activityVideoPlayerBinding3 = this.this$0.binding;
                            if (activityVideoPlayerBinding3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activityVideoPlayerBinding3 = null;
                            }
                            activityVideoPlayerBinding3.videoPlayPause.setText(this.this$0.getString(R$string.icon_video_media_player_pause_button));
                        }
                        VideoMediaStreamPlayable videoMediaStreamPlayable2 = this.this$0.videoMediaStreamPlayable;
                        if (videoMediaStreamPlayable2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                            videoMediaStreamPlayable2 = null;
                        }
                        videoMediaStreamPlayable2.play();
                        ActivityVideoPlayerBinding activityVideoPlayerBinding4 = this.this$0.binding;
                        if (activityVideoPlayerBinding4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityVideoPlayerBinding4 = null;
                        }
                        activityVideoPlayerBinding4.videoPlayPause.setText(this.this$0.getString(R$string.icon_video_media_player_pause_button));
                        VideoPlayerActivity videoPlayerActivity = this.this$0;
                        ActivityVideoPlayerBinding activityVideoPlayerBinding5 = videoPlayerActivity.binding;
                        if (activityVideoPlayerBinding5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityVideoPlayerBinding5 = null;
                        }
                        ConstraintLayout constraintLayout = activityVideoPlayerBinding5.videoCtasWrapper;
                        Intrinsics.checkNotNullExpressionValue(constraintLayout, "binding.videoCtasWrapper");
                        ActivityVideoPlayerBinding activityVideoPlayerBinding6 = this.this$0.binding;
                        if (activityVideoPlayerBinding6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityVideoPlayerBinding6 = null;
                        }
                        ConstraintLayout constraintLayout2 = activityVideoPlayerBinding6.ctasWrapper;
                        Intrinsics.checkNotNullExpressionValue(constraintLayout2, "binding.ctasWrapper");
                        ActivityVideoPlayerBinding activityVideoPlayerBinding7 = this.this$0.binding;
                        if (activityVideoPlayerBinding7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityVideoPlayerBinding7 = null;
                        }
                        TextView textView = activityVideoPlayerBinding7.closeVideoButton;
                        Intrinsics.checkNotNullExpressionValue(textView, "binding.closeVideoButton");
                        ActivityVideoPlayerBinding activityVideoPlayerBinding8 = this.this$0.binding;
                        if (activityVideoPlayerBinding8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityVideoPlayerBinding8 = null;
                        }
                        ConstraintLayout constraintLayout3 = activityVideoPlayerBinding8.ctasLandscapeWrapper;
                        Intrinsics.checkNotNullExpressionValue(constraintLayout3, "binding.ctasLandscapeWrapper");
                        videoPlayerActivity.hideVideoCtas(constraintLayout, constraintLayout2, textView, constraintLayout3);
                        this.this$0.getVideoPlayerDelegate().trackAction("VideoPlay", mapBuildAnalyticsMap);
                    }
                    VideoPlayerActivity videoPlayerActivity2 = this.this$0;
                    ActivityVideoPlayerBinding activityVideoPlayerBinding9 = videoPlayerActivity2.binding;
                    if (activityVideoPlayerBinding9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityVideoPlayerBinding = activityVideoPlayerBinding9;
                    }
                    TextView textView2 = activityVideoPlayerBinding.videoPlayPause;
                    Intrinsics.checkNotNullExpressionValue(textView2, "binding.videoPlayPause");
                    videoPlayerActivity2.updateViewPlayPauseContentDescription(textView2, this.this$0.isVideoPlaying());
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void onCreate$lambda$12(VideoPlayerActivity videoPlayerActivity, View view) {
        Intrinsics.checkNotNullParameter(videoPlayerActivity, "this$0");
        Map<String, String> mapBuildAnalyticsMap = videoPlayerActivity.buildAnalyticsMap();
        VideoMediaStreamPlayable videoMediaStreamPlayable = videoPlayerActivity.videoMediaStreamPlayable;
        ActivityVideoPlayerBinding activityVideoPlayerBinding = null;
        if (videoMediaStreamPlayable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            videoMediaStreamPlayable = null;
        }
        if (videoMediaStreamPlayable.isVideoMuted()) {
            videoPlayerActivity.isVideoMuted = false;
            ActivityVideoPlayerBinding activityVideoPlayerBinding2 = videoPlayerActivity.binding;
            if (activityVideoPlayerBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding2 = null;
            }
            activityVideoPlayerBinding2.videoVolume.setText(videoPlayerActivity.getString(R$string.icon_video_media_player_sound_on_button));
            VideoMediaStreamPlayable videoMediaStreamPlayable2 = videoPlayerActivity.videoMediaStreamPlayable;
            if (videoMediaStreamPlayable2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                videoMediaStreamPlayable2 = null;
            }
            videoMediaStreamPlayable2.toggleSound(false);
            videoPlayerActivity.getVideoPlayerDelegate().trackAction("Volume_On", mapBuildAnalyticsMap);
        } else {
            videoPlayerActivity.isVideoMuted = true;
            ActivityVideoPlayerBinding activityVideoPlayerBinding3 = videoPlayerActivity.binding;
            if (activityVideoPlayerBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding3 = null;
            }
            activityVideoPlayerBinding3.videoVolume.setText(videoPlayerActivity.getString(R$string.icon_video_media_player_sound_off_button));
            VideoMediaStreamPlayable videoMediaStreamPlayable3 = videoPlayerActivity.videoMediaStreamPlayable;
            if (videoMediaStreamPlayable3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                videoMediaStreamPlayable3 = null;
            }
            videoMediaStreamPlayable3.toggleSound(true);
            videoPlayerActivity.getVideoPlayerDelegate().trackAction("Volume_Off", mapBuildAnalyticsMap);
        }
        ActivityVideoPlayerBinding activityVideoPlayerBinding4 = videoPlayerActivity.binding;
        if (activityVideoPlayerBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityVideoPlayerBinding = activityVideoPlayerBinding4;
        }
        TextView textView = activityVideoPlayerBinding.videoVolume;
        Intrinsics.checkNotNullExpressionValue(textView, "binding.videoVolume");
        videoPlayerActivity.updateViewMuteContentDescription(textView, videoPlayerActivity.isVideoMuted);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void onCreate$lambda$13(VideoPlayerActivity videoPlayerActivity, View view) {
        Intrinsics.checkNotNullParameter(videoPlayerActivity, "this$0");
        Map<String, String> mapBuildAnalyticsMap = videoPlayerActivity.buildAnalyticsMap();
        VideoMediaStreamPlayable videoMediaStreamPlayable = videoPlayerActivity.videoMediaStreamPlayable;
        ActivityVideoPlayerBinding activityVideoPlayerBinding = null;
        if (videoMediaStreamPlayable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            videoMediaStreamPlayable = null;
        }
        if (videoMediaStreamPlayable.isVideoMuted()) {
            videoPlayerActivity.isVideoMuted = false;
            ActivityVideoPlayerBinding activityVideoPlayerBinding2 = videoPlayerActivity.binding;
            if (activityVideoPlayerBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding2 = null;
            }
            activityVideoPlayerBinding2.videoVolumeLandscape.setText(videoPlayerActivity.getString(R$string.icon_video_media_player_sound_on_button));
            VideoMediaStreamPlayable videoMediaStreamPlayable2 = videoPlayerActivity.videoMediaStreamPlayable;
            if (videoMediaStreamPlayable2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                videoMediaStreamPlayable2 = null;
            }
            videoMediaStreamPlayable2.toggleSound(false);
            videoPlayerActivity.getVideoPlayerDelegate().trackAction("Volume_Off", mapBuildAnalyticsMap);
        } else {
            videoPlayerActivity.isVideoMuted = true;
            ActivityVideoPlayerBinding activityVideoPlayerBinding3 = videoPlayerActivity.binding;
            if (activityVideoPlayerBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding3 = null;
            }
            activityVideoPlayerBinding3.videoVolumeLandscape.setText(videoPlayerActivity.getString(R$string.icon_video_media_player_sound_off_button));
            VideoMediaStreamPlayable videoMediaStreamPlayable3 = videoPlayerActivity.videoMediaStreamPlayable;
            if (videoMediaStreamPlayable3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                videoMediaStreamPlayable3 = null;
            }
            videoMediaStreamPlayable3.toggleSound(true);
            videoPlayerActivity.getVideoPlayerDelegate().trackAction("Volume_On", mapBuildAnalyticsMap);
        }
        ActivityVideoPlayerBinding activityVideoPlayerBinding4 = videoPlayerActivity.binding;
        if (activityVideoPlayerBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityVideoPlayerBinding = activityVideoPlayerBinding4;
        }
        TextView textView = activityVideoPlayerBinding.videoVolume;
        Intrinsics.checkNotNullExpressionValue(textView, "binding.videoVolume");
        videoPlayerActivity.updateViewMuteContentDescription(textView, videoPlayerActivity.isVideoMuted);
    }

    private final void toggleSubtitleDisplay() {
        ActivityVideoPlayerBinding activityVideoPlayerBinding = this.binding;
        if (activityVideoPlayerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding = null;
        }
        Object tag = activityVideoPlayerBinding.closedCaptionButton.getTag();
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Boolean");
        toggleSubtitleDisplay(!((Boolean) tag).booleanValue());
    }

    private final void trackClosedCaptionAnalytics() {
        Map<String, String> mapBuildAnalyticsMap = buildAnalyticsMap();
        mapBuildAnalyticsMap.put("discovery.source", this.analyticsDiscoverySource);
        mapBuildAnalyticsMap.put("screen.variant", this.analyticsScreenVariant);
        String str = this.mediaTitle;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaTitle");
            str = null;
        }
        mapBuildAnalyticsMap.put("page.detailname", str);
        getVideoPlayerDelegate().trackAction("ClosedCaptioning", mapBuildAnalyticsMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<View> getOnClickEvents(View view) {
        return FlowKt.callbackFlow(new VideoPlayerActivity$onClickEvents$1(view, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        int i = newConfig.orientation;
        SwipeToCloseHelper swipeToCloseHelper = this.swipeToCloseHelper;
        if (swipeToCloseHelper != null) {
            swipeToCloseHelper.onLandscapeModeActive(isOrientationLandscape());
        }
        Display display = getDisplay();
        ActivityVideoPlayerBinding activityVideoPlayerBinding = null;
        final Integer numValueOf = display != null ? Integer.valueOf(display.getRotation()) : null;
        ActivityVideoPlayerBinding activityVideoPlayerBinding2 = this.binding;
        if (activityVideoPlayerBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding2 = null;
        }
        ViewCompat.setOnApplyWindowInsetsListener(activityVideoPlayerBinding2.getRoot(), new OnApplyWindowInsetsListener() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$$ExternalSyntheticLambda12
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return VideoPlayerActivity.onConfigurationChanged$lambda$14(this.f$0, numValueOf, view, windowInsetsCompat);
            }
        });
        Map<String, String> mapBuildAnalyticsMap = buildAnalyticsMap();
        if (i == 2) {
            this.analyticsScreenVariant = "Landscape";
            mapBuildAnalyticsMap.put("screen.variant", "Landscape");
            ActivityVideoPlayerBinding activityVideoPlayerBinding3 = this.binding;
            if (activityVideoPlayerBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding3 = null;
            }
            activityVideoPlayerBinding3.videoPopUpMessage.setText(getVideoCueTextByOrientation());
            ActivityVideoPlayerBinding activityVideoPlayerBinding4 = this.binding;
            if (activityVideoPlayerBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding4 = null;
            }
            activityVideoPlayerBinding4.videoVolumeLandscape.setVisibility(0);
            ActivityVideoPlayerBinding activityVideoPlayerBinding5 = this.binding;
            if (activityVideoPlayerBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding5 = null;
            }
            activityVideoPlayerBinding5.videoVolume.setVisibility(8);
            ActivityVideoPlayerBinding activityVideoPlayerBinding6 = this.binding;
            if (activityVideoPlayerBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding6 = null;
            }
            activityVideoPlayerBinding6.closedCaptionLandscapeButton.setVisibility(shouldDisplayCCButton() ? 0 : 8);
            ActivityVideoPlayerBinding activityVideoPlayerBinding7 = this.binding;
            if (activityVideoPlayerBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding7 = null;
            }
            activityVideoPlayerBinding7.closedCaptionButton.setVisibility(8);
            String str = this.ctaVideoDeepLinkUrl;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ctaVideoDeepLinkUrl");
                str = null;
            }
            String str2 = this.ctaVideoText;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ctaVideoText");
                str2 = null;
            }
            setPrimaryCta(str, str2);
            String str3 = this.additionalVideoCtaText;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("additionalVideoCtaText");
                str3 = null;
            }
            String str4 = this.additionalVideoCtaDeepLinkUrl;
            if (str4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("additionalVideoCtaDeepLinkUrl");
                str4 = null;
            }
            setSecondaryCta(str3, str4);
            if (this.isPrimaryLandscapeCTAShowing) {
                ActivityVideoPlayerBinding activityVideoPlayerBinding8 = this.binding;
                if (activityVideoPlayerBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoPlayerBinding8 = null;
                }
                activityVideoPlayerBinding8.videoDetailLandscapePrimaryButton.setVisibility(0);
                ActivityVideoPlayerBinding activityVideoPlayerBinding9 = this.binding;
                if (activityVideoPlayerBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoPlayerBinding9 = null;
                }
                activityVideoPlayerBinding9.videoDetailPrimaryButton.setVisibility(8);
            } else if (this.isSecondaryLandscapeCTAShowing) {
                ActivityVideoPlayerBinding activityVideoPlayerBinding10 = this.binding;
                if (activityVideoPlayerBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoPlayerBinding10 = null;
                }
                activityVideoPlayerBinding10.videoDetailLandscapeSecondaryButton.setVisibility(0);
                ActivityVideoPlayerBinding activityVideoPlayerBinding11 = this.binding;
                if (activityVideoPlayerBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoPlayerBinding11 = null;
                }
                activityVideoPlayerBinding11.videoDetailSecondaryButton.setVisibility(8);
            }
            ActivityVideoPlayerBinding activityVideoPlayerBinding12 = this.binding;
            if (activityVideoPlayerBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityVideoPlayerBinding = activityVideoPlayerBinding12;
            }
            activityVideoPlayerBinding.videoCtasWrapper.setPadding((int) ViewUtil.dpToPixels(40, this), (int) ViewUtil.dpToPixels(0, this), (int) ViewUtil.dpToPixels(40, this), (int) ViewUtil.dpToPixels(10, this));
            showOrHideClosedCaptionButton();
            return;
        }
        this.analyticsScreenVariant = "Portrait";
        mapBuildAnalyticsMap.put("screen.variant", "Portrait");
        ActivityVideoPlayerBinding activityVideoPlayerBinding13 = this.binding;
        if (activityVideoPlayerBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding13 = null;
        }
        activityVideoPlayerBinding13.videoPopUpMessage.setText(getVideoCueTextByOrientation());
        ActivityVideoPlayerBinding activityVideoPlayerBinding14 = this.binding;
        if (activityVideoPlayerBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding14 = null;
        }
        activityVideoPlayerBinding14.videoVolumeLandscape.setVisibility(8);
        ActivityVideoPlayerBinding activityVideoPlayerBinding15 = this.binding;
        if (activityVideoPlayerBinding15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding15 = null;
        }
        activityVideoPlayerBinding15.videoVolume.setVisibility(0);
        ActivityVideoPlayerBinding activityVideoPlayerBinding16 = this.binding;
        if (activityVideoPlayerBinding16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding16 = null;
        }
        activityVideoPlayerBinding16.closedCaptionLandscapeButton.setVisibility(8);
        ActivityVideoPlayerBinding activityVideoPlayerBinding17 = this.binding;
        if (activityVideoPlayerBinding17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding17 = null;
        }
        activityVideoPlayerBinding17.closedCaptionButton.setVisibility(0);
        String str5 = this.ctaVideoDeepLinkUrl;
        if (str5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctaVideoDeepLinkUrl");
            str5 = null;
        }
        String str6 = this.ctaVideoText;
        if (str6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctaVideoText");
            str6 = null;
        }
        setPrimaryCta(str5, str6);
        String str7 = this.additionalVideoCtaText;
        if (str7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("additionalVideoCtaText");
            str7 = null;
        }
        String str8 = this.additionalVideoCtaDeepLinkUrl;
        if (str8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("additionalVideoCtaDeepLinkUrl");
            str8 = null;
        }
        setSecondaryCta(str7, str8);
        if (this.isPrimaryCTAShowing) {
            ActivityVideoPlayerBinding activityVideoPlayerBinding18 = this.binding;
            if (activityVideoPlayerBinding18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding18 = null;
            }
            activityVideoPlayerBinding18.videoDetailLandscapePrimaryButton.setVisibility(8);
            ActivityVideoPlayerBinding activityVideoPlayerBinding19 = this.binding;
            if (activityVideoPlayerBinding19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding19 = null;
            }
            activityVideoPlayerBinding19.videoDetailPrimaryButton.setVisibility(0);
        } else if (this.isSecondaryCTAShowing) {
            ActivityVideoPlayerBinding activityVideoPlayerBinding20 = this.binding;
            if (activityVideoPlayerBinding20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding20 = null;
            }
            activityVideoPlayerBinding20.videoDetailLandscapeSecondaryButton.setVisibility(8);
            ActivityVideoPlayerBinding activityVideoPlayerBinding21 = this.binding;
            if (activityVideoPlayerBinding21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding21 = null;
            }
            activityVideoPlayerBinding21.videoDetailSecondaryButton.setVisibility(0);
        }
        ActivityVideoPlayerBinding activityVideoPlayerBinding22 = this.binding;
        if (activityVideoPlayerBinding22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityVideoPlayerBinding = activityVideoPlayerBinding22;
        }
        activityVideoPlayerBinding.videoCtasWrapper.setPadding((int) ViewUtil.dpToPixels(10, this), (int) ViewUtil.dpToPixels(0, this), (int) ViewUtil.dpToPixels(10, this), (int) ViewUtil.dpToPixels(10, this));
        showOrHideClosedCaptionButton();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat onConfigurationChanged$lambda$14(VideoPlayerActivity videoPlayerActivity, Integer num, View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(videoPlayerActivity, "this$0");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "insets");
        Insets insets = defaultInsets;
        if (insets == null) {
            return windowInsetsCompat;
        }
        boolean zIsOrientationLandscape = videoPlayerActivity.isOrientationLandscape();
        view.setPadding(zIsOrientationLandscape ? insets.top : 0, (num != null && num.intValue() == 0) ? insets.top : 0, zIsOrientationLandscape ? insets.top : 0, (num != null && num.intValue() == 2) ? insets.top : 0);
        return WindowInsetsCompat.CONSUMED;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String getVideoCueTextByOrientation() {
        String string;
        if (isOrientationLandscape()) {
            string = getString(R$string.cb_videoPlayer_rotation_cue_in_landscape);
        } else {
            string = getString(R$string.cb_videoPlayer_rotation_cue_in_portrait);
        }
        return GlueTextUtilKt.asGlueText(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v2, types: [android.content.Context, com.disney.wdpro.support.video.VideoPlayerActivity, com.disney.wdpro.support.widget.video.SwipeCallback] */
    public final void initUIInteraction() {
        final VideoPlayerActivity videoPlayerActivity;
        ?? r9;
        PlayerTouchDelegate playerTouchDelegate;
        AccessibilityUtil accessibilityUtil = this.accessibilityUtil;
        ActivityVideoPlayerBinding activityVideoPlayerBinding = null;
        if (accessibilityUtil == null) {
            Intrinsics.throwUninitializedPropertyAccessException("accessibilityUtil");
            accessibilityUtil = null;
        }
        if (accessibilityUtil.isVoiceOverEnabled()) {
            videoPlayerActivity = this;
        } else {
            ActivityVideoPlayerBinding activityVideoPlayerBinding2 = this.binding;
            if (activityVideoPlayerBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding2 = null;
            }
            ConstraintLayout constraintLayout = activityVideoPlayerBinding2.mediaPlayerWrapper;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "binding.mediaPlayerWrapper");
            ActivityVideoPlayerBinding activityVideoPlayerBinding3 = this.binding;
            if (activityVideoPlayerBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding3 = null;
            }
            ConstraintLayout constraintLayout2 = activityVideoPlayerBinding3.uiContainer;
            Intrinsics.checkNotNullExpressionValue(constraintLayout2, "binding.uiContainer");
            ActivityVideoPlayerBinding activityVideoPlayerBinding4 = this.binding;
            if (activityVideoPlayerBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding4 = null;
            }
            ConstraintLayout constraintLayout3 = activityVideoPlayerBinding4.buttonsWrapper;
            Intrinsics.checkNotNullExpressionValue(constraintLayout3, "binding.buttonsWrapper");
            ActivityVideoPlayerBinding activityVideoPlayerBinding5 = this.binding;
            if (activityVideoPlayerBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding5 = null;
            }
            ConstraintLayout constraintLayout4 = activityVideoPlayerBinding5.ctasWrapper;
            Intrinsics.checkNotNullExpressionValue(constraintLayout4, "binding.ctasWrapper");
            ActivityVideoPlayerBinding activityVideoPlayerBinding6 = this.binding;
            if (activityVideoPlayerBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding6 = null;
            }
            View view = activityVideoPlayerBinding6.gradientVw;
            Intrinsics.checkNotNullExpressionValue(view, "binding.gradientVw");
            r9 = this;
            SwipeToCloseHelper swipeToCloseHelper = new SwipeToCloseHelper(constraintLayout, constraintLayout2, constraintLayout3, constraintLayout4, view, r9, isOrientationLandscape());
            r9.swipeToCloseHelper = swipeToCloseHelper;
            PlayerTouchDelegate playerTouchDelegate2 = r9.leftAreaTouchDelegate;
            if (playerTouchDelegate2 != null) {
                ActivityVideoPlayerBinding activityVideoPlayerBinding7 = r9.binding;
                if (activityVideoPlayerBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoPlayerBinding7 = null;
                }
                activityVideoPlayerBinding7.leftTap.setOnTouchListener(new PlayerTouchListener(r9, playerTouchDelegate2, swipeToCloseHelper));
            }
            SwipeToCloseHelper swipeToCloseHelper2 = r9.swipeToCloseHelper;
            videoPlayerActivity = r9;
            if (swipeToCloseHelper2 != null && (playerTouchDelegate = r9.rightAreaTouchDelegate) != null) {
                ActivityVideoPlayerBinding activityVideoPlayerBinding8 = r9.binding;
                if (activityVideoPlayerBinding8 == null) {
                    videoPlayerActivity = r9;
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoPlayerBinding8 = null;
                }
                videoPlayerActivity = r9;
                activityVideoPlayerBinding8.rightTap.setOnTouchListener(new PlayerTouchListener(r9, playerTouchDelegate, swipeToCloseHelper2));
                videoPlayerActivity = r9;
            }
        }
        videoPlayerActivity = r9;
        ActivityVideoPlayerBinding activityVideoPlayerBinding9 = videoPlayerActivity.binding;
        if (activityVideoPlayerBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityVideoPlayerBinding = activityVideoPlayerBinding9;
        }
        activityVideoPlayerBinding.videoPlayerView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$$ExternalSyntheticLambda19
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VideoPlayerActivity.initUIInteraction$lambda$19(this.f$0, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initUIInteraction$lambda$19(VideoPlayerActivity videoPlayerActivity, View view) {
        Intrinsics.checkNotNullParameter(videoPlayerActivity, "this$0");
        videoPlayerActivity.accessibilityFirstPlay = false;
        if (!videoPlayerActivity.getHasVideoFinished()) {
            videoPlayerActivity.updateContentDescription(videoPlayerActivity.isVideoPlaying());
        } else {
            videoPlayerActivity.updateContentDescription(true);
        }
        videoPlayerActivity.showVideoCtas();
        Intrinsics.checkNotNullExpressionValue(view, "videoView");
        videoPlayerActivity.hideVideoCtasWithDelay(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideVideoCtasWithDelay(View view) {
        if (isAccessibilityEnabled()) {
            return;
        }
        view.removeCallbacks(this.hideAction);
        view.postDelayed(this.hideAction, 3500L);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void setPrimaryCta(String ctaDeepLinkUrl, String ctaText) {
        VideoPlayer videoSection;
        ExperienceInfo.Config configuration = getExperienceRepository().getConfiguration();
        if (configuration != null && (videoSection = configuration.getVideoSection()) != null) {
            videoSection.getPrimaryCTA();
        }
        int i = 0;
        ActivityVideoPlayerBinding activityVideoPlayerBinding = null;
        if (ctaDeepLinkUrl != null && ctaDeepLinkUrl.length() != 0 && ctaText != null && ctaText.length() != 0) {
            if (isOrientationLandscape()) {
                ActivityVideoPlayerBinding activityVideoPlayerBinding2 = this.binding;
                if (activityVideoPlayerBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoPlayerBinding2 = null;
                }
                AppCompatButton appCompatButton = activityVideoPlayerBinding2.videoDetailLandscapePrimaryButton;
                ActivityVideoPlayerBinding activityVideoPlayerBinding3 = this.binding;
                if (activityVideoPlayerBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoPlayerBinding3 = null;
                }
                if (activityVideoPlayerBinding3.videoDetailLandscapePrimaryButton != null) {
                    this.isPrimaryLandscapeCTAShowing = true;
                } else {
                    i = 8;
                }
                appCompatButton.setVisibility(i);
            } else {
                ActivityVideoPlayerBinding activityVideoPlayerBinding4 = this.binding;
                if (activityVideoPlayerBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoPlayerBinding4 = null;
                }
                activityVideoPlayerBinding4.videoDetailLandscapePrimaryButton.setVisibility(8);
                ActivityVideoPlayerBinding activityVideoPlayerBinding5 = this.binding;
                if (activityVideoPlayerBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoPlayerBinding5 = null;
                }
                AppCompatButton appCompatButton2 = activityVideoPlayerBinding5.videoDetailPrimaryButton;
                ActivityVideoPlayerBinding activityVideoPlayerBinding6 = this.binding;
                if (activityVideoPlayerBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoPlayerBinding6 = null;
                }
                if (activityVideoPlayerBinding6.videoDetailPrimaryButton != null) {
                    this.isPrimaryCTAShowing = true;
                } else {
                    i = 8;
                }
                appCompatButton2.setVisibility(i);
            }
            ActivityVideoPlayerBinding activityVideoPlayerBinding7 = this.binding;
            if (activityVideoPlayerBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding7 = null;
            }
            activityVideoPlayerBinding7.videoDetailPrimaryButton.setText(ctaText);
            ActivityVideoPlayerBinding activityVideoPlayerBinding8 = this.binding;
            if (activityVideoPlayerBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding8 = null;
            }
            activityVideoPlayerBinding8.videoDetailLandscapePrimaryButton.setText(ctaText);
            ActivityVideoPlayerBinding activityVideoPlayerBinding9 = this.binding;
            if (activityVideoPlayerBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding9 = null;
            }
            AppCompatButton appCompatButton3 = activityVideoPlayerBinding9.videoDetailPrimaryButton;
            Intrinsics.checkNotNullExpressionValue(appCompatButton3, "binding.videoDetailPrimaryButton");
            trackActionAccessibilityButton(appCompatButton3, "VideoContentButton1", ctaText, ctaDeepLinkUrl);
            ActivityVideoPlayerBinding activityVideoPlayerBinding10 = this.binding;
            if (activityVideoPlayerBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityVideoPlayerBinding = activityVideoPlayerBinding10;
            }
            AppCompatButton appCompatButton4 = activityVideoPlayerBinding.videoDetailLandscapePrimaryButton;
            Intrinsics.checkNotNullExpressionValue(appCompatButton4, "binding.videoDetailLandscapePrimaryButton");
            trackActionAccessibilityButton(appCompatButton4, "VideoContentButton1", ctaText, ctaDeepLinkUrl);
            return;
        }
        if (isOrientationLandscape()) {
            ActivityVideoPlayerBinding activityVideoPlayerBinding11 = this.binding;
            if (activityVideoPlayerBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityVideoPlayerBinding = activityVideoPlayerBinding11;
            }
            activityVideoPlayerBinding.videoDetailLandscapePrimaryButton.setVisibility(4);
        } else {
            ActivityVideoPlayerBinding activityVideoPlayerBinding12 = this.binding;
            if (activityVideoPlayerBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding12 = null;
            }
            activityVideoPlayerBinding12.videoDetailPrimaryButton.setVisibility(4);
            ActivityVideoPlayerBinding activityVideoPlayerBinding13 = this.binding;
            if (activityVideoPlayerBinding13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityVideoPlayerBinding = activityVideoPlayerBinding13;
            }
            activityVideoPlayerBinding.videoDetailLandscapePrimaryButton.setVisibility(4);
        }
        this.isPrimaryCTAShowing = false;
        this.isPrimaryLandscapeCTAShowing = false;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void setSecondaryCta(String additionalCtaText, String additionalCtaDeepLinkUrl) {
        VideoPlayer videoSection;
        ExperienceInfo.Config configuration = getExperienceRepository().getConfiguration();
        if (configuration != null && (videoSection = configuration.getVideoSection()) != null) {
            videoSection.getSecondaryCTA();
        }
        int i = 0;
        ActivityVideoPlayerBinding activityVideoPlayerBinding = null;
        if (additionalCtaText != null && additionalCtaText.length() != 0 && additionalCtaDeepLinkUrl != null && additionalCtaDeepLinkUrl.length() != 0) {
            if (isOrientationLandscape()) {
                ActivityVideoPlayerBinding activityVideoPlayerBinding2 = this.binding;
                if (activityVideoPlayerBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoPlayerBinding2 = null;
                }
                activityVideoPlayerBinding2.videoDetailSecondaryButton.setVisibility(8);
                ActivityVideoPlayerBinding activityVideoPlayerBinding3 = this.binding;
                if (activityVideoPlayerBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoPlayerBinding3 = null;
                }
                AppCompatButton appCompatButton = activityVideoPlayerBinding3.videoDetailLandscapeSecondaryButton;
                ActivityVideoPlayerBinding activityVideoPlayerBinding4 = this.binding;
                if (activityVideoPlayerBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoPlayerBinding4 = null;
                }
                if (activityVideoPlayerBinding4.videoDetailLandscapeSecondaryButton != null) {
                    this.isSecondaryLandscapeCTAShowing = true;
                } else {
                    i = 8;
                }
                appCompatButton.setVisibility(i);
            } else {
                ActivityVideoPlayerBinding activityVideoPlayerBinding5 = this.binding;
                if (activityVideoPlayerBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoPlayerBinding5 = null;
                }
                activityVideoPlayerBinding5.videoDetailLandscapeSecondaryButton.setVisibility(8);
                ActivityVideoPlayerBinding activityVideoPlayerBinding6 = this.binding;
                if (activityVideoPlayerBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoPlayerBinding6 = null;
                }
                AppCompatButton appCompatButton2 = activityVideoPlayerBinding6.videoDetailSecondaryButton;
                ActivityVideoPlayerBinding activityVideoPlayerBinding7 = this.binding;
                if (activityVideoPlayerBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoPlayerBinding7 = null;
                }
                if (activityVideoPlayerBinding7.videoDetailSecondaryButton != null) {
                    this.isSecondaryCTAShowing = true;
                } else {
                    i = 8;
                }
                appCompatButton2.setVisibility(i);
            }
            ActivityVideoPlayerBinding activityVideoPlayerBinding8 = this.binding;
            if (activityVideoPlayerBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding8 = null;
            }
            activityVideoPlayerBinding8.videoDetailSecondaryButton.setText(additionalCtaText);
            ActivityVideoPlayerBinding activityVideoPlayerBinding9 = this.binding;
            if (activityVideoPlayerBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding9 = null;
            }
            activityVideoPlayerBinding9.videoDetailLandscapeSecondaryButton.setText(additionalCtaText);
            ActivityVideoPlayerBinding activityVideoPlayerBinding10 = this.binding;
            if (activityVideoPlayerBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding10 = null;
            }
            AppCompatButton appCompatButton3 = activityVideoPlayerBinding10.videoDetailSecondaryButton;
            Intrinsics.checkNotNullExpressionValue(appCompatButton3, "binding.videoDetailSecondaryButton");
            trackActionAccessibilityButton(appCompatButton3, "VideoContentButton2", additionalCtaText, additionalCtaDeepLinkUrl);
            ActivityVideoPlayerBinding activityVideoPlayerBinding11 = this.binding;
            if (activityVideoPlayerBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityVideoPlayerBinding = activityVideoPlayerBinding11;
            }
            AppCompatButton appCompatButton4 = activityVideoPlayerBinding.videoDetailLandscapeSecondaryButton;
            Intrinsics.checkNotNullExpressionValue(appCompatButton4, "binding.videoDetailLandscapeSecondaryButton");
            trackActionAccessibilityButton(appCompatButton4, "VideoContentButton2", additionalCtaText, additionalCtaDeepLinkUrl);
            return;
        }
        if (isOrientationLandscape()) {
            ActivityVideoPlayerBinding activityVideoPlayerBinding12 = this.binding;
            if (activityVideoPlayerBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityVideoPlayerBinding = activityVideoPlayerBinding12;
            }
            activityVideoPlayerBinding.videoDetailLandscapeSecondaryButton.setVisibility(8);
        } else {
            ActivityVideoPlayerBinding activityVideoPlayerBinding13 = this.binding;
            if (activityVideoPlayerBinding13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding13 = null;
            }
            activityVideoPlayerBinding13.videoDetailSecondaryButton.setVisibility(8);
            ActivityVideoPlayerBinding activityVideoPlayerBinding14 = this.binding;
            if (activityVideoPlayerBinding14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityVideoPlayerBinding = activityVideoPlayerBinding14;
            }
            activityVideoPlayerBinding.videoDetailLandscapeSecondaryButton.setVisibility(8);
        }
        this.isSecondaryCTAShowing = false;
        this.isSecondaryLandscapeCTAShowing = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setDetailInfo(VideoContentData pushContent) {
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        String stringExtra4;
        String title;
        String ref;
        DisplayConfig displayConfig;
        ActivityVideoPlayerBinding activityVideoPlayerBinding = null;
        if (pushContent != null) {
            this.videoUrl = pushContent.getVideoURL();
            this.imageUrl = pushContent.getImageURL();
            this.gifLoopCount = pushContent.getGifLoopCount();
            Boolean fill = pushContent.getFill();
            this.fill = fill != null ? fill.booleanValue() : false;
            Boolean volumeUnmuted = pushContent.getVolumeUnmuted();
            if (volumeUnmuted != null) {
                boolean zBooleanValue = volumeUnmuted.booleanValue();
                if (!isUnmutedByDefault) {
                    isUnmutedByDefault = zBooleanValue;
                }
            }
            pushContent.getCampaignCode();
            title = pushContent.getTitle();
            pushContent.getSubtitle();
            stringExtra = pushContent.getCtaText();
            stringExtra2 = pushContent.getCtaDeeplink();
            List<Cta> additionalCtas = pushContent.getAdditionalCtas();
            Cta cta = additionalCtas != null ? (Cta) CollectionsKt.firstOrNull(additionalCtas) : null;
            stringExtra3 = cta != null ? cta.getCtaText() : null;
            stringExtra4 = cta != null ? cta.getCtaDeeplink() : null;
            ref = pushContent.getRef();
            this.enableCapture = pushContent.getEnableCapture();
        } else {
            this.videoUrl = getIntent().getStringExtra("videoUrlKey");
            this.imageUrl = getIntent().getStringExtra("imageUrlKey");
            this.gifLoopCount = Integer.valueOf(getIntent().getIntExtra("gifLoopCountKey", -1));
            this.fill = getIntent().getBooleanExtra("fillKey", false);
            if (!isUnmutedByDefault) {
                isUnmutedByDefault = getIntent().getBooleanExtra("volumeUnmutedByDefaultKey", isUnmutedByDefault);
            }
            getIntent().getStringExtra("campaignCode");
            String stringExtra5 = getIntent().getStringExtra("titleKey");
            getIntent().getStringExtra("descriptionKey");
            stringExtra = getIntent().getStringExtra("primaryActionTextKey");
            stringExtra2 = getIntent().getStringExtra("primaryActionUrlKey");
            stringExtra3 = getIntent().getStringExtra("secondaryActionTextKey");
            stringExtra4 = getIntent().getStringExtra("secondaryActionUrlKey");
            this.enableCapture = getIntent().getBooleanExtra("enableCaptureKey", false);
            title = stringExtra5;
            ref = null;
        }
        String str = this.videoUrl;
        if (str == null || str.length() == 0) {
            String str2 = this.imageUrl;
            if (str2 == null || str2.length() == 0) {
                displayConfig = DisplayConfig.UNKNOWN;
            } else {
                displayConfig = DisplayConfig.IMAGE;
            }
            this.displayConfig = displayConfig;
        }
        if (title == null) {
            title = "";
        }
        this.mediaTitle = title;
        this.refTitle = String.valueOf(ref);
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.ctaVideoText = stringExtra;
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.ctaVideoDeepLinkUrl = stringExtra2;
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.additionalVideoCtaText = stringExtra3;
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        this.additionalVideoCtaDeepLinkUrl = stringExtra4;
        String str3 = this.ctaVideoText;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctaVideoText");
            str3 = null;
        }
        setPrimaryCta(stringExtra2, str3);
        String str4 = this.additionalVideoCtaText;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("additionalVideoCtaText");
            str4 = null;
        }
        String str5 = this.additionalVideoCtaDeepLinkUrl;
        if (str5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("additionalVideoCtaDeepLinkUrl");
            str5 = null;
        }
        setSecondaryCta(str4, str5);
        VideoPlayerDelegate videoPlayerDelegate = getVideoPlayerDelegate();
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "javaClass.simpleName");
        String str6 = this.mediaTitle;
        if (str6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaTitle");
            str6 = null;
        }
        Pair pair = TuplesKt.to("page.detailname", str6);
        String str7 = this.refTitle;
        if (str7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refTitle");
            str7 = null;
        }
        videoPlayerDelegate.trackStateWithSTEM("content/InAppVideo", simpleName, MapsKt.mapOf(new Pair[]{pair, TuplesKt.to("view.type", str7), TuplesKt.to("assetid", getAssetId(this.videoUrl)), TuplesKt.to("imageorder", numberOfCTAsOnScreen()), TuplesKt.to("discovery.source", this.analyticsDiscoverySource), TuplesKt.to("screen.variant", this.analyticsScreenVariant)}));
        ActivityVideoPlayerBinding activityVideoPlayerBinding2 = this.binding;
        if (activityVideoPlayerBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityVideoPlayerBinding = activityVideoPlayerBinding2;
        }
        ViewCompat.setAccessibilityDelegate(activityVideoPlayerBinding.videoPlayerView, new AccessibilityDelegateCompat() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity.setDetailInfo.2
            public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                ActivityVideoPlayerBinding activityVideoPlayerBinding3 = VideoPlayerActivity.this.binding;
                if (activityVideoPlayerBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoPlayerBinding3 = null;
                }
                info.setTraversalAfter(activityVideoPlayerBinding3.closeVideoButton);
                super.onInitializeAccessibilityNodeInfo(host, info);
            }
        });
        if (this.enableCapture) {
            getWindow().clearFlags(8192);
        } else {
            getWindow().setFlags(8192, 8192);
        }
    }

    private final void trackActionAccessibilityButton(View view, final String action, final String ctaText, final String ctaDeepLinkUrl) {
        AccessibilityUtil.setCompositeViewContentDescription(view, ctaText);
        view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$$ExternalSyntheticLambda13
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VideoPlayerActivity.trackActionAccessibilityButton$lambda$29(this.f$0, ctaText, action, ctaDeepLinkUrl, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void trackActionAccessibilityButton$lambda$29(VideoPlayerActivity videoPlayerActivity, String str, String str2, String str3, View view) {
        Intrinsics.checkNotNullParameter(videoPlayerActivity, "this$0");
        Intrinsics.checkNotNullParameter(str, "$ctaText");
        Intrinsics.checkNotNullParameter(str2, "$action");
        Intrinsics.checkNotNullParameter(str3, "$ctaDeepLinkUrl");
        Map<String, String> mapBuildAnalyticsMap = videoPlayerActivity.buildAnalyticsMap();
        mapBuildAnalyticsMap.put("screen.variant", str);
        String str4 = videoPlayerActivity.mediaTitle;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaTitle");
            str4 = null;
        }
        mapBuildAnalyticsMap.put("page.detailname", str4);
        mapBuildAnalyticsMap.put("imageorder", videoPlayerActivity.numberOfCTAsOnScreen());
        if (Intrinsics.areEqual(str2, "VideoContentButton1")) {
            mapBuildAnalyticsMap.put("link.type", "Button1:" + str);
        } else if (Intrinsics.areEqual(str2, "VideoContentButton2")) {
            mapBuildAnalyticsMap.put("link.type", "Button2:" + str);
        }
        if (videoPlayerActivity.hasVideoMaxProgress) {
            mapBuildAnalyticsMap.put("&&events", "event183");
        }
        videoPlayerActivity.getVideoPlayerDelegate().trackAction(str2, mapBuildAnalyticsMap);
        Navigator navigator = videoPlayerActivity.navigator;
        Context applicationContext = videoPlayerActivity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        navigator.to(DeepLinkUtils.addDeepLinkSchema(applicationContext, str3)).navigate();
        if (videoPlayerActivity.navigator.getPendingNavigation(String.valueOf(BaseActivity.REQUEST_SIGNIN)) == null) {
            videoPlayerActivity.finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void updateContentDescription(boolean isPlaying) {
        String string;
        if (isPlaying) {
            string = getString(R$string.video_full_screen_view_pause_status);
        } else {
            string = getString(R$string.video_full_screen_view_play_status);
        }
        Intrinsics.checkNotNullExpressionValue(string, "if (isPlaying) {\n       …ew_play_status)\n        }");
        ActivityVideoPlayerBinding activityVideoPlayerBinding = this.binding;
        String str = null;
        if (activityVideoPlayerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding = null;
        }
        LottieAnimationView lottieAnimationView = activityVideoPlayerBinding.videoPlayerView;
        Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "binding.videoPlayerView");
        String string2 = getString(R$string.video_full_screen_view_media_video);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.video…_screen_view_media_video)");
        String string3 = getString(R$string.video_full_screen_view_action, string);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(R.string.video…iew_action, playerStatus)");
        if (this.displayConfig == DisplayConfig.IMAGE) {
            string2 = getString(R$string.video_full_screen_view_media_image);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.video…_screen_view_media_image)");
            ActivityVideoPlayerBinding activityVideoPlayerBinding2 = this.binding;
            if (activityVideoPlayerBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding2 = null;
            }
            lottieAnimationView = activityVideoPlayerBinding2.imageView;
            Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "binding.imageView");
            string3 = "";
        }
        int i = R$string.video_full_screen_view;
        String str2 = this.mediaTitle;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaTitle");
        } else {
            str = str2;
        }
        AccessibilityUtil.setCompositeViewContentDescription(lottieAnimationView, getString(i, string2, str, string3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void updateViewPlayPauseContentDescription(View view, boolean isPlaying) {
        String string;
        if (isPlaying) {
            string = getString(R$string.video_full_screen_view_pause_status);
        } else {
            string = getString(R$string.video_full_screen_view_play_status);
        }
        Intrinsics.checkNotNullExpressionValue(string, "if (isPlaying) {\n       …ew_play_status)\n        }");
        AccessibilityUtil.setCompositeViewContentDescription(view, string);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void updateViewMuteContentDescription(View muteView, boolean isMuted) {
        String string;
        if (isMuted) {
            string = getString(R$string.video_full_screen_volume_on_status);
        } else {
            string = getString(R$string.video_full_screen_volume_off_status);
        }
        Intrinsics.checkNotNullExpressionValue(string, "if (isMuted) {\n         …ume_off_status)\n        }");
        AccessibilityUtil.setCompositeViewContentDescription(muteView, string);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void checkOrientationFromStart() {
        ActivityVideoPlayerBinding activityVideoPlayerBinding = null;
        if (isOrientationLandscape()) {
            ActivityVideoPlayerBinding activityVideoPlayerBinding2 = this.binding;
            if (activityVideoPlayerBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding2 = null;
            }
            activityVideoPlayerBinding2.videoVolumeLandscape.setVisibility(0);
            ActivityVideoPlayerBinding activityVideoPlayerBinding3 = this.binding;
            if (activityVideoPlayerBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding3 = null;
            }
            activityVideoPlayerBinding3.closedCaptionLandscapeButton.setVisibility(shouldDisplayCCButton() ? 0 : 8);
            ActivityVideoPlayerBinding activityVideoPlayerBinding4 = this.binding;
            if (activityVideoPlayerBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding4 = null;
            }
            activityVideoPlayerBinding4.videoVolume.setVisibility(8);
            ActivityVideoPlayerBinding activityVideoPlayerBinding5 = this.binding;
            if (activityVideoPlayerBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding5 = null;
            }
            activityVideoPlayerBinding5.closedCaptionButton.setVisibility(8);
            ActivityVideoPlayerBinding activityVideoPlayerBinding6 = this.binding;
            if (activityVideoPlayerBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding6 = null;
            }
            activityVideoPlayerBinding6.videoCtasWrapper.setPadding((int) ViewUtil.dpToPixels(40, this), (int) ViewUtil.dpToPixels(0, this), (int) ViewUtil.dpToPixels(40, this), (int) ViewUtil.dpToPixels(10, this));
            String str = this.ctaVideoDeepLinkUrl;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ctaVideoDeepLinkUrl");
                str = null;
            }
            String str2 = this.ctaVideoText;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ctaVideoText");
                str2 = null;
            }
            setPrimaryCta(str, str2);
            String str3 = this.additionalVideoCtaText;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("additionalVideoCtaText");
                str3 = null;
            }
            String str4 = this.additionalVideoCtaDeepLinkUrl;
            if (str4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("additionalVideoCtaDeepLinkUrl");
                str4 = null;
            }
            setSecondaryCta(str3, str4);
            if (this.isPrimaryLandscapeCTAShowing) {
                ActivityVideoPlayerBinding activityVideoPlayerBinding7 = this.binding;
                if (activityVideoPlayerBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoPlayerBinding7 = null;
                }
                activityVideoPlayerBinding7.videoDetailLandscapePrimaryButton.setVisibility(0);
                ActivityVideoPlayerBinding activityVideoPlayerBinding8 = this.binding;
                if (activityVideoPlayerBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityVideoPlayerBinding = activityVideoPlayerBinding8;
                }
                activityVideoPlayerBinding.videoDetailPrimaryButton.setVisibility(8);
                return;
            }
            if (this.isSecondaryLandscapeCTAShowing) {
                ActivityVideoPlayerBinding activityVideoPlayerBinding9 = this.binding;
                if (activityVideoPlayerBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoPlayerBinding9 = null;
                }
                activityVideoPlayerBinding9.videoDetailLandscapeSecondaryButton.setVisibility(0);
                ActivityVideoPlayerBinding activityVideoPlayerBinding10 = this.binding;
                if (activityVideoPlayerBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityVideoPlayerBinding = activityVideoPlayerBinding10;
                }
                activityVideoPlayerBinding.videoDetailSecondaryButton.setVisibility(8);
                return;
            }
            return;
        }
        ActivityVideoPlayerBinding activityVideoPlayerBinding11 = this.binding;
        if (activityVideoPlayerBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding11 = null;
        }
        activityVideoPlayerBinding11.videoVolumeLandscape.setVisibility(8);
        ActivityVideoPlayerBinding activityVideoPlayerBinding12 = this.binding;
        if (activityVideoPlayerBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding12 = null;
        }
        activityVideoPlayerBinding12.closedCaptionLandscapeButton.setVisibility(8);
        ActivityVideoPlayerBinding activityVideoPlayerBinding13 = this.binding;
        if (activityVideoPlayerBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding13 = null;
        }
        activityVideoPlayerBinding13.videoDetailLandscapePrimaryButton.setVisibility(8);
        ActivityVideoPlayerBinding activityVideoPlayerBinding14 = this.binding;
        if (activityVideoPlayerBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding14 = null;
        }
        activityVideoPlayerBinding14.videoDetailLandscapeSecondaryButton.setVisibility(8);
        ActivityVideoPlayerBinding activityVideoPlayerBinding15 = this.binding;
        if (activityVideoPlayerBinding15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding15 = null;
        }
        activityVideoPlayerBinding15.videoCtasWrapper.setPadding((int) ViewUtil.dpToPixels(10, this), (int) ViewUtil.dpToPixels(0, this), (int) ViewUtil.dpToPixels(10, this), (int) ViewUtil.dpToPixels(10, this));
        String str5 = this.ctaVideoDeepLinkUrl;
        if (str5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctaVideoDeepLinkUrl");
            str5 = null;
        }
        String str6 = this.ctaVideoText;
        if (str6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctaVideoText");
            str6 = null;
        }
        setPrimaryCta(str5, str6);
        String str7 = this.additionalVideoCtaText;
        if (str7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("additionalVideoCtaText");
            str7 = null;
        }
        String str8 = this.additionalVideoCtaDeepLinkUrl;
        if (str8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("additionalVideoCtaDeepLinkUrl");
            str8 = null;
        }
        setSecondaryCta(str7, str8);
        if (this.isPrimaryCTAShowing) {
            ActivityVideoPlayerBinding activityVideoPlayerBinding16 = this.binding;
            if (activityVideoPlayerBinding16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding16 = null;
            }
            activityVideoPlayerBinding16.videoDetailLandscapePrimaryButton.setVisibility(8);
            ActivityVideoPlayerBinding activityVideoPlayerBinding17 = this.binding;
            if (activityVideoPlayerBinding17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityVideoPlayerBinding = activityVideoPlayerBinding17;
            }
            activityVideoPlayerBinding.videoDetailPrimaryButton.setVisibility(0);
            return;
        }
        if (this.isSecondaryCTAShowing) {
            ActivityVideoPlayerBinding activityVideoPlayerBinding18 = this.binding;
            if (activityVideoPlayerBinding18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding18 = null;
            }
            activityVideoPlayerBinding18.videoDetailLandscapeSecondaryButton.setVisibility(8);
            ActivityVideoPlayerBinding activityVideoPlayerBinding19 = this.binding;
            if (activityVideoPlayerBinding19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityVideoPlayerBinding = activityVideoPlayerBinding19;
            }
            activityVideoPlayerBinding.videoDetailSecondaryButton.setVisibility(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity
    protected void onStart() {
        super.onStart();
        if (Util.SDK_INT > 23) {
            initPlayer();
        }
        checkOrientationFromStart();
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        Intrinsics.checkNotNullExpressionValue(insetsController, "getInsetsController(window, window.decorView)");
        insetsController.hide(WindowInsetsCompat.Type.systemBars());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity
    protected void onResume() {
        super.onResume();
        setVolumeControlStream(3);
        if (Util.SDK_INT <= 23) {
            initPlayer();
        }
        ActivityVideoPlayerBinding activityVideoPlayerBinding = null;
        if (this.isVideoOnBackground) {
            pause();
            ActivityVideoPlayerBinding activityVideoPlayerBinding2 = this.binding;
            if (activityVideoPlayerBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding2 = null;
            }
            activityVideoPlayerBinding2.videoPlayPause.setText(getString(R$string.icon_video_media_player_play_button));
            ActivityVideoPlayerBinding activityVideoPlayerBinding3 = this.binding;
            if (activityVideoPlayerBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityVideoPlayerBinding = activityVideoPlayerBinding3;
            }
            TextView textView = activityVideoPlayerBinding.videoPlayPause;
            Intrinsics.checkNotNullExpressionValue(textView, "binding.videoPlayPause");
            updateViewPlayPauseContentDescription(textView, false);
        } else {
            VideoMediaStreamPlayable videoMediaStreamPlayable = this.videoMediaStreamPlayable;
            if (videoMediaStreamPlayable == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                videoMediaStreamPlayable = null;
            }
            videoMediaStreamPlayable.play();
            ActivityVideoPlayerBinding activityVideoPlayerBinding4 = this.binding;
            if (activityVideoPlayerBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding4 = null;
            }
            activityVideoPlayerBinding4.videoPlayPause.setText(getString(R$string.icon_video_media_player_pause_button));
            ActivityVideoPlayerBinding activityVideoPlayerBinding5 = this.binding;
            if (activityVideoPlayerBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityVideoPlayerBinding = activityVideoPlayerBinding5;
            }
            TextView textView2 = activityVideoPlayerBinding.videoPlayPause;
            Intrinsics.checkNotNullExpressionValue(textView2, "binding.videoPlayPause");
            updateViewPlayPauseContentDescription(textView2, true);
        }
        showVideoControlsIfAccessibilityIsEnabled();
    }

    @Override // com.disney.wdpro.commons.BaseActivity
    protected void onPause() {
        super.onPause();
        if (Util.SDK_INT <= 23) {
            releasePlayer();
        }
        this.isVideoOnBackground = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity
    protected void onStop() {
        super.onStop();
        if (Util.SDK_INT > 23) {
            releasePlayer();
        }
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        Intrinsics.checkNotNullExpressionValue(insetsController, "getInsetsController(window, window.decorView)");
        insetsController.show(WindowInsetsCompat.Type.systemBars());
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDestroy() {
        super.onDestroy();
        ContentObserver contentObserver = this.volumeContentObserver;
        if (contentObserver != null) {
            getApplicationContext().getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initPlayer() {
        hideErrorAndLoadingState();
        ActivityVideoPlayerBinding activityVideoPlayerBinding = this.binding;
        ActivityVideoPlayerBinding activityVideoPlayerBinding2 = null;
        if (activityVideoPlayerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding = null;
        }
        activityVideoPlayerBinding.videoPlayerView.setVisibility(8);
        ActivityVideoPlayerBinding activityVideoPlayerBinding3 = this.binding;
        if (activityVideoPlayerBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityVideoPlayerBinding2 = activityVideoPlayerBinding3;
        }
        activityVideoPlayerBinding2.imageView.setVisibility(8);
        int i = WhenMappings.$EnumSwitchMapping$0[this.displayConfig.ordinal()];
        if (i == 1) {
            setupVideo();
        } else if (i == 2) {
            setupImage();
        } else {
            displayErrorMessage(GlueTextUtilKt.asGlueText(getString(R$string.video_full_screen_error_unavailable, "Media")), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final Map<String, String> buildAnalyticsMap() {
        String str;
        if (SharedPreferenceUtility.getBoolean(this, "hubvideosource", false)) {
            str = "Content Hub";
        } else {
            str = "Homescreen";
        }
        this.analyticsDiscoverySource = str;
        this.analyticsScreenVariant = isOrientationLandscape() ? "Landscape" : "Portrait";
        Pair pair = TuplesKt.to("link.category", "InAppVideo");
        String str2 = this.mediaTitle;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaTitle");
            str2 = null;
        }
        return MapsKt.mutableMapOf(new Pair[]{pair, TuplesKt.to("page.detailname", str2), TuplesKt.to("discovery.source", this.analyticsDiscoverySource), TuplesKt.to("screen.variant", this.analyticsScreenVariant), TuplesKt.to("assetid", getAssetId(this.videoUrl))});
    }

    private final void releasePlayer() {
        VideoMediaStreamPlayable videoMediaStreamPlayable = this.videoMediaStreamPlayable;
        if (videoMediaStreamPlayable != null) {
            if (videoMediaStreamPlayable == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                videoMediaStreamPlayable = null;
            }
            videoMediaStreamPlayable.release();
        }
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamListener
    public void onVideoStateBuffering() {
        displayLoadingState$default(this, false, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamListener
    public void onVideoStateEnded() {
        updateContentDescription(false);
        Map<String, String> mapBuildAnalyticsMap = buildAnalyticsMap();
        String str = this.mediaTitle;
        ActivityVideoPlayerBinding activityVideoPlayerBinding = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaTitle");
            str = null;
        }
        mapBuildAnalyticsMap.put("page.detailname", str);
        if (!this.videoHasEnded) {
            getVideoPlayerDelegate().trackAction("VideoEnd", mapBuildAnalyticsMap);
            this.videoHasEnded = true;
        }
        ActivityVideoPlayerBinding activityVideoPlayerBinding2 = this.binding;
        if (activityVideoPlayerBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding2 = null;
        }
        activityVideoPlayerBinding2.videoPlayPause.setText(getString(R$string.icon_video_media_player_play_button));
        pause();
        ActivityVideoPlayerBinding activityVideoPlayerBinding3 = this.binding;
        if (activityVideoPlayerBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityVideoPlayerBinding = activityVideoPlayerBinding3;
        }
        TextView textView = activityVideoPlayerBinding.videoPlayPause;
        Intrinsics.checkNotNullExpressionValue(textView, "binding.videoPlayPause");
        updateViewPlayPauseContentDescription(textView, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamListener
    public void onPlaybackError() {
        Map<String, String> mapBuildAnalyticsMap = buildAnalyticsMap();
        mapBuildAnalyticsMap.put("discovery.source", this.analyticsDiscoverySource);
        mapBuildAnalyticsMap.put("screen.variant", this.analyticsScreenVariant);
        ReachabilityMonitor.NetworkReachabilityEvent previousEvent = getReachabilityMonitor().getPreviousEvent();
        if (previousEvent != null && previousEvent.isReachable()) {
            getVideoPlayerDelegate().trackAction("ErrorVideo", mapBuildAnalyticsMap);
            displayErrorMessage(GlueTextUtilKt.asGlueText(getString(R$string.video_full_screen_error_unavailable, "Video")), false);
        } else {
            getVideoPlayerDelegate().trackAction("ErrorNetwork", mapBuildAnalyticsMap);
            displayErrorMessage(GlueTextUtilKt.asGlueText(getString(R$string.video_full_screen_error_weak_or_no_internet_connection_message)), true);
        }
    }

    private final void displayErrorMessage(String text, boolean displayRetryButton) {
        ActivityVideoPlayerBinding activityVideoPlayerBinding = this.binding;
        ActivityVideoPlayerBinding activityVideoPlayerBinding2 = null;
        if (activityVideoPlayerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding = null;
        }
        activityVideoPlayerBinding.errorAndLoadingBackground.setVisibility(0);
        ActivityVideoPlayerBinding activityVideoPlayerBinding3 = this.binding;
        if (activityVideoPlayerBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding3 = null;
        }
        activityVideoPlayerBinding3.videoErrorMessage.setText(text);
        ActivityVideoPlayerBinding activityVideoPlayerBinding4 = this.binding;
        if (activityVideoPlayerBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding4 = null;
        }
        activityVideoPlayerBinding4.videoErrorMessage.setVisibility(0);
        if (displayRetryButton) {
            ActivityVideoPlayerBinding activityVideoPlayerBinding5 = this.binding;
            if (activityVideoPlayerBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding5 = null;
            }
            activityVideoPlayerBinding5.videoRetry.setVisibility(0);
        } else {
            ActivityVideoPlayerBinding activityVideoPlayerBinding6 = this.binding;
            if (activityVideoPlayerBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding6 = null;
            }
            activityVideoPlayerBinding6.videoRetry.setVisibility(8);
        }
        ActivityVideoPlayerBinding activityVideoPlayerBinding7 = this.binding;
        if (activityVideoPlayerBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding7 = null;
        }
        activityVideoPlayerBinding7.loadingProgress.clearAnimation();
        ActivityVideoPlayerBinding activityVideoPlayerBinding8 = this.binding;
        if (activityVideoPlayerBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding8 = null;
        }
        activityVideoPlayerBinding8.loadingProgress.setVisibility(4);
        disableTapControls();
        ActivityVideoPlayerBinding activityVideoPlayerBinding9 = this.binding;
        if (activityVideoPlayerBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityVideoPlayerBinding2 = activityVideoPlayerBinding9;
        }
        AccessibilityUtil.setCompositeViewContentDescription(activityVideoPlayerBinding2.errorAndLoadingBackground, text);
    }

    private final void hideErrorAndLoadingState() {
        ActivityVideoPlayerBinding activityVideoPlayerBinding = this.binding;
        ActivityVideoPlayerBinding activityVideoPlayerBinding2 = null;
        if (activityVideoPlayerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding = null;
        }
        activityVideoPlayerBinding.errorAndLoadingBackground.setVisibility(4);
        ActivityVideoPlayerBinding activityVideoPlayerBinding3 = this.binding;
        if (activityVideoPlayerBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding3 = null;
        }
        activityVideoPlayerBinding3.videoErrorMessage.setVisibility(4);
        ActivityVideoPlayerBinding activityVideoPlayerBinding4 = this.binding;
        if (activityVideoPlayerBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding4 = null;
        }
        activityVideoPlayerBinding4.videoRetry.setVisibility(4);
        ActivityVideoPlayerBinding activityVideoPlayerBinding5 = this.binding;
        if (activityVideoPlayerBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding5 = null;
        }
        activityVideoPlayerBinding5.loadingProgress.clearAnimation();
        ActivityVideoPlayerBinding activityVideoPlayerBinding6 = this.binding;
        if (activityVideoPlayerBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityVideoPlayerBinding2 = activityVideoPlayerBinding6;
        }
        activityVideoPlayerBinding2.loadingProgress.setVisibility(4);
        enableTapControls();
    }

    static /* synthetic */ void displayLoadingState$default(VideoPlayerActivity videoPlayerActivity, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: displayLoadingState");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        videoPlayerActivity.displayLoadingState(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void displayLoadingState(boolean isDisableTapControls) {
        if (isDisableTapControls) {
            disableTapControls();
        }
        ActivityVideoPlayerBinding activityVideoPlayerBinding = this.binding;
        ActivityVideoPlayerBinding activityVideoPlayerBinding2 = null;
        if (activityVideoPlayerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding = null;
        }
        activityVideoPlayerBinding.videoErrorMessage.setVisibility(4);
        ActivityVideoPlayerBinding activityVideoPlayerBinding3 = this.binding;
        if (activityVideoPlayerBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding3 = null;
        }
        activityVideoPlayerBinding3.videoRetry.setVisibility(4);
        ActivityVideoPlayerBinding activityVideoPlayerBinding4 = this.binding;
        if (activityVideoPlayerBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding4 = null;
        }
        activityVideoPlayerBinding4.errorAndLoadingBackground.setVisibility(0);
        ActivityVideoPlayerBinding activityVideoPlayerBinding5 = this.binding;
        if (activityVideoPlayerBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding5 = null;
        }
        activityVideoPlayerBinding5.loadingProgress.setVisibility(0);
        ActivityVideoPlayerBinding activityVideoPlayerBinding6 = this.binding;
        if (activityVideoPlayerBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityVideoPlayerBinding2 = activityVideoPlayerBinding6;
        }
        AccessibilityUtil.setCompositeViewContentDescription(activityVideoPlayerBinding2.errorAndLoadingBackground, getString(R$string.video_loading_state));
    }

    private final void enableTapControls() {
        ActivityVideoPlayerBinding activityVideoPlayerBinding = this.binding;
        if (activityVideoPlayerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding = null;
        }
        activityVideoPlayerBinding.tapWrapper.setVisibility(0);
    }

    private final void disableTapControls() {
        ActivityVideoPlayerBinding activityVideoPlayerBinding = this.binding;
        if (activityVideoPlayerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding = null;
        }
        activityVideoPlayerBinding.tapWrapper.setVisibility(8);
    }

    private final boolean isValidUrl(String url) {
        return Patterns.WEB_URL.matcher(url).matches() || StringsKt.startsWith$default(url, "asset:///", false, 2, (Object) null);
    }

    private final void populateVideoContent(Intent sourceIntent) {
        setDetailInfo(getVideoPlayerDelegate().extractVideoContent(sourceIntent));
    }

    @Override // com.disney.wdpro.commons.BaseActivity
    protected void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        releasePlayer();
        populateVideoContent(intent);
        this.videoLastKnownPosition = -9223372036854775807L;
        VideoMediaStreamPlayable videoMediaStreamPlayable = this.videoMediaStreamPlayable;
        if (videoMediaStreamPlayable != null) {
            AccessibilityUtil accessibilityUtil = null;
            if (videoMediaStreamPlayable == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                videoMediaStreamPlayable = null;
            }
            AccessibilityUtil accessibilityUtil2 = this.accessibilityUtil;
            if (accessibilityUtil2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("accessibilityUtil");
            } else {
                accessibilityUtil = accessibilityUtil2;
            }
            videoMediaStreamPlayable.toggleSound(!accessibilityUtil.isVoiceOverEnabled());
        }
        initPlayer();
        this.analyticsDiscoverySource = "Push";
        Map<String, String> mapBuildAnalyticsMap = buildAnalyticsMap();
        mapBuildAnalyticsMap.put("discovery.source", this.analyticsDiscoverySource);
        VideoPlayerDelegate videoPlayerDelegate = getVideoPlayerDelegate();
        String name = getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "javaClass.name");
        videoPlayerDelegate.trackStateWithSTEM("content/InAppVideo", name, mapBuildAnalyticsMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamListener
    public void onVideoStateStarted() {
        this.videoHasEnded = false;
        VideoMediaStreamPlayable videoMediaStreamPlayable = this.videoMediaStreamPlayable;
        ActivityVideoPlayerBinding activityVideoPlayerBinding = null;
        if (videoMediaStreamPlayable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            videoMediaStreamPlayable = null;
        }
        this.videoDurationInSecs = videoMediaStreamPlayable.getVideoDuration() / 1000;
        ActivityVideoPlayerBinding activityVideoPlayerBinding2 = this.binding;
        if (activityVideoPlayerBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding2 = null;
        }
        AppCompatSeekBar appCompatSeekBar = activityVideoPlayerBinding2.videoSeekbar;
        VideoMediaStreamPlayable videoMediaStreamPlayable2 = this.videoMediaStreamPlayable;
        if (videoMediaStreamPlayable2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            videoMediaStreamPlayable2 = null;
        }
        appCompatSeekBar.setMax((int) videoMediaStreamPlayable2.getVideoDuration());
        updateContentDescription(true);
        ActivityVideoPlayerBinding activityVideoPlayerBinding3 = this.binding;
        if (activityVideoPlayerBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding3 = null;
        }
        activityVideoPlayerBinding3.videoPlayPause.setText(getString(R$string.icon_video_media_player_pause_button));
        if (shouldDisplayCCButton()) {
            toggleSubtitleDisplay(shouldDisplayCC());
            trackClosedCaptionAnalytics();
            if (!isOrientationLandscape()) {
                ActivityVideoPlayerBinding activityVideoPlayerBinding4 = this.binding;
                if (activityVideoPlayerBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoPlayerBinding4 = null;
                }
                activityVideoPlayerBinding4.closedCaptionButton.setVisibility(0);
                ActivityVideoPlayerBinding activityVideoPlayerBinding5 = this.binding;
                if (activityVideoPlayerBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoPlayerBinding5 = null;
                }
                activityVideoPlayerBinding5.closedCaptionLandscapeButton.setVisibility(8);
            } else {
                ActivityVideoPlayerBinding activityVideoPlayerBinding6 = this.binding;
                if (activityVideoPlayerBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoPlayerBinding6 = null;
                }
                activityVideoPlayerBinding6.closedCaptionLandscapeButton.setVisibility(0);
                ActivityVideoPlayerBinding activityVideoPlayerBinding7 = this.binding;
                if (activityVideoPlayerBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoPlayerBinding7 = null;
                }
                activityVideoPlayerBinding7.closedCaptionButton.setVisibility(8);
            }
        } else {
            ActivityVideoPlayerBinding activityVideoPlayerBinding8 = this.binding;
            if (activityVideoPlayerBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding8 = null;
            }
            activityVideoPlayerBinding8.closedCaptionButton.setAlpha(0.0f);
            ActivityVideoPlayerBinding activityVideoPlayerBinding9 = this.binding;
            if (activityVideoPlayerBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding9 = null;
            }
            activityVideoPlayerBinding9.closedCaptionLandscapeButton.setAlpha(0.0f);
            ActivityVideoPlayerBinding activityVideoPlayerBinding10 = this.binding;
            if (activityVideoPlayerBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding10 = null;
            }
            activityVideoPlayerBinding10.closedCaptionButton.setVisibility(8);
            ActivityVideoPlayerBinding activityVideoPlayerBinding11 = this.binding;
            if (activityVideoPlayerBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding11 = null;
            }
            activityVideoPlayerBinding11.closedCaptionLandscapeButton.setVisibility(8);
        }
        ActivityVideoPlayerBinding activityVideoPlayerBinding12 = this.binding;
        if (activityVideoPlayerBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding12 = null;
        }
        ConstraintLayout constraintLayout = activityVideoPlayerBinding12.videoCtasWrapper;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "binding.videoCtasWrapper");
        ActivityVideoPlayerBinding activityVideoPlayerBinding13 = this.binding;
        if (activityVideoPlayerBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding13 = null;
        }
        ConstraintLayout constraintLayout2 = activityVideoPlayerBinding13.ctasWrapper;
        Intrinsics.checkNotNullExpressionValue(constraintLayout2, "binding.ctasWrapper");
        ActivityVideoPlayerBinding activityVideoPlayerBinding14 = this.binding;
        if (activityVideoPlayerBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding14 = null;
        }
        TextView textView = activityVideoPlayerBinding14.closeVideoButton;
        Intrinsics.checkNotNullExpressionValue(textView, "binding.closeVideoButton");
        ActivityVideoPlayerBinding activityVideoPlayerBinding15 = this.binding;
        if (activityVideoPlayerBinding15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding15 = null;
        }
        ConstraintLayout constraintLayout3 = activityVideoPlayerBinding15.ctasLandscapeWrapper;
        Intrinsics.checkNotNullExpressionValue(constraintLayout3, "binding.ctasLandscapeWrapper");
        hideVideoCtas(constraintLayout, constraintLayout2, textView, constraintLayout3);
        ActivityVideoPlayerBinding activityVideoPlayerBinding16 = this.binding;
        if (activityVideoPlayerBinding16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityVideoPlayerBinding = activityVideoPlayerBinding16;
        }
        TextView textView2 = activityVideoPlayerBinding.videoPlayPause;
        Intrinsics.checkNotNullExpressionValue(textView2, "binding.videoPlayPause");
        updateViewPlayPauseContentDescription(textView2, true);
        showVideoControlsIfAccessibilityIsEnabled();
    }

    private final void showVideoControlsIfAccessibilityIsEnabled() {
        ActivityVideoPlayerBinding activityVideoPlayerBinding = null;
        if (isAccessibilityEnabled()) {
            ActivityVideoPlayerBinding activityVideoPlayerBinding2 = this.binding;
            if (activityVideoPlayerBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding2 = null;
            }
            activityVideoPlayerBinding2.leftBackwardBackground.setVisibility(0);
            ActivityVideoPlayerBinding activityVideoPlayerBinding3 = this.binding;
            if (activityVideoPlayerBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding3 = null;
            }
            activityVideoPlayerBinding3.rightForwardBackground.setVisibility(0);
            ActivityVideoPlayerBinding activityVideoPlayerBinding4 = this.binding;
            if (activityVideoPlayerBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding4 = null;
            }
            activityVideoPlayerBinding4.iconLeftBackward.setVisibility(0);
            ActivityVideoPlayerBinding activityVideoPlayerBinding5 = this.binding;
            if (activityVideoPlayerBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding5 = null;
            }
            activityVideoPlayerBinding5.iconRightForward.setVisibility(0);
            showVideoCtas();
            ActivityVideoPlayerBinding activityVideoPlayerBinding6 = this.binding;
            if (activityVideoPlayerBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding6 = null;
            }
            activityVideoPlayerBinding6.iconLeftBackward.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$$ExternalSyntheticLambda14
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoPlayerActivity.showVideoControlsIfAccessibilityIsEnabled$lambda$31(this.f$0, view);
                }
            });
            ActivityVideoPlayerBinding activityVideoPlayerBinding7 = this.binding;
            if (activityVideoPlayerBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityVideoPlayerBinding = activityVideoPlayerBinding7;
            }
            activityVideoPlayerBinding.iconRightForward.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$$ExternalSyntheticLambda15
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoPlayerActivity.showVideoControlsIfAccessibilityIsEnabled$lambda$32(this.f$0, view);
                }
            });
            return;
        }
        ActivityVideoPlayerBinding activityVideoPlayerBinding8 = this.binding;
        if (activityVideoPlayerBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding8 = null;
        }
        activityVideoPlayerBinding8.leftBackwardBackground.setVisibility(4);
        ActivityVideoPlayerBinding activityVideoPlayerBinding9 = this.binding;
        if (activityVideoPlayerBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding9 = null;
        }
        activityVideoPlayerBinding9.rightForwardBackground.setVisibility(4);
        ActivityVideoPlayerBinding activityVideoPlayerBinding10 = this.binding;
        if (activityVideoPlayerBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding10 = null;
        }
        activityVideoPlayerBinding10.iconLeftBackward.setVisibility(4);
        ActivityVideoPlayerBinding activityVideoPlayerBinding11 = this.binding;
        if (activityVideoPlayerBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding11 = null;
        }
        activityVideoPlayerBinding11.iconRightForward.setVisibility(4);
        ActivityVideoPlayerBinding activityVideoPlayerBinding12 = this.binding;
        if (activityVideoPlayerBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityVideoPlayerBinding = activityVideoPlayerBinding12;
        }
        VideoDisneyView videoDisneyView = activityVideoPlayerBinding.videoPlayerView;
        Intrinsics.checkNotNullExpressionValue(videoDisneyView, "binding.videoPlayerView");
        hideVideoCtasWithDelay(videoDisneyView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showVideoControlsIfAccessibilityIsEnabled$lambda$31(VideoPlayerActivity videoPlayerActivity, View view) {
        Intrinsics.checkNotNullParameter(videoPlayerActivity, "this$0");
        view.setContentDescription(videoPlayerActivity.getString(R$string.video_full_screen_go_backward));
        videoPlayerActivity.skipToPrevious();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showVideoControlsIfAccessibilityIsEnabled$lambda$32(VideoPlayerActivity videoPlayerActivity, View view) {
        Intrinsics.checkNotNullParameter(videoPlayerActivity, "this$0");
        view.setContentDescription(videoPlayerActivity.getString(R$string.video_full_screen_go_forward));
        videoPlayerActivity.skipToNext();
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamListener
    public void onVideoStateReady() {
        hideErrorAndLoadingState();
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamListener
    public void onTimelineChanged(long durationInMs) {
        VideoMediaStreamPlayable videoMediaStreamPlayable;
        if (this.videoLastKnownPosition != -9223372036854775807L && (videoMediaStreamPlayable = this.videoMediaStreamPlayable) != null) {
            if (videoMediaStreamPlayable == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                videoMediaStreamPlayable = null;
            }
            videoMediaStreamPlayable.seek(this.videoLastKnownPosition);
        }
        updateProgress();
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamListener
    public void onSeekProcessed() {
        ActivityVideoPlayerBinding activityVideoPlayerBinding = this.binding;
        if (activityVideoPlayerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding = null;
        }
        activityVideoPlayerBinding.videoPlayerView.postDelayed(this.seekProcessedAction, 500L);
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamListener
    public void onLoadingChanged(boolean isLoading) {
        if (isLoading && !this.isVideoOnBackground) {
            getVideoPlayerDelegate().startDownloadingVideo();
        } else {
            getVideoPlayerDelegate().stopDownloadingVideo();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onWindowFocusChanged(boolean hasFocus) {
        super/*android.app.Activity*/.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            if (hasFlexSpace()) {
                showFullScreenUIWithFlexSpace();
            } else {
                showFullScreenUIWithoutFlexSpace();
            }
        }
    }

    public void onBackPressed() {
        sendDismissActionAnalytics(false);
        super/*androidx.activity.ComponentActivity*/.onBackPressed();
    }

    public boolean onKeyDown(int keyCode, KeyEvent event) {
        AudioManager audioManager = this.audioManager;
        if (audioManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioManager");
            audioManager = null;
        }
        int streamVolume = audioManager.getStreamVolume(3);
        if (keyCode == 24) {
            changeVolumeTo(streamVolume + 1);
            return true;
        }
        if (keyCode == 25) {
            changeVolumeTo(streamVolume - 1);
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }

    @Override // com.disney.wdpro.support.util.ImageCallback
    public void onSuccess() {
        hideErrorAndLoadingState();
        updateContentDescription(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.support.util.ImageCallback
    public void onError(Exception e) {
        ActivityVideoPlayerBinding activityVideoPlayerBinding = this.binding;
        if (activityVideoPlayerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding = null;
        }
        activityVideoPlayerBinding.imageView.setBackgroundColor(getResources().getColor(R$color.video_view_loader_background));
        if (getReachabilityMonitor().getPreviousEvent().isReachable()) {
            displayErrorMessage(GlueTextUtilKt.asGlueText(getString(R$string.video_full_screen_error_unavailable, "Image")), false);
        } else {
            displayErrorMessage(GlueTextUtilKt.asGlueText(getString(R$string.video_full_screen_error_weak_or_no_internet_connection_message)), true);
        }
    }

    @Override // com.disney.wdpro.support.widget.video.SwipeCallback
    public void onSwipeStarted() {
        if (this.displayConfig != DisplayConfig.VIDEO || isOrientationLandscape()) {
            return;
        }
        VideoMediaStreamPlayable videoMediaStreamPlayable = this.videoMediaStreamPlayable;
        if (videoMediaStreamPlayable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            videoMediaStreamPlayable = null;
        }
        videoMediaStreamPlayable.pause();
    }

    @Override // com.disney.wdpro.support.widget.video.SwipeCallback
    public void onSwipeCancelled() {
        if (this.displayConfig == DisplayConfig.VIDEO) {
            VideoMediaStreamPlayable videoMediaStreamPlayable = this.videoMediaStreamPlayable;
            if (videoMediaStreamPlayable == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                videoMediaStreamPlayable = null;
            }
            videoMediaStreamPlayable.play();
        }
    }

    @Override // com.disney.wdpro.support.widget.video.SwipeCallback
    public void onSwipeCompleted() {
        if (isOrientationLandscape()) {
            return;
        }
        finishVideo(true);
    }

    static /* synthetic */ void finishVideo$default(VideoPlayerActivity videoPlayerActivity, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: finishVideo");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        videoPlayerActivity.finishVideo(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void finishVideo(boolean withSwipe) {
        trackVideoProgressAnalytics();
        sendDismissActionAnalytics(withSwipe);
        finish();
        if (withSwipe) {
            overridePendingTransition(0, 0);
        }
    }

    private final void sendDismissActionAnalytics(boolean withSwipe) {
        String str;
        Map<String, String> mapBuildAnalyticsMap = buildAnalyticsMap();
        String str2 = this.mediaTitle;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaTitle");
            str2 = null;
        }
        mapBuildAnalyticsMap.put("page.detailname", str2);
        if (this.hasVideoMaxProgress) {
            mapBuildAnalyticsMap.put("&&events", "event183");
        }
        if (withSwipe) {
            str = "VideoExit_Swipe";
        } else {
            str = "VideoExit";
        }
        getVideoPlayerDelegate().trackAction(str, mapBuildAnalyticsMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void changeVolumeTo(int newVolume) {
        AudioManager audioManager = this.audioManager;
        VideoMediaStreamPlayable videoMediaStreamPlayable = null;
        if (audioManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioManager");
            audioManager = null;
        }
        int streamVolume = audioManager.getStreamVolume(3);
        AudioManager audioManager2 = this.audioManager;
        if (audioManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioManager");
            audioManager2 = null;
        }
        int streamMaxVolume = audioManager2.getStreamMaxVolume(3);
        AudioManager audioManager3 = this.audioManager;
        if (audioManager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioManager");
            audioManager3 = null;
        }
        int streamMinVolume = audioManager3.getStreamMinVolume(3);
        Map<String, String> mapBuildAnalyticsMap = buildAnalyticsMap();
        mapBuildAnalyticsMap.put("discovery.source", this.analyticsDiscoverySource);
        mapBuildAnalyticsMap.put("screen.variant", this.analyticsScreenVariant);
        AudioManager audioManager4 = this.audioManager;
        if (audioManager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioManager");
            audioManager4 = null;
        }
        audioManager4.setStreamVolume(3, newVolume, 1);
        ActivityVideoPlayerBinding activityVideoPlayerBinding = this.binding;
        if (activityVideoPlayerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding = null;
        }
        activityVideoPlayerBinding.volumeProgressBar.setProgress(newVolume);
        if (streamVolume <= streamMinVolume && newVolume > streamMinVolume) {
            VideoMediaStreamPlayable videoMediaStreamPlayable2 = this.videoMediaStreamPlayable;
            if (videoMediaStreamPlayable2 != null) {
                if (videoMediaStreamPlayable2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                    videoMediaStreamPlayable2 = null;
                }
                if (videoMediaStreamPlayable2.isVideoMuted()) {
                    VideoMediaStreamPlayable videoMediaStreamPlayable3 = this.videoMediaStreamPlayable;
                    if (videoMediaStreamPlayable3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                    } else {
                        videoMediaStreamPlayable = videoMediaStreamPlayable3;
                    }
                    videoMediaStreamPlayable.toggleSound(false);
                }
            }
            getVideoPlayerDelegate().trackAction("Volume_On", mapBuildAnalyticsMap);
            return;
        }
        if (newVolume > streamMinVolume && newVolume <= streamMaxVolume) {
            VideoMediaStreamPlayable videoMediaStreamPlayable4 = this.videoMediaStreamPlayable;
            if (videoMediaStreamPlayable4 != null) {
                if (videoMediaStreamPlayable4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                    videoMediaStreamPlayable4 = null;
                }
                if (videoMediaStreamPlayable4.isVideoMuted()) {
                    VideoMediaStreamPlayable videoMediaStreamPlayable5 = this.videoMediaStreamPlayable;
                    if (videoMediaStreamPlayable5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                    } else {
                        videoMediaStreamPlayable = videoMediaStreamPlayable5;
                    }
                    videoMediaStreamPlayable.toggleSound(false);
                }
            }
            getVideoPlayerDelegate().trackAction("Volume_Change", mapBuildAnalyticsMap);
            return;
        }
        if (newVolume != streamMinVolume || streamVolume <= streamMinVolume) {
            return;
        }
        VideoMediaStreamPlayable videoMediaStreamPlayable6 = this.videoMediaStreamPlayable;
        if (videoMediaStreamPlayable6 != null) {
            if (videoMediaStreamPlayable6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                videoMediaStreamPlayable6 = null;
            }
            if (!videoMediaStreamPlayable6.isVideoMuted()) {
                VideoMediaStreamPlayable videoMediaStreamPlayable7 = this.videoMediaStreamPlayable;
                if (videoMediaStreamPlayable7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                } else {
                    videoMediaStreamPlayable = videoMediaStreamPlayable7;
                }
                videoMediaStreamPlayable.toggleSound(true);
            }
        }
        getVideoPlayerDelegate().trackAction("Volume_Off", mapBuildAnalyticsMap);
    }

    private final void setTrackProgressBarPositionAccessibility(View view, long currentTime) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        int minutes = (int) (timeUnit.toMinutes(currentTime) - TimeUnit.HOURS.toMinutes(timeUnit.toHours(currentTime)));
        int seconds = (int) (timeUnit.toSeconds(currentTime) - TimeUnit.MINUTES.toSeconds(timeUnit.toMinutes(currentTime)));
        String quantityString = getResources().getQuantityString(R$plurals.minutes_number, minutes, Integer.valueOf(minutes));
        Intrinsics.checkNotNullExpressionValue(quantityString, "resources.getQuantityStr…entMinute, currentMinute)");
        String quantityString2 = getResources().getQuantityString(R$plurals.seconds_number, seconds, Integer.valueOf(seconds));
        Intrinsics.checkNotNullExpressionValue(quantityString2, "resources.getQuantityStr…entSecond, currentSecond)");
        String string = getResources().getString(R$string.video_full_screen_track_progress_bar_current_time, quantityString, quantityString2);
        Intrinsics.checkNotNullExpressionValue(string, "resources.getString(\n   …condDescription\n        )");
        AccessibilityUtil.setCompositeViewContentDescription(view, string);
    }

    private final void setTrackCurrentAndRemainingTimeAccessibility(View videoViewTime, long currentTime, long remainingTime) {
        String string;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long minutes = timeUnit.toMinutes(currentTime);
        TimeUnit timeUnit2 = TimeUnit.HOURS;
        int minutes2 = (int) (minutes - timeUnit2.toMinutes(timeUnit.toHours(currentTime)));
        long seconds = timeUnit.toSeconds(currentTime);
        TimeUnit timeUnit3 = TimeUnit.MINUTES;
        int seconds2 = (int) (seconds - timeUnit3.toSeconds(timeUnit.toMinutes(currentTime)));
        int minutes3 = (int) (timeUnit.toMinutes(remainingTime) - timeUnit2.toMinutes(timeUnit.toHours(remainingTime)));
        int seconds3 = (int) (timeUnit.toSeconds(remainingTime) - timeUnit3.toSeconds(timeUnit.toMinutes(remainingTime)));
        String quantityString = getResources().getQuantityString(R$plurals.minutes_number, minutes2, Integer.valueOf(minutes2));
        Intrinsics.checkNotNullExpressionValue(quantityString, "resources.getQuantityStr…entMinute, currentMinute)");
        String quantityString2 = getResources().getQuantityString(R$plurals.seconds_number, seconds2, Integer.valueOf(seconds2));
        Intrinsics.checkNotNullExpressionValue(quantityString2, "resources.getQuantityStr…entSecond, currentSecond)");
        String quantityString3 = getResources().getQuantityString(R$plurals.minutes_number, minutes3, Integer.valueOf(minutes3));
        Intrinsics.checkNotNullExpressionValue(quantityString3, "resources.getQuantityStr…gMinute, remainingMinute)");
        String quantityString4 = getResources().getQuantityString(R$plurals.seconds_number, seconds3, Integer.valueOf(seconds3));
        Intrinsics.checkNotNullExpressionValue(quantityString4, "resources.getQuantityStr…gSecond, remainingSecond)");
        if (seconds3 < 0) {
            String quantityString5 = getResources().getQuantityString(R$plurals.seconds_number, seconds3, 0);
            Intrinsics.checkNotNullExpressionValue(quantityString5, "resources.getQuantityStr…mber, remainingSecond, 0)");
            string = getResources().getString(R$string.video_full_screen_accessibility_track_current_remaining_time, quantityString, quantityString2, quantityString3, quantityString5);
            Intrinsics.checkNotNullExpressionValue(string, "{\n            remainingS…ondDescription)\n        }");
        } else {
            string = getResources().getString(R$string.video_full_screen_accessibility_track_current_remaining_time, quantityString, quantityString2, quantityString3, quantityString4);
            Intrinsics.checkNotNullExpressionValue(string, "{\n            resources.…ondDescription)\n        }");
        }
        AccessibilityUtil.setCompositeViewContentDescription(videoViewTime, string);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean isCaptionManagerEnabled() {
        Object systemService = getSystemService("captioning");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.CaptioningManager");
        return ((CaptioningManager) systemService).isEnabled();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void toggleSubtitleDisplay(boolean show) {
        String string;
        VideoMediaStreamPlayable videoMediaStreamPlayable = this.videoMediaStreamPlayable;
        ActivityVideoPlayerBinding activityVideoPlayerBinding = null;
        if (videoMediaStreamPlayable != null) {
            if (videoMediaStreamPlayable == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                videoMediaStreamPlayable = null;
            }
            videoMediaStreamPlayable.toggleSubtitleDisplay(show);
        }
        if (show) {
            ActivityVideoPlayerBinding activityVideoPlayerBinding2 = this.binding;
            if (activityVideoPlayerBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding2 = null;
            }
            activityVideoPlayerBinding2.closedCaptionButton.setText(getString(R$string.icon_video_media_player_cc_on_button));
            ActivityVideoPlayerBinding activityVideoPlayerBinding3 = this.binding;
            if (activityVideoPlayerBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding3 = null;
            }
            activityVideoPlayerBinding3.closedCaptionLandscapeButton.setText(getString(R$string.icon_video_media_player_cc_on_button));
            string = getString(R$string.video_turn_close_caption_button_off);
        } else {
            ActivityVideoPlayerBinding activityVideoPlayerBinding4 = this.binding;
            if (activityVideoPlayerBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding4 = null;
            }
            activityVideoPlayerBinding4.closedCaptionButton.setText(getString(R$string.icon_video_media_player_cc_off_button));
            ActivityVideoPlayerBinding activityVideoPlayerBinding5 = this.binding;
            if (activityVideoPlayerBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding5 = null;
            }
            activityVideoPlayerBinding5.closedCaptionLandscapeButton.setText(getString(R$string.icon_video_media_player_cc_off_button));
            string = getString(R$string.video_turn_close_caption_button_on);
        }
        Intrinsics.checkNotNullExpressionValue(string, "if (show) {\n            …tion_button_on)\n        }");
        ActivityVideoPlayerBinding activityVideoPlayerBinding6 = this.binding;
        if (activityVideoPlayerBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding6 = null;
        }
        AccessibilityUtil.setCompositeViewContentDescription(activityVideoPlayerBinding6.closedCaptionButton, string);
        ActivityVideoPlayerBinding activityVideoPlayerBinding7 = this.binding;
        if (activityVideoPlayerBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityVideoPlayerBinding = activityVideoPlayerBinding7;
        }
        activityVideoPlayerBinding.closedCaptionButton.setTag(Boolean.valueOf(show));
    }

    private final boolean shouldDisplayCCButton() {
        VideoMediaStreamPlayable videoMediaStreamPlayable = this.videoMediaStreamPlayable;
        if (videoMediaStreamPlayable == null) {
            return false;
        }
        if (videoMediaStreamPlayable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            videoMediaStreamPlayable = null;
        }
        return videoMediaStreamPlayable.hasSubtitle();
    }

    private final boolean shouldDisplayCC() {
        VideoMediaStreamPlayable videoMediaStreamPlayable;
        if (!isCaptionManagerEnabled() || (videoMediaStreamPlayable = this.videoMediaStreamPlayable) == null) {
            return false;
        }
        if (videoMediaStreamPlayable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            videoMediaStreamPlayable = null;
        }
        return videoMediaStreamPlayable.hasSubtitle();
    }

    private final boolean isAccessibilityEnabled() {
        AccessibilityUtil accessibilityUtil = this.accessibilityUtil;
        if (accessibilityUtil == null) {
            Intrinsics.throwUninitializedPropertyAccessException("accessibilityUtil");
            accessibilityUtil = null;
        }
        return accessibilityUtil.isVoiceOverEnabled();
    }

    private final void updateProgress() {
        final VideoPlayerActivity videoPlayerActivity;
        VideoMediaStreamPlayable videoMediaStreamPlayable = this.videoMediaStreamPlayable;
        ActivityVideoPlayerBinding activityVideoPlayerBinding = null;
        if (videoMediaStreamPlayable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            videoMediaStreamPlayable = null;
        }
        this.videoLastKnownPosition = videoMediaStreamPlayable.getCurrentVideoPosition();
        videoMediaStreamPlayable.updateProgress(this.updateProgressAction, 13L);
        final long j = this.videoLastKnownPosition;
        ActivityVideoPlayerBinding activityVideoPlayerBinding2 = this.binding;
        if (activityVideoPlayerBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding2 = null;
        }
        activityVideoPlayerBinding2.videoTime.setText(convertMillisToHhMmSs(this.videoLastKnownPosition));
        ActivityVideoPlayerBinding activityVideoPlayerBinding3 = this.binding;
        if (activityVideoPlayerBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding3 = null;
        }
        activityVideoPlayerBinding3.videoTotalTime.setText(convertMillisToHhMmSs(videoMediaStreamPlayable.getVideoDuration()));
        ActivityVideoPlayerBinding activityVideoPlayerBinding4 = this.binding;
        if (activityVideoPlayerBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding4 = null;
        }
        activityVideoPlayerBinding4.videoSeekbar.setProgress((int) j);
        this.videoDurationInSecs = videoMediaStreamPlayable.getVideoDuration() / 1000;
        if (videoMediaStreamPlayable.getVideoDuration() > 0) {
            if ((((long) 100) * j) / this.videoDurationInSecs >= 75) {
                this.hasVideoMaxProgress = true;
            }
            AccessibilityUtil accessibilityUtil = this.accessibilityUtil;
            if (accessibilityUtil == null) {
                Intrinsics.throwUninitializedPropertyAccessException("accessibilityUtil");
                accessibilityUtil = null;
            }
            if (accessibilityUtil.isVoiceOverEnabled() && this.accessibilityFirstPlay) {
                updateContentDescription(isVideoPlaying());
            }
            final long videoDuration = videoMediaStreamPlayable.getVideoDuration() - this.videoLastKnownPosition;
            ActivityVideoPlayerBinding activityVideoPlayerBinding5 = this.binding;
            if (activityVideoPlayerBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding5 = null;
            }
            AppCompatSeekBar appCompatSeekBar = activityVideoPlayerBinding5.videoSeekbar;
            Intrinsics.checkNotNullExpressionValue(appCompatSeekBar, "binding.videoSeekbar");
            setTrackProgressBarPositionAccessibility(appCompatSeekBar, j);
            ActivityVideoPlayerBinding activityVideoPlayerBinding6 = this.binding;
            if (activityVideoPlayerBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding6 = null;
            }
            TextView textView = activityVideoPlayerBinding6.videoTime;
            Intrinsics.checkNotNullExpressionValue(textView, "binding.videoTime");
            videoPlayerActivity = this;
            videoPlayerActivity.setTrackCurrentAndRemainingTimeAccessibility(textView, j, videoDuration);
            ActivityVideoPlayerBinding activityVideoPlayerBinding7 = videoPlayerActivity.binding;
            if (activityVideoPlayerBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding7 = null;
            }
            TextView textView2 = activityVideoPlayerBinding7.videoTotalTime;
            Intrinsics.checkNotNullExpressionValue(textView2, "binding.videoTotalTime");
            videoPlayerActivity.setTrackCurrentAndRemainingTimeAccessibility(textView2, j, videoDuration);
            if (videoPlayerActivity.isAccessibilityEnabled()) {
                ActivityVideoPlayerBinding activityVideoPlayerBinding8 = videoPlayerActivity.binding;
                if (activityVideoPlayerBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoPlayerBinding8 = null;
                }
                activityVideoPlayerBinding8.videoSeekbar.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$$ExternalSyntheticLambda16
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        VideoPlayerActivity.updateProgress$lambda$36$lambda$33(this.f$0, j, view);
                    }
                });
                ActivityVideoPlayerBinding activityVideoPlayerBinding9 = videoPlayerActivity.binding;
                if (activityVideoPlayerBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoPlayerBinding9 = null;
                }
                activityVideoPlayerBinding9.videoTime.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$$ExternalSyntheticLambda17
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        VideoPlayerActivity.updateProgress$lambda$36$lambda$34(this.f$0, j, videoDuration, view);
                    }
                });
                ActivityVideoPlayerBinding activityVideoPlayerBinding10 = videoPlayerActivity.binding;
                if (activityVideoPlayerBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoPlayerBinding10 = null;
                }
                TextView textView3 = activityVideoPlayerBinding10.videoTotalTime;
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$$ExternalSyntheticLambda18
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        VideoPlayerActivity.updateProgress$lambda$36$lambda$35(this.f$0, j, videoDuration, view);
                    }
                };
                videoPlayerActivity = videoPlayerActivity;
                textView3.setOnClickListener(onClickListener);
            }
        } else {
            videoPlayerActivity = this;
        }
        ActivityVideoPlayerBinding activityVideoPlayerBinding11 = videoPlayerActivity.binding;
        if (activityVideoPlayerBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityVideoPlayerBinding = activityVideoPlayerBinding11;
        }
        activityVideoPlayerBinding.videoSeekbar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$updateProgress$1$4
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser) {
                    ActivityVideoPlayerBinding activityVideoPlayerBinding12 = this.this$0.binding;
                    if (activityVideoPlayerBinding12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityVideoPlayerBinding12 = null;
                    }
                    activityVideoPlayerBinding12.videoPlayerView.seek(progress);
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
                this.this$0.showVideoCtas();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateProgress$lambda$36$lambda$33(VideoPlayerActivity videoPlayerActivity, long j, View view) {
        Intrinsics.checkNotNullParameter(videoPlayerActivity, "this$0");
        ActivityVideoPlayerBinding activityVideoPlayerBinding = videoPlayerActivity.binding;
        if (activityVideoPlayerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding = null;
        }
        TextView textView = activityVideoPlayerBinding.videoTime;
        Intrinsics.checkNotNullExpressionValue(textView, "binding.videoTime");
        videoPlayerActivity.setTrackProgressBarPositionAccessibility(textView, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateProgress$lambda$36$lambda$34(VideoPlayerActivity videoPlayerActivity, long j, long j2, View view) {
        Intrinsics.checkNotNullParameter(videoPlayerActivity, "this$0");
        ActivityVideoPlayerBinding activityVideoPlayerBinding = videoPlayerActivity.binding;
        if (activityVideoPlayerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding = null;
        }
        TextView textView = activityVideoPlayerBinding.videoTime;
        Intrinsics.checkNotNullExpressionValue(textView, "binding.videoTime");
        videoPlayerActivity.setTrackCurrentAndRemainingTimeAccessibility(textView, j, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateProgress$lambda$36$lambda$35(VideoPlayerActivity videoPlayerActivity, long j, long j2, View view) {
        Intrinsics.checkNotNullParameter(videoPlayerActivity, "this$0");
        ActivityVideoPlayerBinding activityVideoPlayerBinding = videoPlayerActivity.binding;
        if (activityVideoPlayerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding = null;
        }
        TextView textView = activityVideoPlayerBinding.videoTotalTime;
        Intrinsics.checkNotNullExpressionValue(textView, "binding.videoTotalTime");
        videoPlayerActivity.setTrackCurrentAndRemainingTimeAccessibility(textView, j, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showVideoCtas() {
        ActivityVideoPlayerBinding activityVideoPlayerBinding = this.binding;
        ActivityVideoPlayerBinding activityVideoPlayerBinding2 = null;
        if (activityVideoPlayerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding = null;
        }
        activityVideoPlayerBinding.videoPlayPause.setAlpha(1.0f);
        ActivityVideoPlayerBinding activityVideoPlayerBinding3 = this.binding;
        if (activityVideoPlayerBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding3 = null;
        }
        activityVideoPlayerBinding3.videoTime.setAlpha(1.0f);
        ActivityVideoPlayerBinding activityVideoPlayerBinding4 = this.binding;
        if (activityVideoPlayerBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding4 = null;
        }
        activityVideoPlayerBinding4.videoTotalTime.setAlpha(1.0f);
        ActivityVideoPlayerBinding activityVideoPlayerBinding5 = this.binding;
        if (activityVideoPlayerBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding5 = null;
        }
        activityVideoPlayerBinding5.videoSeekbar.setAlpha(1.0f);
        ActivityVideoPlayerBinding activityVideoPlayerBinding6 = this.binding;
        if (activityVideoPlayerBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding6 = null;
        }
        activityVideoPlayerBinding6.videoCtasWrapper.setAlpha(1.0f);
        ActivityVideoPlayerBinding activityVideoPlayerBinding7 = this.binding;
        if (activityVideoPlayerBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding7 = null;
        }
        activityVideoPlayerBinding7.videoCtasWrapper.setVisibility(0);
        ActivityVideoPlayerBinding activityVideoPlayerBinding8 = this.binding;
        if (activityVideoPlayerBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding8 = null;
        }
        activityVideoPlayerBinding8.closeVideoButton.setAlpha(1.0f);
        ActivityVideoPlayerBinding activityVideoPlayerBinding9 = this.binding;
        if (activityVideoPlayerBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding9 = null;
        }
        activityVideoPlayerBinding9.closeVideoButton.setVisibility(0);
        if (isOrientationLandscape()) {
            ActivityVideoPlayerBinding activityVideoPlayerBinding10 = this.binding;
            if (activityVideoPlayerBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding10 = null;
            }
            activityVideoPlayerBinding10.ctasLandscapeWrapper.setAlpha(1.0f);
            ActivityVideoPlayerBinding activityVideoPlayerBinding11 = this.binding;
            if (activityVideoPlayerBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityVideoPlayerBinding2 = activityVideoPlayerBinding11;
            }
            activityVideoPlayerBinding2.ctasLandscapeWrapper.setVisibility(0);
        } else {
            ActivityVideoPlayerBinding activityVideoPlayerBinding12 = this.binding;
            if (activityVideoPlayerBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding12 = null;
            }
            activityVideoPlayerBinding12.ctasWrapper.setAlpha(1.0f);
            ActivityVideoPlayerBinding activityVideoPlayerBinding13 = this.binding;
            if (activityVideoPlayerBinding13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityVideoPlayerBinding2 = activityVideoPlayerBinding13;
            }
            activityVideoPlayerBinding2.ctasWrapper.setVisibility(0);
        }
        showOrHideClosedCaptionButton();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideVideoCtas(final View videoProgressCtasView, final View videoViewCtas, final View closeVideoCta, final View videoViewLandscapeCtas) {
        VideoPlayer videoSection;
        TheaterMode theaterMode;
        VideoPlayer videoSection2;
        TheaterMode theaterMode2;
        VideoPlayer videoSection3;
        TheaterMode theaterMode3;
        VideoPlayer videoSection4;
        TheaterMode theaterMode4;
        VideoPlayer videoSection5;
        TheaterMode theaterMode5;
        if (isAccessibilityEnabled()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(videoProgressCtasView, "alpha", new float[]{1.0f, 0.0f});
        ExperienceInfo.Config configuration = getExperienceRepository().getConfiguration();
        long activationTimeInMs = 0;
        objectAnimatorOfFloat.setDuration((configuration == null || (videoSection5 = configuration.getVideoSection()) == null || (theaterMode5 = videoSection5.getTheaterMode()) == null) ? 0L : theaterMode5.getActivationTimeInMs());
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$hideVideoCtas$animFadeOutVideoProgressCtas$1$1
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                videoProgressCtasView.setVisibility(8);
            }
        });
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(videoProgressCta…     })\n                }");
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(closeVideoCta, "alpha", new float[]{1.0f, 0.0f});
        ExperienceInfo.Config configuration2 = getExperienceRepository().getConfiguration();
        objectAnimatorOfFloat2.setDuration((configuration2 == null || (videoSection4 = configuration2.getVideoSection()) == null || (theaterMode4 = videoSection4.getTheaterMode()) == null) ? 0L : theaterMode4.getActivationTimeInMs());
        objectAnimatorOfFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$hideVideoCtas$animFadeOutCloseVideoCta$1$1
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                closeVideoCta.setVisibility(8);
            }
        });
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(closeVideoCta, \"…     })\n                }");
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(videoViewLandscapeCtas, "alpha", new float[]{1.0f, 0.0f});
        ExperienceInfo.Config configuration3 = getExperienceRepository().getConfiguration();
        objectAnimatorOfFloat3.setDuration((configuration3 == null || (videoSection3 = configuration3.getVideoSection()) == null || (theaterMode3 = videoSection3.getTheaterMode()) == null) ? 0L : theaterMode3.getActivationTimeInMs());
        objectAnimatorOfFloat3.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$hideVideoCtas$animFadeOutVideoLandscapeCtas$1$1
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                videoViewLandscapeCtas.setVisibility(8);
            }
        });
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat3, "ofFloat(videoViewLandsca…     })\n                }");
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(videoViewCtas, "alpha", new float[]{1.0f, 0.0f});
        ExperienceInfo.Config configuration4 = getExperienceRepository().getConfiguration();
        objectAnimatorOfFloat4.setDuration((configuration4 == null || (videoSection2 = configuration4.getVideoSection()) == null || (theaterMode2 = videoSection2.getTheaterMode()) == null) ? 0L : theaterMode2.getActivationTimeInMs());
        objectAnimatorOfFloat4.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$hideVideoCtas$animFadeOutVideoCtas$1$1
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                videoViewCtas.setVisibility(8);
            }
        });
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat4, "ofFloat(videoViewCtas, \"…     })\n                }");
        arrayList.add(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat2);
        arrayList.add(objectAnimatorOfFloat3);
        arrayList.add(objectAnimatorOfFloat4);
        ObjectAnimator[] objectAnimatorArr = (ObjectAnimator[]) arrayList.toArray(new ObjectAnimator[0]);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether((Animator[]) Arrays.copyOf(objectAnimatorArr, objectAnimatorArr.length));
        animatorSet.setInterpolator(new AccelerateInterpolator());
        ExperienceInfo.Config configuration5 = getExperienceRepository().getConfiguration();
        if (configuration5 != null && (videoSection = configuration5.getVideoSection()) != null && (theaterMode = videoSection.getTheaterMode()) != null) {
            activationTimeInMs = theaterMode.getActivationTimeInMs();
        }
        animatorSet.setDuration(activationTimeInMs);
        animatorSet.start();
    }

    private final void seekProcessed() {
        this.videoHasEnded = false;
        if (this.videoMediaStreamPlayable != null && !this.isVideoOnBackground && isVideoPlaying()) {
            VideoMediaStreamPlayable videoMediaStreamPlayable = this.videoMediaStreamPlayable;
            if (videoMediaStreamPlayable == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                videoMediaStreamPlayable = null;
            }
            videoMediaStreamPlayable.play();
        }
        updateProgress();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void skipToPrevious() {
        Map<String, String> mapBuildAnalyticsMap = buildAnalyticsMap();
        showVideoCtas();
        ActivityVideoPlayerBinding activityVideoPlayerBinding = this.binding;
        Handler handler = null;
        if (activityVideoPlayerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding = null;
        }
        activityVideoPlayerBinding.leftBackwardBackground.setVisibility(0);
        ActivityVideoPlayerBinding activityVideoPlayerBinding2 = this.binding;
        if (activityVideoPlayerBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding2 = null;
        }
        activityVideoPlayerBinding2.iconLeftBackward.setVisibility(0);
        if (!isAccessibilityEnabled()) {
            ActivityVideoPlayerBinding activityVideoPlayerBinding3 = this.binding;
            if (activityVideoPlayerBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding3 = null;
            }
            activityVideoPlayerBinding3.iconVideoBackward.setVisibility(0);
            ActivityVideoPlayerBinding activityVideoPlayerBinding4 = this.binding;
            if (activityVideoPlayerBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding4 = null;
            }
            activityVideoPlayerBinding4.iconRightForward.setVisibility(4);
        } else {
            ActivityVideoPlayerBinding activityVideoPlayerBinding5 = this.binding;
            if (activityVideoPlayerBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding5 = null;
            }
            activityVideoPlayerBinding5.iconRightForward.setVisibility(0);
        }
        ActivityVideoPlayerBinding activityVideoPlayerBinding6 = this.binding;
        if (activityVideoPlayerBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding6 = null;
        }
        activityVideoPlayerBinding6.rightForwardBackground.setVisibility(8);
        ActivityVideoPlayerBinding activityVideoPlayerBinding7 = this.binding;
        if (activityVideoPlayerBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding7 = null;
        }
        activityVideoPlayerBinding7.iconVideoForward.setVisibility(8);
        VideoMediaStreamPlayable videoMediaStreamPlayable = this.videoMediaStreamPlayable;
        if (videoMediaStreamPlayable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            videoMediaStreamPlayable = null;
        }
        ActivityVideoPlayerBinding activityVideoPlayerBinding8 = this.binding;
        if (activityVideoPlayerBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding8 = null;
        }
        activityVideoPlayerBinding8.videoPlayerView.removeCallbacks(this.seekProcessedAction);
        videoMediaStreamPlayable.cancelPendingProgressUpdates();
        videoMediaStreamPlayable.seek(videoMediaStreamPlayable.getCurrentVideoPosition() - ((long) CBLError.Code.HTTP_BASE));
        mapBuildAnalyticsMap.put("discovery.source", this.analyticsDiscoverySource);
        mapBuildAnalyticsMap.put("screen.variant", this.analyticsScreenVariant);
        String str = this.mediaTitle;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaTitle");
            str = null;
        }
        mapBuildAnalyticsMap.put("page.detailname", str);
        getVideoPlayerDelegate().trackAction("VideoBackward", mapBuildAnalyticsMap);
        if (isAccessibilityEnabled()) {
            return;
        }
        Runnable runnable = this.runnableHideLeft;
        if (runnable != null) {
            Handler handler2 = this.handler;
            if (handler2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("handler");
                handler2 = null;
            }
            handler2.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.runnableHideLeft;
        if (runnable2 != null) {
            Handler handler3 = this.handler;
            if (handler3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("handler");
            } else {
                handler = handler3;
            }
            handler.postDelayed(runnable2, 3500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void skipToNext() {
        if (isSkipNextAvailable()) {
            Map<String, String> mapBuildAnalyticsMap = buildAnalyticsMap();
            mapBuildAnalyticsMap.put("discovery.source", this.analyticsDiscoverySource);
            mapBuildAnalyticsMap.put("screen.variant", this.analyticsScreenVariant);
            String str = this.mediaTitle;
            ActivityVideoPlayerBinding activityVideoPlayerBinding = null;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaTitle");
                str = null;
            }
            mapBuildAnalyticsMap.put("page.detailname", str);
            getVideoPlayerDelegate().trackAction("VideoForward", mapBuildAnalyticsMap);
            showVideoCtas();
            ActivityVideoPlayerBinding activityVideoPlayerBinding2 = this.binding;
            if (activityVideoPlayerBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding2 = null;
            }
            activityVideoPlayerBinding2.rightForwardBackground.setVisibility(0);
            if (!isAccessibilityEnabled()) {
                ActivityVideoPlayerBinding activityVideoPlayerBinding3 = this.binding;
                if (activityVideoPlayerBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoPlayerBinding3 = null;
                }
                activityVideoPlayerBinding3.iconVideoForward.setVisibility(0);
                ActivityVideoPlayerBinding activityVideoPlayerBinding4 = this.binding;
                if (activityVideoPlayerBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoPlayerBinding4 = null;
                }
                activityVideoPlayerBinding4.iconLeftBackward.setVisibility(4);
            } else {
                ActivityVideoPlayerBinding activityVideoPlayerBinding5 = this.binding;
                if (activityVideoPlayerBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoPlayerBinding5 = null;
                }
                activityVideoPlayerBinding5.iconLeftBackward.setVisibility(0);
            }
            ActivityVideoPlayerBinding activityVideoPlayerBinding6 = this.binding;
            if (activityVideoPlayerBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding6 = null;
            }
            activityVideoPlayerBinding6.iconRightForward.setVisibility(0);
            ActivityVideoPlayerBinding activityVideoPlayerBinding7 = this.binding;
            if (activityVideoPlayerBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding7 = null;
            }
            activityVideoPlayerBinding7.leftBackwardBackground.setVisibility(8);
            ActivityVideoPlayerBinding activityVideoPlayerBinding8 = this.binding;
            if (activityVideoPlayerBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding8 = null;
            }
            activityVideoPlayerBinding8.iconVideoBackward.setVisibility(8);
            VideoMediaStreamPlayable videoMediaStreamPlayable = this.videoMediaStreamPlayable;
            if (videoMediaStreamPlayable != null) {
                if (videoMediaStreamPlayable == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                    videoMediaStreamPlayable = null;
                }
                VideoMediaStreamPlayable videoMediaStreamPlayable2 = this.videoMediaStreamPlayable;
                if (videoMediaStreamPlayable2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                    videoMediaStreamPlayable2 = null;
                }
                videoMediaStreamPlayable.seek(videoMediaStreamPlayable2.getCurrentVideoPosition() + ((long) CBLError.Code.HTTP_BASE));
            }
            if (isAccessibilityEnabled()) {
                return;
            }
            Runnable runnable = this.runnableHideRight;
            if (runnable != null) {
                Handler handler = this.handler;
                if (handler == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("handler");
                    handler = null;
                }
                handler.removeCallbacks(runnable);
            }
            Runnable runnable2 = this.runnableHideRight;
            if (runnable2 != null) {
                Handler handler2 = this.handler;
                if (handler2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("handler");
                    handler2 = null;
                }
                handler2.postDelayed(runnable2, 3500L);
            }
            ActivityVideoPlayerBinding activityVideoPlayerBinding9 = this.binding;
            if (activityVideoPlayerBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityVideoPlayerBinding = activityVideoPlayerBinding9;
            }
            TextView textView = activityVideoPlayerBinding.iconRightForward;
            Intrinsics.checkNotNullExpressionValue(textView, "binding.iconRightForward");
            hideVideoCtasWithDelay(textView);
        }
    }

    private final boolean isSkipNextAvailable() {
        VideoMediaStreamPlayable videoMediaStreamPlayable = this.videoMediaStreamPlayable;
        if (videoMediaStreamPlayable == null) {
            return false;
        }
        VideoMediaStreamPlayable videoMediaStreamPlayable2 = null;
        if (videoMediaStreamPlayable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            videoMediaStreamPlayable = null;
        }
        long currentVideoPosition = videoMediaStreamPlayable.getCurrentVideoPosition();
        VideoMediaStreamPlayable videoMediaStreamPlayable3 = this.videoMediaStreamPlayable;
        if (videoMediaStreamPlayable3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            videoMediaStreamPlayable3 = null;
        }
        boolean z = currentVideoPosition + ((long) CBLError.Code.HTTP_BASE) < videoMediaStreamPlayable3.getVideoDuration();
        VideoMediaStreamPlayable videoMediaStreamPlayable4 = this.videoMediaStreamPlayable;
        if (videoMediaStreamPlayable4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
        } else {
            videoMediaStreamPlayable2 = videoMediaStreamPlayable4;
        }
        return !videoMediaStreamPlayable2.isVideoEnded() && z;
    }

    private final String getAssetId(String mediaName) {
        String lastPathSegment;
        return (mediaName == null || (lastPathSegment = Uri.parse(mediaName).getLastPathSegment()) == null) ? "unknown" : lastPathSegment;
    }

    private final String numberOfCTAsOnScreen() {
        boolean z = this.isPrimaryCTAShowing;
        if (z && this.isSecondaryCTAShowing) {
            return "2";
        }
        if (z) {
            return "1";
        }
        return "none";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pause() {
        VideoMediaStreamPlayable videoMediaStreamPlayable = this.videoMediaStreamPlayable;
        if (videoMediaStreamPlayable != null) {
            String str = null;
            if (videoMediaStreamPlayable == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                videoMediaStreamPlayable = null;
            }
            videoMediaStreamPlayable.pause();
            Map<String, String> mapBuildAnalyticsMap = buildAnalyticsMap();
            String str2 = this.mediaTitle;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaTitle");
            } else {
                str = str2;
            }
            mapBuildAnalyticsMap.put("page.detailname", str);
            if (this.videoHasEnded) {
                return;
            }
            getVideoPlayerDelegate().trackAction("VideoPause", mapBuildAnalyticsMap);
        }
    }

    private final boolean hasFlexSpace() {
        ActivityVideoPlayerBinding activityVideoPlayerBinding = this.binding;
        if (activityVideoPlayerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding = null;
        }
        return activityVideoPlayerBinding.flexSpace.getHeight() > 0;
    }

    private final void showFullScreenUIWithFlexSpace() {
        ExperienceInfo.Config configuration;
        VideoPlayer videoSection;
        RotationCue rotationCue;
        ExperienceRepository experienceRepository = getExperienceRepository();
        int timeoutInMs = (experienceRepository == null || (configuration = experienceRepository.getConfiguration()) == null || (videoSection = configuration.getVideoSection()) == null || (rotationCue = videoSection.getRotationCue()) == null) ? 0 : rotationCue.getTimeoutInMs();
        ActivityVideoPlayerBinding activityVideoPlayerBinding = this.binding;
        if (activityVideoPlayerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding = null;
        }
        AnimUtils.setAlphaAnimation(activityVideoPlayerBinding.videoRotationCueContainer, timeoutInMs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showFullScreenUIWithoutFlexSpace() {
        getWindow().getDecorView().setSystemUiVisibility(4098);
        ActivityVideoPlayerBinding activityVideoPlayerBinding = this.binding;
        if (activityVideoPlayerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding = null;
        }
        Drawable background = activityVideoPlayerBinding.mediaPlayerWrapper.getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable != null) {
            gradientDrawable.setCornerRadius(0.0f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setupVideo() {
        String str = this.videoUrl;
        if (str != null) {
            boolean z = false;
            String str2 = null;
            if (!isValidUrl(str)) {
                getVideoPlayerDelegate().trackAction("ErrorVideo", buildAnalyticsMap());
                displayErrorMessage(GlueTextUtilKt.asGlueText(getString(R$string.video_full_screen_error_unavailable, "Video")), false);
            } else {
                ActivityVideoPlayerBinding activityVideoPlayerBinding = this.binding;
                if (activityVideoPlayerBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoPlayerBinding = null;
                }
                activityVideoPlayerBinding.videoPlayerView.setVisibility(0);
                VideoMediaStreamPlayable videoMediaStreamPlayable = this.videoMediaStreamPlayable;
                if (videoMediaStreamPlayable != null) {
                    if (videoMediaStreamPlayable == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                        videoMediaStreamPlayable = null;
                    }
                    videoMediaStreamPlayable.setVideoMediaStreamListener(this);
                    VideoMediaStreamPlayable videoMediaStreamPlayable2 = this.videoMediaStreamPlayable;
                    if (videoMediaStreamPlayable2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                        videoMediaStreamPlayable2 = null;
                    }
                    videoMediaStreamPlayable2.initVideoWithConfig(new DisneyVideoPlayerConfig.Builder(str).build());
                    if (!this.isVideoOnBackground) {
                        VideoMediaStreamPlayable videoMediaStreamPlayable3 = this.videoMediaStreamPlayable;
                        if (videoMediaStreamPlayable3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                            videoMediaStreamPlayable3 = null;
                        }
                        AccessibilityUtil accessibilityUtil = this.accessibilityUtil;
                        if (accessibilityUtil == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("accessibilityUtil");
                            accessibilityUtil = null;
                        }
                        videoMediaStreamPlayable3.toggleSound((accessibilityUtil.isVoiceOverEnabled() || isUnmutedByDefault) ? false : true);
                        ActivityVideoPlayerBinding activityVideoPlayerBinding2 = this.binding;
                        if (activityVideoPlayerBinding2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityVideoPlayerBinding2 = null;
                        }
                        TextView textView = activityVideoPlayerBinding2.videoVolume;
                        Intrinsics.checkNotNullExpressionValue(textView, "binding.videoVolume");
                        AccessibilityUtil accessibilityUtil2 = this.accessibilityUtil;
                        if (accessibilityUtil2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("accessibilityUtil");
                            accessibilityUtil2 = null;
                        }
                        updateViewMuteContentDescription(textView, (accessibilityUtil2.isVoiceOverEnabled() || isUnmutedByDefault) ? false : true);
                        ActivityVideoPlayerBinding activityVideoPlayerBinding3 = this.binding;
                        if (activityVideoPlayerBinding3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityVideoPlayerBinding3 = null;
                        }
                        TextView textView2 = activityVideoPlayerBinding3.videoVolumeLandscape;
                        Intrinsics.checkNotNullExpressionValue(textView2, "binding.videoVolumeLandscape");
                        AccessibilityUtil accessibilityUtil3 = this.accessibilityUtil;
                        if (accessibilityUtil3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("accessibilityUtil");
                            accessibilityUtil3 = null;
                        }
                        if (!accessibilityUtil3.isVoiceOverEnabled() && !isUnmutedByDefault) {
                            z = true;
                        }
                        updateViewMuteContentDescription(textView2, z);
                    }
                    ActivityVideoPlayerBinding activityVideoPlayerBinding4 = this.binding;
                    if (activityVideoPlayerBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityVideoPlayerBinding4 = null;
                    }
                    activityVideoPlayerBinding4.videoPlayPause.setText(getString(R$string.icon_video_media_player_pause_button));
                }
            }
            Map<String, String> mapBuildAnalyticsMap = buildAnalyticsMap();
            String str3 = this.mediaTitle;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaTitle");
            } else {
                str2 = str3;
            }
            mapBuildAnalyticsMap.put("page.detailname", str2);
            mapBuildAnalyticsMap.put("discovery.source", this.analyticsDiscoverySource);
            mapBuildAnalyticsMap.put("screen.variant", this.analyticsScreenVariant);
            getVideoPlayerDelegate().trackAction("VideoStart", mapBuildAnalyticsMap);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setupImage() {
        ImageView.ScaleType scaleType;
        String str = this.imageUrl;
        if (str != null) {
            if (!isValidUrl(str)) {
                displayErrorMessage(GlueTextUtilKt.asGlueText(getString(R$string.video_full_screen_error_unavailable, "Image")), false);
                return;
            }
            ActivityVideoPlayerBinding activityVideoPlayerBinding = null;
            displayLoadingState$default(this, false, 1, null);
            ActivityVideoPlayerBinding activityVideoPlayerBinding2 = this.binding;
            if (activityVideoPlayerBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding2 = null;
            }
            activityVideoPlayerBinding2.imageView.setVisibility(0);
            ActivityVideoPlayerBinding activityVideoPlayerBinding3 = this.binding;
            if (activityVideoPlayerBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityVideoPlayerBinding3 = null;
            }
            LottieAnimationView lottieAnimationView = activityVideoPlayerBinding3.imageView;
            if (this.fill) {
                scaleType = ImageView.ScaleType.CENTER_CROP;
            } else {
                scaleType = ImageView.ScaleType.CENTER_INSIDE;
            }
            lottieAnimationView.setScaleType(scaleType);
            if (StringsKt.endsWith(str, "gif", true)) {
                ActivityVideoPlayerBinding activityVideoPlayerBinding4 = this.binding;
                if (activityVideoPlayerBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityVideoPlayerBinding = activityVideoPlayerBinding4;
                }
                LottieAnimationView lottieAnimationView2 = activityVideoPlayerBinding.imageView;
                Intrinsics.checkNotNullExpressionValue(lottieAnimationView2, "binding.imageView");
                ImageType imageType = ImageType.GIF;
                Integer num = this.gifLoopCount;
                ImageUtils.loadImage$default((Context) this, lottieAnimationView2, new ImageDefinition(str, imageType, null, null, null, null, null, null, null, num != null ? num.intValue() : -1, null, null, 3580, null), (Integer) null, (Drawable) null, (ImageCallback) this, false, 88, (Object) null);
                return;
            }
            ActivityVideoPlayerBinding activityVideoPlayerBinding5 = this.binding;
            if (activityVideoPlayerBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityVideoPlayerBinding = activityVideoPlayerBinding5;
            }
            LottieAnimationView lottieAnimationView3 = activityVideoPlayerBinding.imageView;
            Intrinsics.checkNotNullExpressionValue(lottieAnimationView3, "binding.imageView");
            ImageUtils.loadImageAsync$default(this, str, lottieAnimationView3, null, this, 8, null);
        }
    }

    private final String convertMillisToHhMmSs(long millis) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long seconds = timeUnit.toSeconds(millis);
        long hours = timeUnit.toHours(millis);
        long minutes = timeUnit.toMinutes(millis);
        long j = seconds % ((long) 60);
        if (hours > 0) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(hours), Long.valueOf(minutes), Long.valueOf(j)}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str2 = String.format("%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(minutes), Long.valueOf(j)}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showRotationCueMessage(String rotationCueIcon) {
        VideoPlayer videoSection;
        RotationCue rotationCue;
        VideoPlayer videoSection2;
        RotationCue rotationCue2;
        VideoPlayer videoSection3;
        RotationCue rotationCue3;
        ActivityVideoPlayerBinding activityVideoPlayerBinding = this.binding;
        ActivityVideoPlayerBinding activityVideoPlayerBinding2 = null;
        if (activityVideoPlayerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding = null;
        }
        CardView cardView = activityVideoPlayerBinding.videoRotationCueContainer;
        ExperienceInfo.Config configuration = getExperienceRepository().getConfiguration();
        cardView.setCardBackgroundColor(ViewUtil.computeEffectiveColor(this, (configuration == null || (videoSection3 = configuration.getVideoSection()) == null || (rotationCue3 = videoSection3.getRotationCue()) == null) ? null : rotationCue3.getBackgroundColor(), R$color.video_full_screen_default_background_color));
        ActivityVideoPlayerBinding activityVideoPlayerBinding3 = this.binding;
        if (activityVideoPlayerBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding3 = null;
        }
        activityVideoPlayerBinding3.videoPopUpImage.setText(IconUtilKt.toIcon$default(rotationCueIcon, null, 1, null));
        ActivityVideoPlayerBinding activityVideoPlayerBinding4 = this.binding;
        if (activityVideoPlayerBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding4 = null;
        }
        activityVideoPlayerBinding4.videoPopUpMessage.setText(getVideoCueTextByOrientation());
        ActivityVideoPlayerBinding activityVideoPlayerBinding5 = this.binding;
        if (activityVideoPlayerBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding5 = null;
        }
        TextView textView = activityVideoPlayerBinding5.videoPopUpMessage;
        ExperienceInfo.Config configuration2 = getExperienceRepository().getConfiguration();
        textView.setTextColor(ViewUtil.computeEffectiveColor(this, (configuration2 == null || (videoSection2 = configuration2.getVideoSection()) == null || (rotationCue2 = videoSection2.getRotationCue()) == null) ? null : rotationCue2.getTextColor(), R$color.video_full_screen_default_text_color));
        ActivityVideoPlayerBinding activityVideoPlayerBinding6 = this.binding;
        if (activityVideoPlayerBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityVideoPlayerBinding2 = activityVideoPlayerBinding6;
        }
        CardView cardView2 = activityVideoPlayerBinding2.videoRotationCueContainer;
        ExperienceInfo.Config configuration3 = getExperienceRepository().getConfiguration();
        AnimUtils.setAlphaAnimation(cardView2, (configuration3 == null || (videoSection = configuration3.getVideoSection()) == null || (rotationCue = videoSection.getRotationCue()) == null) ? 0 : rotationCue.getTimeoutInMs());
        getVideoPlayerDelegate().enableCueAlert(false);
    }

    private final void showOrHideClosedCaptionButton() {
        if (isVideoPlaying()) {
            if (shouldDisplayCCButton()) {
                if (isOrientationLandscape()) {
                    showLandscapeClosedCaptionButton();
                    hidePortraitClosedCaptionButton();
                    return;
                } else {
                    showPortraitClosedCaptionButton();
                    hideLandscapeClosedCaptionButton();
                    return;
                }
            }
            hidePortraitClosedCaptionButton();
            hideLandscapeClosedCaptionButton();
        }
    }

    private final boolean isOrientationLandscape() {
        return getResources().getConfiguration().orientation == 2;
    }

    private final void showPortraitClosedCaptionButton() {
        ActivityVideoPlayerBinding activityVideoPlayerBinding = this.binding;
        ActivityVideoPlayerBinding activityVideoPlayerBinding2 = null;
        if (activityVideoPlayerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding = null;
        }
        activityVideoPlayerBinding.closedCaptionButton.setAlpha(1.0f);
        ActivityVideoPlayerBinding activityVideoPlayerBinding3 = this.binding;
        if (activityVideoPlayerBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityVideoPlayerBinding2 = activityVideoPlayerBinding3;
        }
        activityVideoPlayerBinding2.closedCaptionButton.setVisibility(0);
    }

    private final void hidePortraitClosedCaptionButton() {
        ActivityVideoPlayerBinding activityVideoPlayerBinding = this.binding;
        ActivityVideoPlayerBinding activityVideoPlayerBinding2 = null;
        if (activityVideoPlayerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding = null;
        }
        activityVideoPlayerBinding.closedCaptionButton.setAlpha(0.0f);
        ActivityVideoPlayerBinding activityVideoPlayerBinding3 = this.binding;
        if (activityVideoPlayerBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityVideoPlayerBinding2 = activityVideoPlayerBinding3;
        }
        activityVideoPlayerBinding2.closedCaptionButton.setVisibility(8);
    }

    private final void showLandscapeClosedCaptionButton() {
        ActivityVideoPlayerBinding activityVideoPlayerBinding = this.binding;
        ActivityVideoPlayerBinding activityVideoPlayerBinding2 = null;
        if (activityVideoPlayerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding = null;
        }
        activityVideoPlayerBinding.closedCaptionLandscapeButton.setAlpha(1.0f);
        ActivityVideoPlayerBinding activityVideoPlayerBinding3 = this.binding;
        if (activityVideoPlayerBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityVideoPlayerBinding2 = activityVideoPlayerBinding3;
        }
        activityVideoPlayerBinding2.closedCaptionLandscapeButton.setVisibility(0);
    }

    private final void hideLandscapeClosedCaptionButton() {
        ActivityVideoPlayerBinding activityVideoPlayerBinding = this.binding;
        ActivityVideoPlayerBinding activityVideoPlayerBinding2 = null;
        if (activityVideoPlayerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoPlayerBinding = null;
        }
        activityVideoPlayerBinding.closedCaptionLandscapeButton.setAlpha(0.0f);
        ActivityVideoPlayerBinding activityVideoPlayerBinding3 = this.binding;
        if (activityVideoPlayerBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityVideoPlayerBinding2 = activityVideoPlayerBinding3;
        }
        activityVideoPlayerBinding2.closedCaptionLandscapeButton.setVisibility(8);
    }

    private final void trackVideoProgressAnalytics() {
        if (this.displayConfig != DisplayConfig.VIDEO) {
            return;
        }
        Map<String, String> mapBuildAnalyticsMap = buildAnalyticsMap();
        String str = this.mediaTitle;
        VideoMediaStreamPlayable videoMediaStreamPlayable = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaTitle");
            str = null;
        }
        mapBuildAnalyticsMap.put("page.detailname", str);
        VideoMediaStreamPlayable videoMediaStreamPlayable2 = this.videoMediaStreamPlayable;
        if (videoMediaStreamPlayable2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            videoMediaStreamPlayable2 = null;
        }
        long videoDuration = videoMediaStreamPlayable2.getVideoDuration() / 1000;
        VideoMediaStreamPlayable videoMediaStreamPlayable3 = this.videoMediaStreamPlayable;
        if (videoMediaStreamPlayable3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
        } else {
            videoMediaStreamPlayable = videoMediaStreamPlayable3;
        }
        long currentVideoPosition = videoMediaStreamPlayable.getCurrentVideoPosition() / 1000;
        mapBuildAnalyticsMap.put("event43", String.valueOf(videoDuration));
        int i = videoDuration > 0 ? (int) ((currentVideoPosition * ((long) 100)) / videoDuration) : 0;
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (i >= 25) {
            listCreateListBuilder.add("event181");
        }
        if (i >= 50) {
            listCreateListBuilder.add("event182");
        }
        if (i >= 75) {
            listCreateListBuilder.add("event183");
        }
        mapBuildAnalyticsMap.put("&&events", CollectionsKt.joinToString$default(CollectionsKt.build(listCreateListBuilder), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        mapBuildAnalyticsMap.put("event237", String.valueOf(i));
        getVideoPlayerDelegate().trackAction("VideoProgress", mapBuildAnalyticsMap);
    }
}
