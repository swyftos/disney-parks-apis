package com.disney.wdpro.support.video;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.util.Patterns;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.CaptioningManager;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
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
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.deeplink.DeepLinkUtils;
import com.disney.wdpro.commons.monitor.ReachabilityMonitor;
import com.disney.wdpro.commons.utils.GlueTextUtil;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.facility.flex.ColorsDTO;
import com.disney.wdpro.facility.flex.CtaDTO;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.facility.model.RotationCue;
import com.disney.wdpro.facility.model.TheaterMode;
import com.disney.wdpro.facility.model.VideoPlayer;
import com.disney.wdpro.facility.model.VideoProgressBar;
import com.disney.wdpro.facility.repository.ExperienceRepository;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.AnalyticsConstants;
import com.disney.wdpro.support.util.AnimUtils;
import com.disney.wdpro.support.util.IconUtilKt;
import com.disney.wdpro.support.util.ImageCallback;
import com.disney.wdpro.support.util.ImageUtils;
import com.disney.wdpro.support.util.ViewUtil;
import com.disney.wdpro.support.views.HyperionButton;
import com.disney.wdpro.support.widget.Loader;
import com.disney.wdpro.support.widget.video.DisneyVideoPlayerConfig;
import com.disney.wdpro.support.widget.video.PlayerTouchDelegate;
import com.disney.wdpro.support.widget.video.PlayerTouchListener;
import com.disney.wdpro.support.widget.video.SwipeCallback;
import com.disney.wdpro.support.widget.video.SwipeToCloseHelper;
import com.disney.wdpro.support.widget.video.VideoDisneyView;
import com.disney.wdpro.support.widget.video.VideoMediaStreamListener;
import com.disney.wdpro.support.widget.video.VideoMediaStreamPlayable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.Util;
import com.google.android.gms.common.internal.ImagesContract;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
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
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: VideoPlayerActivity.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u00029D\b\u0016\u0018\u0000 á\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0004á\u0001â\u0001B\u0005¢\u0006\u0002\u0010\u0005J\u0014\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0]H\u0002J\u0010\u0010^\u001a\u00020_2\u0006\u0010`\u001a\u00020\u001eH\u0002J\b\u0010a\u001a\u00020_H\u0002J\u0010\u0010b\u001a\u00020\u000b2\u0006\u0010c\u001a\u00020MH\u0002J\b\u0010d\u001a\u00020_H\u0002J\u0018\u0010e\u001a\u00020_2\u0006\u0010f\u001a\u00020\u000b2\u0006\u0010g\u001a\u00020\u0007H\u0002J\u0012\u0010h\u001a\u00020_2\b\b\u0002\u0010i\u001a\u00020\u0007H\u0002J\b\u0010j\u001a\u00020\u0007H\u0016J\b\u0010k\u001a\u00020_H\u0002J\u0012\u0010l\u001a\u00020_2\b\b\u0002\u0010m\u001a\u00020\u0007H\u0002J\u0012\u0010n\u001a\u00020\u000b2\b\u0010o\u001a\u0004\u0018\u00010\u000bH\u0002J \u0010p\u001a\u00020q2\u0006\u0010r\u001a\u00020s2\u0006\u0010t\u001a\u00020s2\u0006\u0010u\u001a\u00020MH\u0002J\b\u0010v\u001a\u00020\u000bH\u0002J\b\u0010w\u001a\u00020\u0007H\u0002J\b\u0010x\u001a\u00020_H\u0002J\b\u0010y\u001a\u00020_H\u0002J\b\u0010z\u001a\u00020_H\u0002J(\u0010{\u001a\u00020_2\u0006\u0010|\u001a\u00020Y2\u0006\u0010}\u001a\u00020Y2\u0006\u0010~\u001a\u00020Y2\u0006\u0010\u007f\u001a\u00020YH\u0002J\u0012\u0010\u0080\u0001\u001a\u00020_2\u0007\u0010\u0081\u0001\u001a\u00020YH\u0002J\t\u0010\u0082\u0001\u001a\u00020_H\u0002J\t\u0010\u0083\u0001\u001a\u00020_H\u0002J\t\u0010\u0084\u0001\u001a\u00020\u0007H\u0002J\t\u0010\u0085\u0001\u001a\u00020\u0007H\u0002J\t\u0010\u0086\u0001\u001a\u00020\u0007H\u0002J\u0012\u0010\u0087\u0001\u001a\u00020\u00072\u0007\u0010\u0088\u0001\u001a\u00020\u000bH\u0002J\t\u0010\u0089\u0001\u001a\u00020\u000bH\u0002J\t\u0010\u008a\u0001\u001a\u00020_H\u0016J\u0013\u0010\u008b\u0001\u001a\u00020_2\b\u0010\u008c\u0001\u001a\u00030\u008d\u0001H\u0016J\u0015\u0010\u008e\u0001\u001a\u00020_2\n\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u0090\u0001H\u0014J\u001c\u0010\u0091\u0001\u001a\u00020_2\u0011\u0010\u0092\u0001\u001a\f\u0018\u00010\u0093\u0001j\u0005\u0018\u0001`\u0094\u0001H\u0016J\u001e\u0010\u0095\u0001\u001a\u00020\u00072\u0007\u0010\u0096\u0001\u001a\u00020\u001e2\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0098\u0001H\u0016J\t\u0010\u0099\u0001\u001a\u00020\u0007H\u0016J\u0012\u0010\u009a\u0001\u001a\u00020_2\u0007\u0010\u009b\u0001\u001a\u00020\u0007H\u0016J\u0013\u0010\u009c\u0001\u001a\u00020_2\b\u0010\u009d\u0001\u001a\u00030\u009e\u0001H\u0014J\t\u0010\u009f\u0001\u001a\u00020_H\u0014J\t\u0010 \u0001\u001a\u00020_H\u0016J\t\u0010¡\u0001\u001a\u00020_H\u0014J\t\u0010¢\u0001\u001a\u00020_H\u0016J\t\u0010£\u0001\u001a\u00020_H\u0014J\t\u0010¤\u0001\u001a\u00020_H\u0014J\t\u0010¥\u0001\u001a\u00020_H\u0016J\t\u0010¦\u0001\u001a\u00020_H\u0016J\t\u0010§\u0001\u001a\u00020_H\u0016J\t\u0010¨\u0001\u001a\u00020_H\u0016J\u0012\u0010©\u0001\u001a\u00020_2\u0007\u0010ª\u0001\u001a\u00020MH\u0016J\t\u0010«\u0001\u001a\u00020_H\u0016J\t\u0010¬\u0001\u001a\u00020_H\u0016J\t\u0010\u00ad\u0001\u001a\u00020_H\u0016J\t\u0010®\u0001\u001a\u00020_H\u0016J\t\u0010¯\u0001\u001a\u00020_H\u0016J\u0012\u0010°\u0001\u001a\u00020_2\u0007\u0010±\u0001\u001a\u00020\u0007H\u0016J\t\u0010²\u0001\u001a\u00020_H\u0002J\u0013\u0010³\u0001\u001a\u00020_2\b\u0010´\u0001\u001a\u00030\u009e\u0001H\u0002J\t\u0010µ\u0001\u001a\u00020_H\u0002J\t\u0010¶\u0001\u001a\u00020_H\u0002J\u0011\u0010·\u0001\u001a\u00020_2\u0006\u0010m\u001a\u00020\u0007H\u0002J\u0015\u0010¸\u0001\u001a\u00020_2\n\u0010¹\u0001\u001a\u0005\u0018\u00010º\u0001H\u0002J\u001f\u0010»\u0001\u001a\u00020_2\t\u0010¼\u0001\u001a\u0004\u0018\u00010\u000b2\t\u0010½\u0001\u001a\u0004\u0018\u00010\u000bH\u0002J\u001f\u0010¾\u0001\u001a\u00020_2\t\u0010¿\u0001\u001a\u0004\u0018\u00010\u000b2\t\u0010À\u0001\u001a\u0004\u0018\u00010\u000bH\u0002J$\u0010Á\u0001\u001a\u00020_2\u0007\u0010\u0081\u0001\u001a\u00020Y2\u0007\u0010Â\u0001\u001a\u00020M2\u0007\u0010Ã\u0001\u001a\u00020MH\u0002J\t\u0010Ä\u0001\u001a\u00020_H\u0002J\t\u0010Å\u0001\u001a\u00020_H\u0002J\t\u0010Æ\u0001\u001a\u00020\u0007H\u0002J\t\u0010Ç\u0001\u001a\u00020\u0007H\u0002J\t\u0010È\u0001\u001a\u00020_H\u0002J\t\u0010É\u0001\u001a\u00020_H\u0002J\t\u0010Ê\u0001\u001a\u00020_H\u0002J\t\u0010Ë\u0001\u001a\u00020_H\u0002J\t\u0010Ì\u0001\u001a\u00020_H\u0002J\u0012\u0010Í\u0001\u001a\u00020_2\u0007\u0010Î\u0001\u001a\u00020\u000bH\u0002J\t\u0010Ï\u0001\u001a\u00020_H\u0002J\t\u0010Ð\u0001\u001a\u00020_H\u0002J\t\u0010Ñ\u0001\u001a\u00020_H\u0002J\u0012\u0010Ò\u0001\u001a\u00020_2\u0007\u0010Ó\u0001\u001a\u00020\u0007H\u0002J-\u0010Ô\u0001\u001a\u00020_2\u0007\u0010\u0081\u0001\u001a\u00020Y2\u0007\u0010Õ\u0001\u001a\u00020\u000b2\u0007\u0010½\u0001\u001a\u00020\u000b2\u0007\u0010¼\u0001\u001a\u00020\u000bH\u0002J\u0012\u0010Ö\u0001\u001a\u00020_2\u0007\u0010×\u0001\u001a\u00020\u0007H\u0002J\t\u0010Ø\u0001\u001a\u00020_H\u0002J\u001b\u0010Ù\u0001\u001a\u00020_2\u0007\u0010Ú\u0001\u001a\u00020Y2\u0007\u0010Û\u0001\u001a\u00020\u0007H\u0002J\u001b\u0010Ü\u0001\u001a\u00020_2\u0007\u0010\u0081\u0001\u001a\u00020Y2\u0007\u0010×\u0001\u001a\u00020\u0007H\u0002J\r\u0010Ý\u0001\u001a\u00030Þ\u0001*\u00030ß\u0001J\u001f\u0010à\u0001\u001a\u00030Þ\u0001*\u00030ß\u00012\u0007\u0010½\u0001\u001a\u00020\u000b2\u0007\u0010¼\u0001\u001a\u00020\u000bR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001fR\u001e\u0010 \u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u000e\u0010&\u001a\u00020'X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010(\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u000e\u0010+\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00107\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u0010*R\u0010\u00108\u001a\u000209X\u0082\u0004¢\u0006\u0004\n\u0002\u0010:R\u000e\u0010;\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010<\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u000e\u0010B\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010C\u001a\u00020DX\u0082\u0004¢\u0006\u0004\n\u0002\u0010ER\u000e\u0010F\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010I\u001a\u0004\u0018\u00010JX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020MX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020OX\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010P\u001a\u00020Q8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u0010\u0010V\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010W\u001a\b\u0012\u0004\u0012\u00020Y0X*\u0004\u0018\u00010Y8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[¨\u0006ã\u0001"}, d2 = {"Lcom/disney/wdpro/support/video/VideoPlayerActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "Lcom/disney/wdpro/support/widget/video/VideoMediaStreamListener;", "Lcom/disney/wdpro/support/util/ImageCallback;", "Lcom/disney/wdpro/support/widget/video/SwipeCallback;", "()V", "accessibilityFirstPlay", "", "accessibilityUtil", "Lcom/disney/wdpro/support/util/AccessibilityUtil;", "additionalVideoCtaDeepLinkUrl", "", "additionalVideoCtaText", "analyticsDiscoverySource", "analyticsScreenVariant", "audioManager", "Landroid/media/AudioManager;", "ctaVideoDeepLinkUrl", "ctaVideoText", "displayConfig", "Lcom/disney/wdpro/support/video/VideoPlayerActivity$DisplayConfig;", "enableCapture", "experienceRepository", "Lcom/disney/wdpro/facility/repository/ExperienceRepository;", "getExperienceRepository", "()Lcom/disney/wdpro/facility/repository/ExperienceRepository;", "setExperienceRepository", "(Lcom/disney/wdpro/facility/repository/ExperienceRepository;)V", "fill", "gifLoopCount", "", "Ljava/lang/Integer;", "glueTextUtil", "Lcom/disney/wdpro/commons/utils/GlueTextUtil;", "getGlueTextUtil", "()Lcom/disney/wdpro/commons/utils/GlueTextUtil;", "setGlueTextUtil", "(Lcom/disney/wdpro/commons/utils/GlueTextUtil;)V", "handler", "Landroid/os/Handler;", "hasVideoFinished", "getHasVideoFinished", "()Z", "hasVideoMaxProgress", "hideAction", "Ljava/lang/Runnable;", "imageUrl", "isPrimaryCTAShowing", "isPrimaryLandscapeCTAShowing", "isSecondaryCTAShowing", "isSecondaryLandscapeCTAShowing", "isVideoBackward", "isVideoForward", "isVideoMuted", "isVideoOnBackground", "isVideoPlaying", "leftAreaTouchDelegate", "com/disney/wdpro/support/video/VideoPlayerActivity$leftAreaTouchDelegate$1", "Lcom/disney/wdpro/support/video/VideoPlayerActivity$leftAreaTouchDelegate$1;", "mediaTitle", "reachabilityMonitor", "Lcom/disney/wdpro/commons/monitor/ReachabilityMonitor;", "getReachabilityMonitor", "()Lcom/disney/wdpro/commons/monitor/ReachabilityMonitor;", "setReachabilityMonitor", "(Lcom/disney/wdpro/commons/monitor/ReachabilityMonitor;)V", "refTitle", "rightAreaTouchDelegate", "com/disney/wdpro/support/video/VideoPlayerActivity$rightAreaTouchDelegate$1", "Lcom/disney/wdpro/support/video/VideoPlayerActivity$rightAreaTouchDelegate$1;", "runnableHideLeft", "runnableHideRight", "seekProcessedAction", "swipeToCloseHelper", "Lcom/disney/wdpro/support/widget/video/SwipeToCloseHelper;", "updateProgressAction", "videoLastKnownPosition", "", "videoMediaStreamPlayable", "Lcom/disney/wdpro/support/widget/video/VideoMediaStreamPlayable;", "videoPlayerDelegate", "Lcom/disney/wdpro/support/video/VideoPlayerDelegate;", "getVideoPlayerDelegate", "()Lcom/disney/wdpro/support/video/VideoPlayerDelegate;", "setVideoPlayerDelegate", "(Lcom/disney/wdpro/support/video/VideoPlayerDelegate;)V", "videoUrl", "onClickEvents", "Lkotlinx/coroutines/flow/Flow;", "Landroid/view/View;", "getOnClickEvents", "(Landroid/view/View;)Lkotlinx/coroutines/flow/Flow;", "buildAnalyticsMap", "", "changeVolumeTo", "", "newVolume", "checkOrientationFromStart", "convertMillisToHhMmSs", "millis", "disableTapControls", "displayErrorMessage", "text", "displayRetryButton", "displayLoadingState", "isDisableTapControls", "displayNetworkErrorBanners", "enableTapControls", "finishVideo", "withSwipe", "getAssetId", "mediaName", "getFadeAnimation", "Landroid/view/animation/Animation;", "fromAlpha", "", "toAlpha", "duration", "getVideoCueTextByOrientation", "hasFlexSpace", "hideErrorAndLoadingState", "hideLandscapeClosedCaptionButton", "hidePortraitClosedCaptionButton", "hideVideoCtas", "videoProgressCtasView", "videoViewCtas", "closeVideoCta", "videoViewLandscapeCtas", "hideVideoCtasWithDelay", "view", "initPlayer", "initUIInteraction", "isCaptionManagerEnabled", "isOrientationLandscape", "isSkipNextAvailable", "isValidUrl", ImagesContract.URL, "numberOfCTAsOnScreen", "onBackPressed", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onError", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "onLandscapeActive", "onLoadingChanged", "isLoading", "onNewIntent", "intent", "Landroid/content/Intent;", "onPause", "onPlaybackError", "onResume", "onSeekProcessed", "onStart", "onStop", "onSuccess", "onSwipeCancelled", "onSwipeCompleted", "onSwipeStarted", "onTimelineChanged", "durationInMs", "onVideoStateBuffering", "onVideoStateEnded", "onVideoStateIdle", "onVideoStateReady", "onVideoStateStarted", "onWindowFocusChanged", "hasFocus", "pause", "populateVideoContent", "sourceIntent", "releasePlayer", "seekProcessed", "sendDismissActionAnalytics", "setDetailInfo", "pushContent", "Lcom/disney/wdpro/support/video/VideoContentData;", "setPrimaryCta", "ctaDeepLinkUrl", "ctaText", "setSecondaryCta", "additionalCtaText", "additionalCtaDeepLinkUrl", "setTrackPositionAccessibility", "startTime", "endTime", "setupImage", "setupVideo", "shouldDisplayCC", "shouldDisplayCCButton", "showFullScreenUIWithFlexSpace", "showFullScreenUIWithoutFlexSpace", "showLandscapeClosedCaptionButton", "showOrHideClosedCaptionButton", "showPortraitClosedCaptionButton", "showRotationCueMessage", "rotationCueIcon", "showVideoCtas", "skipToNext", "skipToPrevious", "toggleSubtitleDisplay", "show", "trackActionAccessibilityButton", AnalyticsConstants.ACTION, "updateContentDescription", "isPlaying", "updateProgress", "updateViewMuteContentDescription", "muteView", "isMuted", "updateViewPlayPauseContentDescription", "toCTA", "Lcom/disney/wdpro/support/dashboard/CTA;", "Lcom/disney/wdpro/facility/flex/CtaDTO;", "toPrimaryCTA", "Companion", "DisplayConfig", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class VideoPlayerActivity extends BaseActivity implements VideoMediaStreamListener, ImageCallback, SwipeCallback {
    private static final String CAMPAIGN_CODE_KEY = "campaignCode";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final boolean DEFAULT_CAPTURE_STATUS = false;
    private static final String DESCRIPTION_KEY = "descriptionKey";
    private static final String EMPTY_STRING = "";
    private static final String ENABLE_CAPTURE_BY_DEFAULT_KEY = "enableCaptureKey";
    private static final String FILL_KEY = "fillKey";
    private static final String GIF_EXTENSION = "gif";
    private static final String GIF_LOOP_COUNT_KEY = "gifLoopCountKey";
    private static final String HIDE_INFO_WINDOW_DELAY_KEY = "hideInfoWindowDelayKey";
    private static final String IMAGE = "Image";
    private static final String IMAGE_URL_KEY = "imageUrlKey";
    private static final String MEDIA = "Media";
    private static final long NUM_OF_MS_IN_A_SEC = 1000;
    private static final String PREF_VIDEO_HUB_VIDEO_SOURCE = "hubvideosource";
    private static final String PRIMARY_ACTION_TEXT_KEY = "primaryActionTextKey";
    private static final String PRIMARY_ACTION_URL_KEY = "primaryActionUrlKey";
    private static final long PROCESS_TAP_DELAY_IN_MS = 500;
    private static final int PROGRESS_BAR_DP_10 = 10;
    private static final int PROGRESS_BAR_DP_40 = 40;
    private static final String SECONDARY_ACTION_TEXT_KEY = "secondaryActionTextKey";
    private static final String SECONDARY_ACTION_URL_KEY = "secondaryActionUrlKey";
    private static final String TITLE_KEY = "titleKey";
    private static final String URL_KEY = "videoUrlKey";
    private static final String VIDEO = "Video";
    private static final long VIDEO_ALPHA_CTA_IN_MS = 3000;
    private static final long VIDEO_BACKWARD_FORWARD_HIDE_COMPONENTS_TIME_MS = 3500;
    private static final int VIDEO_BACKWARD_FORWARD_TIME_MS = 10000;
    private static final String VIDEO_CONTENT_HUB_SOURCE = "Content Hub";
    private static final String VIDEO_DASHBOARD_SOURCE = "Homescreen";
    private static final String VIDEO_LANDSCAPE = "Landscape";
    private static final int VIDEO_MAX_PROGRESS = 75;
    private static final String VIDEO_MAX_PROGRESS_EVENT_VALUE = "event183";
    private static final String VIDEO_PORTRAIT = "Portrait";
    private static final String VIDEO_PRIMARY_CTA_ON_SCREEN = "1";
    private static final String VIDEO_PUSH = "Push";
    private static final String VIDEO_SECONDARY_CTA_ON_SCREEN = "2";
    private static final long VOLUME_BAR_FADE_IN_ANIMATION_DURATION_MS = 300;
    private static final long VOLUME_BAR_FADE_OUT_ANIMATION_DURATION_MS = 1000;
    private static final String VOLUME_UNMUTED_BY_DEFAULT_KEY = "volumeUnmutedByDefaultKey";
    private static final String ZERO = "0";
    private static boolean isUnmutedByDefault;
    private AccessibilityUtil accessibilityUtil;
    private String additionalVideoCtaDeepLinkUrl;
    private String additionalVideoCtaText;
    private AudioManager audioManager;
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
    private String imageUrl;
    private boolean isPrimaryCTAShowing;
    private boolean isPrimaryLandscapeCTAShowing;
    private boolean isSecondaryCTAShowing;
    private boolean isSecondaryLandscapeCTAShowing;
    private boolean isVideoBackward;
    private boolean isVideoForward;
    private boolean isVideoMuted;
    private boolean isVideoOnBackground;
    private String mediaTitle;

    @Inject
    public ReachabilityMonitor reachabilityMonitor;
    private String refTitle;
    private SwipeToCloseHelper swipeToCloseHelper;
    private VideoMediaStreamPlayable videoMediaStreamPlayable;

    @Inject
    public VideoPlayerDelegate videoPlayerDelegate;
    private String videoUrl;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private boolean accessibilityFirstPlay = true;
    private long videoLastKnownPosition = C.TIME_UNSET;
    private DisplayConfig displayConfig = DisplayConfig.VIDEO;
    private String analyticsDiscoverySource = "";
    private String analyticsScreenVariant = "";
    private final Runnable updateProgressAction = new Runnable() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$$ExternalSyntheticLambda9
        @Override // java.lang.Runnable
        public final void run() {
            VideoPlayerActivity.updateProgressAction$lambda$0(this.f$0);
        }
    };
    private final Runnable seekProcessedAction = new Runnable() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$$ExternalSyntheticLambda10
        @Override // java.lang.Runnable
        public final void run() {
            VideoPlayerActivity.seekProcessedAction$lambda$1(this.f$0);
        }
    };
    private final Runnable hideAction = new Runnable() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$$ExternalSyntheticLambda11
        @Override // java.lang.Runnable
        public final void run() {
            VideoPlayerActivity.hideAction$lambda$2(this.f$0);
        }
    };
    private final Runnable runnableHideLeft = new Runnable() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$$ExternalSyntheticLambda12
        @Override // java.lang.Runnable
        public final void run() {
            VideoPlayerActivity.runnableHideLeft$lambda$3(this.f$0);
        }
    };
    private final Runnable runnableHideRight = new Runnable() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$$ExternalSyntheticLambda1
        @Override // java.lang.Runnable
        public final void run() {
            VideoPlayerActivity.runnableHideRight$lambda$4(this.f$0);
        }
    };
    private final VideoPlayerActivity$leftAreaTouchDelegate$1 leftAreaTouchDelegate = new PlayerTouchDelegate() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$leftAreaTouchDelegate$1
        @Override // com.disney.wdpro.support.widget.video.PlayerTouchDelegate
        public void onClick() {
            this.this$0.showVideoCtas();
            VideoPlayerActivity videoPlayerActivity = this.this$0;
            VideoDisneyView videoDisneyView = (VideoDisneyView) videoPlayerActivity._$_findCachedViewById(R.id.videoPlayerView);
            Intrinsics.checkNotNullExpressionValue(videoDisneyView, "videoPlayerView");
            videoPlayerActivity.hideVideoCtasWithDelay(videoDisneyView);
        }

        @Override // com.disney.wdpro.support.widget.video.PlayerTouchDelegate
        public void onDoubleTap() {
            this.this$0.skipToPrevious();
        }
    };
    private final VideoPlayerActivity$rightAreaTouchDelegate$1 rightAreaTouchDelegate = new PlayerTouchDelegate() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$rightAreaTouchDelegate$1
        @Override // com.disney.wdpro.support.widget.video.PlayerTouchDelegate
        public void onClick() {
            this.this$0.showVideoCtas();
            VideoPlayerActivity videoPlayerActivity = this.this$0;
            VideoDisneyView videoDisneyView = (VideoDisneyView) videoPlayerActivity._$_findCachedViewById(R.id.videoPlayerView);
            Intrinsics.checkNotNullExpressionValue(videoDisneyView, "videoPlayerView");
            videoPlayerActivity.hideVideoCtasWithDelay(videoDisneyView);
        }

        @Override // com.disney.wdpro.support.widget.video.PlayerTouchDelegate
        public void onDoubleTap() {
            this.this$0.skipToNext();
        }
    };

    /* JADX INFO: compiled from: VideoPlayerActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/support/video/VideoPlayerActivity$DisplayConfig;", "", "(Ljava/lang/String;I)V", "VIDEO", "IMAGE", "UNKNOWN", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum DisplayConfig {
        VIDEO,
        IMAGE,
        UNKNOWN
    }

    /* JADX INFO: compiled from: VideoPlayerActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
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

    @JvmStatic
    public static final Intent getIntent(Context context) {
        return INSTANCE.getIntent(context);
    }

    @JvmStatic
    public static final Intent getIntent(Context context, String str) {
        return INSTANCE.getIntent(context, str);
    }

    @JvmStatic
    public static final Intent getIntent(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, Long l, String str8, Boolean bool, boolean z) {
        return INSTANCE.getIntent(context, str, str2, str3, str4, str5, str6, str7, l, str8, bool, z);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public boolean displayNetworkErrorBanners() {
        return false;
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

    public final void setReachabilityMonitor(ReachabilityMonitor reachabilityMonitor) {
        Intrinsics.checkNotNullParameter(reachabilityMonitor, "<set-?>");
        this.reachabilityMonitor = reachabilityMonitor;
    }

    public final VideoPlayerDelegate getVideoPlayerDelegate() {
        VideoPlayerDelegate videoPlayerDelegate = this.videoPlayerDelegate;
        if (videoPlayerDelegate != null) {
            return videoPlayerDelegate;
        }
        Intrinsics.throwUninitializedPropertyAccessException("videoPlayerDelegate");
        return null;
    }

    public final void setVideoPlayerDelegate(VideoPlayerDelegate videoPlayerDelegate) {
        Intrinsics.checkNotNullParameter(videoPlayerDelegate, "<set-?>");
        this.videoPlayerDelegate = videoPlayerDelegate;
    }

    public final ExperienceRepository getExperienceRepository() {
        ExperienceRepository experienceRepository = this.experienceRepository;
        if (experienceRepository != null) {
            return experienceRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("experienceRepository");
        return null;
    }

    public final void setExperienceRepository(ExperienceRepository experienceRepository) {
        Intrinsics.checkNotNullParameter(experienceRepository, "<set-?>");
        this.experienceRepository = experienceRepository;
    }

    public final GlueTextUtil getGlueTextUtil() {
        GlueTextUtil glueTextUtil = this.glueTextUtil;
        if (glueTextUtil != null) {
            return glueTextUtil;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glueTextUtil");
        return null;
    }

    public final void setGlueTextUtil(GlueTextUtil glueTextUtil) {
        Intrinsics.checkNotNullParameter(glueTextUtil, "<set-?>");
        this.glueTextUtil = glueTextUtil;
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hideAction$lambda$2(VideoPlayerActivity videoPlayerActivity) {
        Intrinsics.checkNotNullParameter(videoPlayerActivity, "this$0");
        ConstraintLayout constraintLayout_$_findCachedViewById = videoPlayerActivity._$_findCachedViewById(R.id.video_ctas_wrapper);
        Intrinsics.checkNotNullExpressionValue(constraintLayout_$_findCachedViewById, "video_ctas_wrapper");
        ConstraintLayout constraintLayout_$_findCachedViewById2 = videoPlayerActivity._$_findCachedViewById(R.id.ctas_wrapper);
        Intrinsics.checkNotNullExpressionValue(constraintLayout_$_findCachedViewById2, "ctas_wrapper");
        TextView textView = (TextView) videoPlayerActivity._$_findCachedViewById(R.id.closeVideoButton);
        Intrinsics.checkNotNullExpressionValue(textView, "closeVideoButton");
        ConstraintLayout constraintLayout_$_findCachedViewById3 = videoPlayerActivity._$_findCachedViewById(R.id.ctas_landscape_wrapper);
        Intrinsics.checkNotNullExpressionValue(constraintLayout_$_findCachedViewById3, "ctas_landscape_wrapper");
        videoPlayerActivity.hideVideoCtas((View) constraintLayout_$_findCachedViewById, (View) constraintLayout_$_findCachedViewById2, textView, (View) constraintLayout_$_findCachedViewById3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runnableHideLeft$lambda$3(VideoPlayerActivity videoPlayerActivity) {
        Intrinsics.checkNotNullParameter(videoPlayerActivity, "this$0");
        videoPlayerActivity._$_findCachedViewById(R.id.left_backward_background).setVisibility(8);
        ((TextView) videoPlayerActivity._$_findCachedViewById(R.id.icon_left_backward)).setVisibility(8);
        ((TextView) videoPlayerActivity._$_findCachedViewById(R.id.icon_video_backward)).setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runnableHideRight$lambda$4(VideoPlayerActivity videoPlayerActivity) {
        Intrinsics.checkNotNullParameter(videoPlayerActivity, "this$0");
        videoPlayerActivity._$_findCachedViewById(R.id.right_forward_background).setVisibility(8);
        ((TextView) videoPlayerActivity._$_findCachedViewById(R.id.icon_video_forward)).setVisibility(8);
        ((TextView) videoPlayerActivity._$_findCachedViewById(R.id.icon_right_forward)).setVisibility(8);
    }

    /* JADX INFO: compiled from: VideoPlayerActivity.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u00103\u001a\u0002042\u0006\u00105\u001a\u000206H\u0007J\u0018\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u0004H\u0007J\u0085\u0001\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\b\u00108\u001a\u0004\u0018\u00010\u00042\b\u00109\u001a\u0004\u0018\u00010\u00042\b\u0010:\u001a\u0004\u0018\u00010\u00042\b\u0010;\u001a\u0004\u0018\u00010\u00042\b\u0010<\u001a\u0004\u0018\u00010\u00042\b\u0010=\u001a\u0004\u0018\u00010\u00042\b\u0010>\u001a\u0004\u0018\u00010\u00042\b\u0010?\u001a\u0004\u0018\u00010\u00122\b\u0010@\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010B\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010CR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010/\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u0006D"}, d2 = {"Lcom/disney/wdpro/support/video/VideoPlayerActivity$Companion;", "", "()V", "CAMPAIGN_CODE_KEY", "", "DEFAULT_CAPTURE_STATUS", "", "DESCRIPTION_KEY", "EMPTY_STRING", "ENABLE_CAPTURE_BY_DEFAULT_KEY", "FILL_KEY", "GIF_EXTENSION", "GIF_LOOP_COUNT_KEY", "HIDE_INFO_WINDOW_DELAY_KEY", "IMAGE", "IMAGE_URL_KEY", "MEDIA", "NUM_OF_MS_IN_A_SEC", "", "PREF_VIDEO_HUB_VIDEO_SOURCE", "PRIMARY_ACTION_TEXT_KEY", "PRIMARY_ACTION_URL_KEY", "PROCESS_TAP_DELAY_IN_MS", "PROGRESS_BAR_DP_10", "", "PROGRESS_BAR_DP_40", "SECONDARY_ACTION_TEXT_KEY", "SECONDARY_ACTION_URL_KEY", "TITLE_KEY", "URL_KEY", "VIDEO", "VIDEO_ALPHA_CTA_IN_MS", "VIDEO_BACKWARD_FORWARD_HIDE_COMPONENTS_TIME_MS", "VIDEO_BACKWARD_FORWARD_TIME_MS", "VIDEO_CONTENT_HUB_SOURCE", "VIDEO_DASHBOARD_SOURCE", "VIDEO_LANDSCAPE", "VIDEO_MAX_PROGRESS", "VIDEO_MAX_PROGRESS_EVENT_VALUE", "VIDEO_PORTRAIT", "VIDEO_PRIMARY_CTA_ON_SCREEN", "VIDEO_PUSH", "VIDEO_SECONDARY_CTA_ON_SCREEN", "VOLUME_BAR_FADE_IN_ANIMATION_DURATION_MS", "VOLUME_BAR_FADE_OUT_ANIMATION_DURATION_MS", "VOLUME_UNMUTED_BY_DEFAULT_KEY", "ZERO", "isUnmutedByDefault", "()Z", "setUnmutedByDefault", "(Z)V", "getIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "decodedVideoContentData", "videoUrl", "primaryActionUrl", "primaryActionText", "secondaryActionUrl", "secondaryActionText", "title", "description", "hideInfoWindowDelay", VideoPlayerActivity.CAMPAIGN_CODE_KEY, "volumeUnmuted", "enableCapture", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Z)Landroid/content/Intent;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean isUnmutedByDefault() {
            return VideoPlayerActivity.isUnmutedByDefault;
        }

        public final void setUnmutedByDefault(boolean z) {
            VideoPlayerActivity.isUnmutedByDefault = z;
        }

        @JvmStatic
        public final Intent getIntent(Context context, String videoUrl, String primaryActionUrl, String primaryActionText, String secondaryActionUrl, String secondaryActionText, String title, String description, Long hideInfoWindowDelay, String campaignCode, Boolean volumeUnmuted, boolean enableCapture) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) VideoPlayerActivity.class);
            intent.putExtra(VideoPlayerActivity.URL_KEY, videoUrl);
            intent.putExtra(VideoPlayerActivity.PRIMARY_ACTION_URL_KEY, primaryActionUrl);
            intent.putExtra(VideoPlayerActivity.PRIMARY_ACTION_TEXT_KEY, primaryActionText);
            intent.putExtra(VideoPlayerActivity.SECONDARY_ACTION_URL_KEY, secondaryActionUrl);
            intent.putExtra(VideoPlayerActivity.SECONDARY_ACTION_TEXT_KEY, secondaryActionText);
            intent.putExtra(VideoPlayerActivity.TITLE_KEY, title);
            intent.putExtra(VideoPlayerActivity.DESCRIPTION_KEY, description);
            intent.putExtra(VideoPlayerActivity.HIDE_INFO_WINDOW_DELAY_KEY, hideInfoWindowDelay);
            intent.putExtra(VideoPlayerActivity.CAMPAIGN_CODE_KEY, campaignCode);
            intent.putExtra(VideoPlayerActivity.VOLUME_UNMUTED_BY_DEFAULT_KEY, volumeUnmuted);
            intent.putExtra(VideoPlayerActivity.ENABLE_CAPTURE_BY_DEFAULT_KEY, enableCapture);
            return intent;
        }

        @JvmStatic
        public final Intent getIntent(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new Intent(context, (Class<?>) VideoPlayerActivity.class);
        }

        @JvmStatic
        public final Intent getIntent(Context context, String decodedVideoContentData) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(decodedVideoContentData, "decodedVideoContentData");
            Intent intent = new Intent(context, (Class<?>) VideoPlayerActivity.class);
            intent.putExtra(AnalyticsConstants.VIDEO_ACTION_CONTENT_KEY, decodedVideoContentData);
            return intent;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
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
        setContentView(R.layout.activity_video_player);
        _$_findCachedViewById(R.id.ui_container).getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity.onCreate.1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                VideoPlayerActivity.this._$_findCachedViewById(R.id.ui_container).getViewTreeObserver().removeOnPreDrawListener(this);
                VideoPlayerActivity.this.initUIInteraction();
                return true;
            }
        });
        VideoDisneyView videoDisneyView = (VideoDisneyView) _$_findCachedViewById(R.id.videoPlayerView);
        Intrinsics.checkNotNull(videoDisneyView, "null cannot be cast to non-null type com.disney.wdpro.support.widget.video.VideoMediaStreamPlayable");
        this.videoMediaStreamPlayable = videoDisneyView;
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "intent");
        populateVideoContent(intent);
        Context context = (Context) this;
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.getInstance(context);
        Intrinsics.checkNotNullExpressionValue(accessibilityUtil, "getInstance(this)");
        this.accessibilityUtil = accessibilityUtil;
        getWindow().addFlags(128);
        _$_findCachedViewById(R.id.ui_container).setBackground(new ColorDrawable(-16777216));
        this.handler = new Handler();
        Object systemService = getSystemService("audio");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.audioManager = (AudioManager) systemService;
        ((TextView) _$_findCachedViewById(R.id.closedCaptionButton)).setTag(false);
        ((TextView) _$_findCachedViewById(R.id.closeVideoButton)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoPlayerActivity.onCreate$lambda$5(this.f$0, view);
            }
        });
        ((TextView) _$_findCachedViewById(R.id.videoTime)).setText(convertMillisToHhMmSs(0L));
        _$_findCachedViewById(R.id.video_seekbar).setProgress(0);
        Drawable thumb = _$_findCachedViewById(R.id.video_seekbar).getThumb();
        ExperienceInfo.Config configuration = getExperienceRepository().getConfiguration();
        String backgroundColor = null;
        thumb.setTint(ViewUtil.computeEffectiveColor(context, (configuration == null || (videoSection5 = configuration.getVideoSection()) == null || (progressBar3 = videoSection5.getProgressBar()) == null) ? null : progressBar3.getDotColor(), R.color.video_full_screen_default_background_color));
        Drawable progressDrawable = _$_findCachedViewById(R.id.video_seekbar).getProgressDrawable();
        ExperienceInfo.Config configuration2 = getExperienceRepository().getConfiguration();
        progressDrawable.setTint(ViewUtil.computeEffectiveColor(context, (configuration2 == null || (videoSection4 = configuration2.getVideoSection()) == null || (progressBar2 = videoSection4.getProgressBar()) == null) ? null : progressBar2.getBackgroundColor(), R.color.video_full_screen_default_background_color));
        AppCompatSeekBar appCompatSeekBar_$_findCachedViewById = _$_findCachedViewById(R.id.video_seekbar);
        ExperienceInfo.Config configuration3 = getExperienceRepository().getConfiguration();
        appCompatSeekBar_$_findCachedViewById.setProgressTintList(ColorStateList.valueOf(ViewUtil.computeEffectiveColor(context, (configuration3 == null || (videoSection3 = configuration3.getVideoSection()) == null || (progressBar = videoSection3.getProgressBar()) == null) ? null : progressBar.getFillColor(), R.color.video_full_screen_default_background_color)));
        ProgressBar progressBar4 = (ProgressBar) _$_findCachedViewById(R.id.volumeProgressBar);
        AudioManager audioManager = this.audioManager;
        if (audioManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioManager");
            audioManager = null;
        }
        progressBar4.setMax(audioManager.getStreamMaxVolume(3));
        ((TextView) _$_findCachedViewById(R.id.videoRetry)).setPaintFlags(((TextView) _$_findCachedViewById(R.id.videoRetry)).getPaintFlags() | 8);
        ((TextView) _$_findCachedViewById(R.id.videoRetry)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoPlayerActivity.onCreate$lambda$6(this.f$0, view);
            }
        });
        ((TextView) _$_findCachedViewById(R.id.closedCaptionButton)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoPlayerActivity.onCreate$lambda$7(this.f$0, view);
            }
        });
        ((TextView) _$_findCachedViewById(R.id.closedCaptionLandscapeButton)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoPlayerActivity.onCreate$lambda$8(this.f$0, view);
            }
        });
        ViewCompat.setAccessibilityDelegate((TextView) _$_findCachedViewById(R.id.closeVideoButton), new AccessibilityDelegateCompat() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity.onCreate.6
            public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                info.setTraversalAfter((VideoDisneyView) VideoPlayerActivity.this._$_findCachedViewById(R.id.videoPlayerView));
                super.onInitializeAccessibilityNodeInfo(host, info);
            }
        });
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope((LifecycleOwner) this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass7(null), 3, (Object) null);
        ((TextView) _$_findCachedViewById(R.id.videoVolume)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoPlayerActivity.onCreate$lambda$9(this.f$0, view);
            }
        });
        ((TextView) _$_findCachedViewById(R.id.videoVolumeLandscape)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoPlayerActivity.onCreate$lambda$10(this.f$0, view);
            }
        });
        GlueTextUtil glueTextUtil = getGlueTextUtil();
        String string = getString(R.string.cb_videoPlayer_rotation_cue_icon);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.cb_vi…Player_rotation_cue_icon)");
        String string2 = glueTextUtil.getString(string);
        if (getVideoPlayerDelegate().isCueAlertEnabled() && string2.length() > 0) {
            showRotationCueMessage(string2);
        }
        VideoMediaStreamPlayable videoMediaStreamPlayable = this.videoMediaStreamPlayable;
        if (videoMediaStreamPlayable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            videoMediaStreamPlayable = null;
        }
        ExperienceInfo.Config configuration4 = getExperienceRepository().getConfiguration();
        videoMediaStreamPlayable.onVideoShutterBackgroundColor(ViewUtil.computeEffectiveColor(context, (configuration4 == null || (videoSection2 = configuration4.getVideoSection()) == null) ? null : videoSection2.getBackgroundColor(), R.color.video_full_screen_default_background_color));
        VideoMediaStreamPlayable videoMediaStreamPlayable2 = this.videoMediaStreamPlayable;
        if (videoMediaStreamPlayable2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            videoMediaStreamPlayable2 = null;
        }
        ExperienceInfo.Config configuration5 = getExperienceRepository().getConfiguration();
        if (configuration5 != null && (videoSection = configuration5.getVideoSection()) != null) {
            backgroundColor = videoSection.getBackgroundColor();
        }
        videoMediaStreamPlayable2.onVideoBackgroundResource(ViewUtil.computeEffectiveColor(context, backgroundColor, R.color.video_full_screen_default_background_color));
        showVideoCtas();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$5(VideoPlayerActivity videoPlayerActivity, View view) {
        Intrinsics.checkNotNullParameter(videoPlayerActivity, "this$0");
        finishVideo$default(videoPlayerActivity, false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$6(VideoPlayerActivity videoPlayerActivity, View view) {
        Intrinsics.checkNotNullParameter(videoPlayerActivity, "this$0");
        videoPlayerActivity.initPlayer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$7(VideoPlayerActivity videoPlayerActivity, View view) {
        Intrinsics.checkNotNullParameter(videoPlayerActivity, "this$0");
        Object tag = ((TextView) videoPlayerActivity._$_findCachedViewById(R.id.closedCaptionButton)).getTag();
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Boolean");
        videoPlayerActivity.toggleSubtitleDisplay(!((Boolean) tag).booleanValue());
        Map<String, String> mapBuildAnalyticsMap = videoPlayerActivity.buildAnalyticsMap();
        mapBuildAnalyticsMap.put(AnalyticsConstants.VIDEO_DISCOVERY_SOURCE, videoPlayerActivity.analyticsDiscoverySource);
        mapBuildAnalyticsMap.put(AnalyticsConstants.VIDEO_SCREEN_VARIANT, videoPlayerActivity.analyticsScreenVariant);
        String str = videoPlayerActivity.mediaTitle;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaTitle");
            str = null;
        }
        mapBuildAnalyticsMap.put(AnalyticsConstants.PAGE_DETAIL_NAME, str);
        videoPlayerActivity.getVideoPlayerDelegate().trackAction(AnalyticsConstants.VIDEO_CLOSED_CAPTION_ACTION, mapBuildAnalyticsMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$8(VideoPlayerActivity videoPlayerActivity, View view) {
        Intrinsics.checkNotNullParameter(videoPlayerActivity, "this$0");
        Object tag = ((TextView) videoPlayerActivity._$_findCachedViewById(R.id.closedCaptionButton)).getTag();
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Boolean");
        videoPlayerActivity.toggleSubtitleDisplay(!((Boolean) tag).booleanValue());
        Map<String, String> mapBuildAnalyticsMap = videoPlayerActivity.buildAnalyticsMap();
        mapBuildAnalyticsMap.put(AnalyticsConstants.VIDEO_DISCOVERY_SOURCE, videoPlayerActivity.analyticsDiscoverySource);
        mapBuildAnalyticsMap.put(AnalyticsConstants.VIDEO_SCREEN_VARIANT, videoPlayerActivity.analyticsScreenVariant);
        String str = videoPlayerActivity.mediaTitle;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaTitle");
            str = null;
        }
        mapBuildAnalyticsMap.put(AnalyticsConstants.PAGE_DETAIL_NAME, str);
        videoPlayerActivity.getVideoPlayerDelegate().trackAction(AnalyticsConstants.VIDEO_CLOSED_CAPTION_ACTION, mapBuildAnalyticsMap);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.support.video.VideoPlayerActivity$onCreate$7, reason: invalid class name */
    /* JADX INFO: compiled from: VideoPlayerActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.support.video.VideoPlayerActivity$onCreate$7", f = "VideoPlayerActivity.kt", i = {}, l = {400}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass7(Continuation<? super AnonymousClass7> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VideoPlayerActivity.this.new AnonymousClass7(continuation);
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
                this.label = 1;
                if (FlowKt.collectLatest(FlowKt.debounce(videoPlayerActivity.getOnClickEvents((TextView) videoPlayerActivity._$_findCachedViewById(R.id.videoPlayPause)), VideoPlayerActivity.VOLUME_BAR_FADE_IN_ANIMATION_DURATION_MS), new AnonymousClass1(VideoPlayerActivity.this, null), (Continuation) this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.disney.wdpro.support.video.VideoPlayerActivity$onCreate$7$1, reason: invalid class name */
        /* JADX INFO: compiled from: VideoPlayerActivity.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;"}, k = 3, mv = {1, 7, 1}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.support.video.VideoPlayerActivity$onCreate$7$1", f = "VideoPlayerActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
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

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (this.this$0.isVideoPlaying()) {
                        this.this$0.pause();
                        ((TextView) this.this$0._$_findCachedViewById(R.id.videoPlayPause)).setText(this.this$0.getString(R.string.icon_video_media_player_play_button));
                        this.this$0.showVideoCtas();
                    } else {
                        this.this$0.isVideoOnBackground = false;
                        VideoMediaStreamPlayable videoMediaStreamPlayable = null;
                        if (this.this$0.getHasVideoFinished()) {
                            VideoMediaStreamPlayable videoMediaStreamPlayable2 = this.this$0.videoMediaStreamPlayable;
                            if (videoMediaStreamPlayable2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                                videoMediaStreamPlayable2 = null;
                            }
                            videoMediaStreamPlayable2.seek(0L);
                            ((TextView) this.this$0._$_findCachedViewById(R.id.videoPlayPause)).setText(this.this$0.getString(R.string.icon_video_media_player_pause_button));
                        }
                        VideoMediaStreamPlayable videoMediaStreamPlayable3 = this.this$0.videoMediaStreamPlayable;
                        if (videoMediaStreamPlayable3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                        } else {
                            videoMediaStreamPlayable = videoMediaStreamPlayable3;
                        }
                        videoMediaStreamPlayable.play();
                        ((TextView) this.this$0._$_findCachedViewById(R.id.videoPlayPause)).setText(this.this$0.getString(R.string.icon_video_media_player_pause_button));
                        VideoPlayerActivity videoPlayerActivity = this.this$0;
                        View view = (ConstraintLayout) videoPlayerActivity._$_findCachedViewById(R.id.video_ctas_wrapper);
                        Intrinsics.checkNotNullExpressionValue(view, "video_ctas_wrapper");
                        View view2 = (ConstraintLayout) this.this$0._$_findCachedViewById(R.id.ctas_wrapper);
                        Intrinsics.checkNotNullExpressionValue(view2, "ctas_wrapper");
                        TextView textView = (TextView) this.this$0._$_findCachedViewById(R.id.closeVideoButton);
                        Intrinsics.checkNotNullExpressionValue(textView, "closeVideoButton");
                        View view3 = (ConstraintLayout) this.this$0._$_findCachedViewById(R.id.ctas_landscape_wrapper);
                        Intrinsics.checkNotNullExpressionValue(view3, "ctas_landscape_wrapper");
                        videoPlayerActivity.hideVideoCtas(view, view2, textView, view3);
                    }
                    VideoPlayerActivity videoPlayerActivity2 = this.this$0;
                    TextView textView2 = (TextView) videoPlayerActivity2._$_findCachedViewById(R.id.videoPlayPause);
                    Intrinsics.checkNotNullExpressionValue(textView2, "videoPlayPause");
                    videoPlayerActivity2.updateViewPlayPauseContentDescription(textView2, this.this$0.isVideoPlaying());
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$9(VideoPlayerActivity videoPlayerActivity, View view) {
        Intrinsics.checkNotNullParameter(videoPlayerActivity, "this$0");
        Map<String, String> mapBuildAnalyticsMap = videoPlayerActivity.buildAnalyticsMap();
        VideoMediaStreamPlayable videoMediaStreamPlayable = videoPlayerActivity.videoMediaStreamPlayable;
        VideoMediaStreamPlayable videoMediaStreamPlayable2 = null;
        if (videoMediaStreamPlayable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            videoMediaStreamPlayable = null;
        }
        if (videoMediaStreamPlayable.isVideoMuted()) {
            videoPlayerActivity.isVideoMuted = false;
            ((TextView) videoPlayerActivity._$_findCachedViewById(R.id.videoVolume)).setText(videoPlayerActivity.getString(R.string.icon_video_media_player_sound_on_button));
            VideoMediaStreamPlayable videoMediaStreamPlayable3 = videoPlayerActivity.videoMediaStreamPlayable;
            if (videoMediaStreamPlayable3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            } else {
                videoMediaStreamPlayable2 = videoMediaStreamPlayable3;
            }
            videoMediaStreamPlayable2.toggleSound(false);
            videoPlayerActivity.getVideoPlayerDelegate().trackAction(AnalyticsConstants.VIDEO_VOLUME_MUTE, mapBuildAnalyticsMap);
        } else {
            videoPlayerActivity.isVideoMuted = true;
            ((TextView) videoPlayerActivity._$_findCachedViewById(R.id.videoVolume)).setText(videoPlayerActivity.getString(R.string.icon_video_media_player_sound_off_button));
            VideoMediaStreamPlayable videoMediaStreamPlayable4 = videoPlayerActivity.videoMediaStreamPlayable;
            if (videoMediaStreamPlayable4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            } else {
                videoMediaStreamPlayable2 = videoMediaStreamPlayable4;
            }
            videoMediaStreamPlayable2.toggleSound(true);
            videoPlayerActivity.getVideoPlayerDelegate().trackAction(AnalyticsConstants.VIDEO_VOLUME_UNMUTE, mapBuildAnalyticsMap);
        }
        TextView textView = (TextView) videoPlayerActivity._$_findCachedViewById(R.id.videoVolume);
        Intrinsics.checkNotNullExpressionValue(textView, "videoVolume");
        videoPlayerActivity.updateViewMuteContentDescription(textView, videoPlayerActivity.isVideoMuted);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$10(VideoPlayerActivity videoPlayerActivity, View view) {
        Intrinsics.checkNotNullParameter(videoPlayerActivity, "this$0");
        Map<String, String> mapBuildAnalyticsMap = videoPlayerActivity.buildAnalyticsMap();
        VideoMediaStreamPlayable videoMediaStreamPlayable = videoPlayerActivity.videoMediaStreamPlayable;
        VideoMediaStreamPlayable videoMediaStreamPlayable2 = null;
        if (videoMediaStreamPlayable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            videoMediaStreamPlayable = null;
        }
        if (videoMediaStreamPlayable.isVideoMuted()) {
            videoPlayerActivity.isVideoMuted = false;
            ((TextView) videoPlayerActivity._$_findCachedViewById(R.id.videoVolumeLandscape)).setText(videoPlayerActivity.getString(R.string.icon_video_media_player_sound_on_button));
            VideoMediaStreamPlayable videoMediaStreamPlayable3 = videoPlayerActivity.videoMediaStreamPlayable;
            if (videoMediaStreamPlayable3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            } else {
                videoMediaStreamPlayable2 = videoMediaStreamPlayable3;
            }
            videoMediaStreamPlayable2.toggleSound(false);
            videoPlayerActivity.getVideoPlayerDelegate().trackAction(AnalyticsConstants.VIDEO_VOLUME_MUTE, mapBuildAnalyticsMap);
        } else {
            videoPlayerActivity.isVideoMuted = true;
            ((TextView) videoPlayerActivity._$_findCachedViewById(R.id.videoVolumeLandscape)).setText(videoPlayerActivity.getString(R.string.icon_video_media_player_sound_off_button));
            VideoMediaStreamPlayable videoMediaStreamPlayable4 = videoPlayerActivity.videoMediaStreamPlayable;
            if (videoMediaStreamPlayable4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            } else {
                videoMediaStreamPlayable2 = videoMediaStreamPlayable4;
            }
            videoMediaStreamPlayable2.toggleSound(true);
            videoPlayerActivity.getVideoPlayerDelegate().trackAction(AnalyticsConstants.VIDEO_VOLUME_UNMUTE, mapBuildAnalyticsMap);
        }
        TextView textView = (TextView) videoPlayerActivity._$_findCachedViewById(R.id.videoVolume);
        Intrinsics.checkNotNullExpressionValue(textView, "videoVolume");
        videoPlayerActivity.updateViewMuteContentDescription(textView, videoPlayerActivity.isVideoMuted);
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
        Map<String, String> mapBuildAnalyticsMap = buildAnalyticsMap();
        String str = null;
        if (i == 2) {
            this.analyticsScreenVariant = VIDEO_LANDSCAPE;
            mapBuildAnalyticsMap.put(AnalyticsConstants.VIDEO_SCREEN_VARIANT, VIDEO_LANDSCAPE);
            ((TextView) _$_findCachedViewById(R.id.video_rotation_cue_container).findViewById(R.id.video_pop_up_message)).setText(getVideoCueTextByOrientation());
            ((TextView) _$_findCachedViewById(R.id.videoVolumeLandscape)).setVisibility(0);
            ((TextView) _$_findCachedViewById(R.id.videoVolume)).setVisibility(8);
            ((TextView) _$_findCachedViewById(R.id.closedCaptionLandscapeButton)).setVisibility(shouldDisplayCCButton() ? 0 : 8);
            ((TextView) _$_findCachedViewById(R.id.closedCaptionButton)).setVisibility(8);
            String str2 = this.ctaVideoDeepLinkUrl;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ctaVideoDeepLinkUrl");
                str2 = null;
            }
            String str3 = this.ctaVideoText;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ctaVideoText");
                str3 = null;
            }
            setPrimaryCta(str2, str3);
            String str4 = this.additionalVideoCtaText;
            if (str4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("additionalVideoCtaText");
                str4 = null;
            }
            String str5 = this.additionalVideoCtaDeepLinkUrl;
            if (str5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("additionalVideoCtaDeepLinkUrl");
            } else {
                str = str5;
            }
            setSecondaryCta(str4, str);
            if (this.isPrimaryLandscapeCTAShowing) {
                ((HyperionButton) _$_findCachedViewById(R.id.videoDetailLandscapePrimaryButton)).setVisibility(0);
                ((HyperionButton) _$_findCachedViewById(R.id.videoDetailPrimaryButton)).setVisibility(8);
            } else if (this.isSecondaryLandscapeCTAShowing) {
                ((HyperionButton) _$_findCachedViewById(R.id.videoDetailLandscapeSecondaryButton)).setVisibility(0);
                ((HyperionButton) _$_findCachedViewById(R.id.videoDetailSecondaryButton)).setVisibility(8);
            }
            Context context = (Context) this;
            _$_findCachedViewById(R.id.video_ctas_wrapper).setPadding((int) ViewUtil.dpToPixels(40, context), (int) ViewUtil.dpToPixels(0, context), (int) ViewUtil.dpToPixels(40, context), (int) ViewUtil.dpToPixels(10, context));
            showOrHideClosedCaptionButton();
        } else {
            this.analyticsScreenVariant = VIDEO_PORTRAIT;
            mapBuildAnalyticsMap.put(AnalyticsConstants.VIDEO_SCREEN_VARIANT, VIDEO_PORTRAIT);
            ((TextView) _$_findCachedViewById(R.id.video_rotation_cue_container).findViewById(R.id.video_pop_up_message)).setText(getVideoCueTextByOrientation());
            ((TextView) _$_findCachedViewById(R.id.videoVolumeLandscape)).setVisibility(8);
            ((TextView) _$_findCachedViewById(R.id.videoVolume)).setVisibility(0);
            ((TextView) _$_findCachedViewById(R.id.closedCaptionLandscapeButton)).setVisibility(8);
            ((TextView) _$_findCachedViewById(R.id.closedCaptionButton)).setVisibility(0);
            String str6 = this.ctaVideoDeepLinkUrl;
            if (str6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ctaVideoDeepLinkUrl");
                str6 = null;
            }
            String str7 = this.ctaVideoText;
            if (str7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ctaVideoText");
                str7 = null;
            }
            setPrimaryCta(str6, str7);
            String str8 = this.additionalVideoCtaText;
            if (str8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("additionalVideoCtaText");
                str8 = null;
            }
            String str9 = this.additionalVideoCtaDeepLinkUrl;
            if (str9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("additionalVideoCtaDeepLinkUrl");
            } else {
                str = str9;
            }
            setSecondaryCta(str8, str);
            if (this.isPrimaryCTAShowing) {
                ((HyperionButton) _$_findCachedViewById(R.id.videoDetailLandscapePrimaryButton)).setVisibility(8);
                ((HyperionButton) _$_findCachedViewById(R.id.videoDetailPrimaryButton)).setVisibility(0);
            } else if (this.isSecondaryCTAShowing) {
                ((HyperionButton) _$_findCachedViewById(R.id.videoDetailLandscapeSecondaryButton)).setVisibility(8);
                ((HyperionButton) _$_findCachedViewById(R.id.videoDetailSecondaryButton)).setVisibility(0);
            }
            Context context2 = (Context) this;
            _$_findCachedViewById(R.id.video_ctas_wrapper).setPadding((int) ViewUtil.dpToPixels(10, context2), (int) ViewUtil.dpToPixels(0, context2), (int) ViewUtil.dpToPixels(10, context2), (int) ViewUtil.dpToPixels(10, context2));
            showOrHideClosedCaptionButton();
        }
        VideoPlayerDelegate videoPlayerDelegate = getVideoPlayerDelegate();
        String name = getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "javaClass.name");
        videoPlayerDelegate.trackStateWithSTEM(AnalyticsConstants.VIDEO_FULL_SCREEN_CONTENT, name, mapBuildAnalyticsMap);
    }

    private final String getVideoCueTextByOrientation() {
        String string;
        GlueTextUtil glueTextUtil = getGlueTextUtil();
        if (isOrientationLandscape()) {
            string = getString(R.string.cb_videoPlayer_rotation_cue_in_landscape);
        } else {
            string = getString(R.string.cb_videoPlayer_rotation_cue_in_portrait);
        }
        Intrinsics.checkNotNullExpressionValue(string, "if (isOrientationLandsca…n_portrait)\n            }");
        return glueTextUtil.getString(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void initUIInteraction() {
        AccessibilityUtil accessibilityUtil = this.accessibilityUtil;
        if (accessibilityUtil == null) {
            Intrinsics.throwUninitializedPropertyAccessException("accessibilityUtil");
            accessibilityUtil = null;
        }
        if (!accessibilityUtil.isVoiceOverEnabled()) {
            View view = (ConstraintLayout) _$_findCachedViewById(R.id.media_player_wrapper);
            Intrinsics.checkNotNullExpressionValue(view, "media_player_wrapper");
            View view2 = view;
            View view3 = (ConstraintLayout) _$_findCachedViewById(R.id.ui_container);
            Intrinsics.checkNotNullExpressionValue(view3, "ui_container");
            View view4 = view3;
            View view5 = (ConstraintLayout) _$_findCachedViewById(R.id.buttons_wrapper);
            Intrinsics.checkNotNullExpressionValue(view5, "buttons_wrapper");
            View view6 = view5;
            View view7 = (ConstraintLayout) _$_findCachedViewById(R.id.ctas_wrapper);
            Intrinsics.checkNotNullExpressionValue(view7, "ctas_wrapper");
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.gradient_vw);
            Intrinsics.checkNotNullExpressionValue(view_$_findCachedViewById, "gradient_vw");
            SwipeToCloseHelper swipeToCloseHelper = new SwipeToCloseHelper(view2, view4, view6, view7, view_$_findCachedViewById, this, isOrientationLandscape());
            this.swipeToCloseHelper = swipeToCloseHelper;
            _$_findCachedViewById(R.id.leftTap).setOnTouchListener(new PlayerTouchListener((Context) this, this.leftAreaTouchDelegate, swipeToCloseHelper));
            SwipeToCloseHelper swipeToCloseHelper2 = this.swipeToCloseHelper;
            if (swipeToCloseHelper2 != null) {
                _$_findCachedViewById(R.id.rightTap).setOnTouchListener(new PlayerTouchListener((Context) this, this.rightAreaTouchDelegate, swipeToCloseHelper2));
            }
        }
        ((VideoDisneyView) _$_findCachedViewById(R.id.videoPlayerView)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view8) {
                VideoPlayerActivity.initUIInteraction$lambda$13(this.f$0, view8);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initUIInteraction$lambda$13(VideoPlayerActivity videoPlayerActivity, View view) {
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
        view.removeCallbacks(this.hideAction);
        view.postDelayed(this.hideAction, VIDEO_BACKWARD_FORWARD_HIDE_COMPONENTS_TIME_MS);
    }

    private final void setPrimaryCta(String ctaDeepLinkUrl, String ctaText) {
        String str;
        VideoPlayer videoSection;
        ExperienceInfo.Config configuration = getExperienceRepository().getConfiguration();
        CtaDTO primaryCTA = (configuration == null || (videoSection = configuration.getVideoSection()) == null) ? null : videoSection.getPrimaryCTA();
        String str2 = ctaDeepLinkUrl;
        int i = 0;
        if (str2 != null && str2.length() != 0 && (str = ctaText) != null && str.length() != 0) {
            if (isOrientationLandscape()) {
                HyperionButton hyperionButton = (HyperionButton) _$_findCachedViewById(R.id.videoDetailLandscapePrimaryButton);
                HyperionButton hyperionButton2 = (HyperionButton) _$_findCachedViewById(R.id.videoDetailLandscapePrimaryButton);
                if (hyperionButton2 != null) {
                    if (primaryCTA != null) {
                        hyperionButton2.setButtonProperties(toPrimaryCTA(primaryCTA, ctaText, ctaDeepLinkUrl));
                    }
                    this.isPrimaryLandscapeCTAShowing = true;
                } else {
                    i = 8;
                }
                hyperionButton.setVisibility(i);
            } else {
                ((HyperionButton) _$_findCachedViewById(R.id.videoDetailLandscapePrimaryButton)).setVisibility(8);
                HyperionButton hyperionButton3 = (HyperionButton) _$_findCachedViewById(R.id.videoDetailPrimaryButton);
                HyperionButton hyperionButton4 = (HyperionButton) _$_findCachedViewById(R.id.videoDetailPrimaryButton);
                if (hyperionButton4 != null) {
                    if (primaryCTA != null) {
                        hyperionButton4.setButtonProperties(toPrimaryCTA(primaryCTA, ctaText, ctaDeepLinkUrl));
                    }
                    this.isPrimaryCTAShowing = true;
                } else {
                    i = 8;
                }
                hyperionButton3.setVisibility(i);
            }
            ((HyperionButton) _$_findCachedViewById(R.id.videoDetailPrimaryButton)).setText(str);
            ((HyperionButton) _$_findCachedViewById(R.id.videoDetailLandscapePrimaryButton)).setText(str);
            AppCompatButton appCompatButton = (HyperionButton) _$_findCachedViewById(R.id.videoDetailPrimaryButton);
            Intrinsics.checkNotNullExpressionValue(appCompatButton, "videoDetailPrimaryButton");
            trackActionAccessibilityButton((View) appCompatButton, AnalyticsConstants.VIDEO_PRIMARY_BUTTON_ACTION, ctaText, ctaDeepLinkUrl);
            AppCompatButton appCompatButton2 = (HyperionButton) _$_findCachedViewById(R.id.videoDetailLandscapePrimaryButton);
            Intrinsics.checkNotNullExpressionValue(appCompatButton2, "videoDetailLandscapePrimaryButton");
            trackActionAccessibilityButton((View) appCompatButton2, AnalyticsConstants.VIDEO_PRIMARY_BUTTON_ACTION, ctaText, ctaDeepLinkUrl);
            return;
        }
        if (isOrientationLandscape()) {
            ((HyperionButton) _$_findCachedViewById(R.id.videoDetailLandscapePrimaryButton)).setVisibility(4);
        } else {
            ((HyperionButton) _$_findCachedViewById(R.id.videoDetailPrimaryButton)).setVisibility(4);
            ((HyperionButton) _$_findCachedViewById(R.id.videoDetailLandscapePrimaryButton)).setVisibility(4);
        }
        this.isPrimaryCTAShowing = false;
        this.isPrimaryLandscapeCTAShowing = false;
    }

    private final void setSecondaryCta(String additionalCtaText, String additionalCtaDeepLinkUrl) {
        String str;
        VideoPlayer videoSection;
        ExperienceInfo.Config configuration = getExperienceRepository().getConfiguration();
        CtaDTO secondaryCTA = (configuration == null || (videoSection = configuration.getVideoSection()) == null) ? null : videoSection.getSecondaryCTA();
        String str2 = additionalCtaText;
        int i = 0;
        if (str2 != null && str2.length() != 0 && (str = additionalCtaDeepLinkUrl) != null && str.length() != 0) {
            if (isOrientationLandscape()) {
                ((HyperionButton) _$_findCachedViewById(R.id.videoDetailSecondaryButton)).setVisibility(8);
                HyperionButton hyperionButton = (HyperionButton) _$_findCachedViewById(R.id.videoDetailLandscapeSecondaryButton);
                HyperionButton hyperionButton2 = (HyperionButton) _$_findCachedViewById(R.id.videoDetailLandscapeSecondaryButton);
                if (hyperionButton2 != null) {
                    if (secondaryCTA != null) {
                        hyperionButton2.setButtonProperties(toCTA(secondaryCTA));
                    }
                    this.isSecondaryLandscapeCTAShowing = true;
                } else {
                    i = 8;
                }
                hyperionButton.setVisibility(i);
            } else {
                ((HyperionButton) _$_findCachedViewById(R.id.videoDetailLandscapeSecondaryButton)).setVisibility(8);
                HyperionButton hyperionButton3 = (HyperionButton) _$_findCachedViewById(R.id.videoDetailSecondaryButton);
                HyperionButton hyperionButton4 = (HyperionButton) _$_findCachedViewById(R.id.videoDetailSecondaryButton);
                if (hyperionButton4 != null) {
                    if (secondaryCTA != null) {
                        hyperionButton4.setButtonProperties(toCTA(secondaryCTA));
                    }
                    this.isSecondaryCTAShowing = true;
                } else {
                    i = 8;
                }
                hyperionButton3.setVisibility(i);
            }
            ((HyperionButton) _$_findCachedViewById(R.id.videoDetailSecondaryButton)).setText(str2);
            ((HyperionButton) _$_findCachedViewById(R.id.videoDetailLandscapeSecondaryButton)).setText(str2);
            AppCompatButton appCompatButton = (HyperionButton) _$_findCachedViewById(R.id.videoDetailSecondaryButton);
            Intrinsics.checkNotNullExpressionValue(appCompatButton, "videoDetailSecondaryButton");
            trackActionAccessibilityButton((View) appCompatButton, AnalyticsConstants.VIDEO_SECONDARY_BUTTON_ACTION, additionalCtaText, additionalCtaDeepLinkUrl);
            AppCompatButton appCompatButton2 = (HyperionButton) _$_findCachedViewById(R.id.videoDetailLandscapeSecondaryButton);
            Intrinsics.checkNotNullExpressionValue(appCompatButton2, "videoDetailLandscapeSecondaryButton");
            trackActionAccessibilityButton((View) appCompatButton2, AnalyticsConstants.VIDEO_SECONDARY_BUTTON_ACTION, additionalCtaText, additionalCtaDeepLinkUrl);
            return;
        }
        if (isOrientationLandscape()) {
            ((HyperionButton) _$_findCachedViewById(R.id.videoDetailLandscapeSecondaryButton)).setVisibility(8);
        } else {
            ((HyperionButton) _$_findCachedViewById(R.id.videoDetailSecondaryButton)).setVisibility(8);
            ((HyperionButton) _$_findCachedViewById(R.id.videoDetailLandscapeSecondaryButton)).setVisibility(8);
        }
        this.isSecondaryCTAShowing = false;
        this.isSecondaryLandscapeCTAShowing = false;
    }

    private final void setDetailInfo(VideoContentData pushContent) {
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        String stringExtra4;
        String stringExtra5;
        String ref;
        DisplayConfig displayConfig;
        String str = null;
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
            stringExtra = pushContent.getTitle();
            pushContent.getSubtitle();
            stringExtra2 = pushContent.getCtaText();
            stringExtra3 = pushContent.getCtaDeeplink();
            List<Cta> additionalCtas = pushContent.getAdditionalCtas();
            Cta cta = additionalCtas != null ? (Cta) CollectionsKt.firstOrNull(additionalCtas) : null;
            stringExtra4 = cta != null ? cta.getCtaText() : null;
            stringExtra5 = cta != null ? cta.getCtaDeeplink() : null;
            ref = pushContent.getRef();
            this.enableCapture = pushContent.getEnableCapture();
        } else {
            this.videoUrl = getIntent().getStringExtra(URL_KEY);
            this.imageUrl = getIntent().getStringExtra(IMAGE_URL_KEY);
            this.gifLoopCount = Integer.valueOf(getIntent().getIntExtra(GIF_LOOP_COUNT_KEY, -1));
            this.fill = getIntent().getBooleanExtra(FILL_KEY, false);
            if (!isUnmutedByDefault) {
                isUnmutedByDefault = getIntent().getBooleanExtra(VOLUME_UNMUTED_BY_DEFAULT_KEY, isUnmutedByDefault);
            }
            getIntent().getStringExtra(CAMPAIGN_CODE_KEY);
            stringExtra = getIntent().getStringExtra(TITLE_KEY);
            getIntent().getStringExtra(DESCRIPTION_KEY);
            stringExtra2 = getIntent().getStringExtra(PRIMARY_ACTION_TEXT_KEY);
            stringExtra3 = getIntent().getStringExtra(PRIMARY_ACTION_URL_KEY);
            stringExtra4 = getIntent().getStringExtra(SECONDARY_ACTION_TEXT_KEY);
            stringExtra5 = getIntent().getStringExtra(SECONDARY_ACTION_URL_KEY);
            this.enableCapture = getIntent().getBooleanExtra(ENABLE_CAPTURE_BY_DEFAULT_KEY, false);
            ref = null;
        }
        String str2 = this.videoUrl;
        if (str2 == null || str2.length() == 0) {
            String str3 = this.imageUrl;
            if (str3 == null || str3.length() == 0) {
                displayConfig = DisplayConfig.UNKNOWN;
            } else {
                displayConfig = DisplayConfig.IMAGE;
            }
            this.displayConfig = displayConfig;
        }
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mediaTitle = stringExtra;
        this.refTitle = String.valueOf(ref);
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.ctaVideoText = stringExtra2;
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.ctaVideoDeepLinkUrl = stringExtra3;
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        this.additionalVideoCtaText = stringExtra4;
        if (stringExtra5 == null) {
            stringExtra5 = "";
        }
        this.additionalVideoCtaDeepLinkUrl = stringExtra5;
        if (stringExtra3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctaVideoDeepLinkUrl");
            stringExtra3 = null;
        }
        String str4 = this.ctaVideoText;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctaVideoText");
            str4 = null;
        }
        setPrimaryCta(stringExtra3, str4);
        String str5 = this.additionalVideoCtaText;
        if (str5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("additionalVideoCtaText");
            str5 = null;
        }
        String str6 = this.additionalVideoCtaDeepLinkUrl;
        if (str6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("additionalVideoCtaDeepLinkUrl");
            str6 = null;
        }
        setSecondaryCta(str5, str6);
        VideoPlayerDelegate videoPlayerDelegate = getVideoPlayerDelegate();
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "javaClass.simpleName");
        Pair[] pairArr = new Pair[4];
        String str7 = this.mediaTitle;
        if (str7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaTitle");
            str7 = null;
        }
        pairArr[0] = TuplesKt.to(AnalyticsConstants.PAGE_DETAIL_NAME, str7);
        String str8 = this.refTitle;
        if (str8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refTitle");
        } else {
            str = str8;
        }
        pairArr[1] = TuplesKt.to(AnalyticsConstants.VIEW_TYPE, str);
        pairArr[2] = TuplesKt.to(AnalyticsConstants.ASSETID, getAssetId(this.videoUrl));
        pairArr[3] = TuplesKt.to(AnalyticsConstants.IMAGEORDER, numberOfCTAsOnScreen());
        videoPlayerDelegate.trackStateWithSTEM(AnalyticsConstants.VIDEO_FULL_SCREEN_CONTENT, simpleName, MapsKt.mapOf(pairArr));
        ViewCompat.setAccessibilityDelegate((VideoDisneyView) _$_findCachedViewById(R.id.videoPlayerView), new AccessibilityDelegateCompat() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity.setDetailInfo.2
            public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                info.setTraversalAfter((TextView) VideoPlayerActivity.this._$_findCachedViewById(R.id.closeVideoButton));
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
        view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VideoPlayerActivity.trackActionAccessibilityButton$lambda$23(this.f$0, ctaText, action, ctaDeepLinkUrl, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void trackActionAccessibilityButton$lambda$23(VideoPlayerActivity videoPlayerActivity, String str, String str2, String str3, View view) {
        Intrinsics.checkNotNullParameter(videoPlayerActivity, "this$0");
        Intrinsics.checkNotNullParameter(str, "$ctaText");
        Intrinsics.checkNotNullParameter(str2, "$action");
        Intrinsics.checkNotNullParameter(str3, "$ctaDeepLinkUrl");
        Map<String, String> mapBuildAnalyticsMap = videoPlayerActivity.buildAnalyticsMap();
        mapBuildAnalyticsMap.put(AnalyticsConstants.VIDEO_SCREEN_VARIANT, str);
        String str4 = videoPlayerActivity.mediaTitle;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaTitle");
            str4 = null;
        }
        mapBuildAnalyticsMap.put(AnalyticsConstants.PAGE_DETAIL_NAME, str4);
        mapBuildAnalyticsMap.put(AnalyticsConstants.IMAGEORDER, videoPlayerActivity.numberOfCTAsOnScreen());
        if (videoPlayerActivity.hasVideoMaxProgress) {
            mapBuildAnalyticsMap.put(AnalyticsConstants.VIDEO_MAX_PROGRESS_EVENT, VIDEO_MAX_PROGRESS_EVENT_VALUE);
        }
        videoPlayerActivity.getVideoPlayerDelegate().trackAction(str2, mapBuildAnalyticsMap);
        Navigator navigator = ((BaseActivity) videoPlayerActivity).navigator;
        Context applicationContext = videoPlayerActivity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        navigator.to(DeepLinkUtils.addDeepLinkSchema(applicationContext, str3)).navigate();
        if (((BaseActivity) videoPlayerActivity).navigator.getPendingNavigation(String.valueOf(BaseActivity.REQUEST_SIGNIN)) == null) {
            videoPlayerActivity.finish();
        }
    }

    private final void updateContentDescription(boolean isPlaying) {
        String string;
        if (isPlaying) {
            string = getString(R.string.video_full_screen_view_pause_status);
        } else {
            string = getString(R.string.video_full_screen_view_play_status);
        }
        Intrinsics.checkNotNullExpressionValue(string, "if (isPlaying) {\n       …ew_play_status)\n        }");
        VideoDisneyView videoDisneyView = (VideoDisneyView) _$_findCachedViewById(R.id.videoPlayerView);
        Intrinsics.checkNotNullExpressionValue(videoDisneyView, "videoPlayerView");
        VideoDisneyView videoDisneyView2 = videoDisneyView;
        String string2 = getString(R.string.video_full_screen_view_media_video);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.video…_screen_view_media_video)");
        String string3 = getString(R.string.video_full_screen_view_action, new Object[]{string});
        Intrinsics.checkNotNullExpressionValue(string3, "getString(R.string.video…iew_action, playerStatus)");
        if (this.displayConfig == DisplayConfig.IMAGE) {
            string2 = getString(R.string.video_full_screen_view_media_image);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.video…_screen_view_media_image)");
            LottieAnimationView lottieAnimationView_$_findCachedViewById = _$_findCachedViewById(R.id.image_view);
            Intrinsics.checkNotNullExpressionValue(lottieAnimationView_$_findCachedViewById, "image_view");
            videoDisneyView2 = (View) lottieAnimationView_$_findCachedViewById;
            string3 = "";
        }
        String[] strArr = new String[1];
        int i = R.string.video_full_screen_view;
        String str = this.mediaTitle;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaTitle");
            str = null;
        }
        strArr[0] = getString(i, new Object[]{string2, str, string3});
        AccessibilityUtil.setCompositeViewContentDescription(videoDisneyView2, strArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateViewPlayPauseContentDescription(View view, boolean isPlaying) {
        String string;
        if (isPlaying) {
            string = getString(R.string.video_full_screen_view_pause_status);
        } else {
            string = getString(R.string.video_full_screen_view_play_status);
        }
        Intrinsics.checkNotNullExpressionValue(string, "if (isPlaying) {\n       …ew_play_status)\n        }");
        AccessibilityUtil.setCompositeViewContentDescription(view, string);
    }

    private final void updateViewMuteContentDescription(View muteView, boolean isMuted) {
        String string;
        if (isMuted) {
            string = getString(R.string.video_full_screen_volume_on_status);
        } else {
            string = getString(R.string.video_full_screen_volume_off_status);
        }
        Intrinsics.checkNotNullExpressionValue(string, "if (isMuted) {\n         …ume_off_status)\n        }");
        AccessibilityUtil.setCompositeViewContentDescription(muteView, string);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void checkOrientationFromStart() {
        Map<String, String> mapBuildAnalyticsMap = buildAnalyticsMap();
        String str = null;
        if (isOrientationLandscape()) {
            this.analyticsScreenVariant = VIDEO_LANDSCAPE;
            mapBuildAnalyticsMap.put(AnalyticsConstants.VIDEO_SCREEN_VARIANT, VIDEO_LANDSCAPE);
            ((TextView) _$_findCachedViewById(R.id.videoVolumeLandscape)).setVisibility(0);
            ((TextView) _$_findCachedViewById(R.id.closedCaptionLandscapeButton)).setVisibility(shouldDisplayCCButton() ? 0 : 8);
            ((TextView) _$_findCachedViewById(R.id.videoVolume)).setVisibility(8);
            ((TextView) _$_findCachedViewById(R.id.closedCaptionButton)).setVisibility(8);
            Context context = (Context) this;
            _$_findCachedViewById(R.id.video_ctas_wrapper).setPadding((int) ViewUtil.dpToPixels(40, context), (int) ViewUtil.dpToPixels(0, context), (int) ViewUtil.dpToPixels(40, context), (int) ViewUtil.dpToPixels(10, context));
            String str2 = this.ctaVideoDeepLinkUrl;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ctaVideoDeepLinkUrl");
                str2 = null;
            }
            String str3 = this.ctaVideoText;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ctaVideoText");
                str3 = null;
            }
            setPrimaryCta(str2, str3);
            String str4 = this.additionalVideoCtaText;
            if (str4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("additionalVideoCtaText");
                str4 = null;
            }
            String str5 = this.additionalVideoCtaDeepLinkUrl;
            if (str5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("additionalVideoCtaDeepLinkUrl");
            } else {
                str = str5;
            }
            setSecondaryCta(str4, str);
            if (this.isPrimaryLandscapeCTAShowing) {
                ((HyperionButton) _$_findCachedViewById(R.id.videoDetailLandscapePrimaryButton)).setVisibility(0);
                ((HyperionButton) _$_findCachedViewById(R.id.videoDetailPrimaryButton)).setVisibility(8);
            } else if (this.isSecondaryLandscapeCTAShowing) {
                ((HyperionButton) _$_findCachedViewById(R.id.videoDetailLandscapeSecondaryButton)).setVisibility(0);
                ((HyperionButton) _$_findCachedViewById(R.id.videoDetailSecondaryButton)).setVisibility(8);
            }
        } else {
            this.analyticsScreenVariant = VIDEO_PORTRAIT;
            mapBuildAnalyticsMap.put(AnalyticsConstants.VIDEO_SCREEN_VARIANT, VIDEO_PORTRAIT);
            ((TextView) _$_findCachedViewById(R.id.videoVolumeLandscape)).setVisibility(8);
            ((TextView) _$_findCachedViewById(R.id.closedCaptionLandscapeButton)).setVisibility(8);
            ((HyperionButton) _$_findCachedViewById(R.id.videoDetailLandscapePrimaryButton)).setVisibility(8);
            ((HyperionButton) _$_findCachedViewById(R.id.videoDetailLandscapeSecondaryButton)).setVisibility(8);
            Context context2 = (Context) this;
            _$_findCachedViewById(R.id.video_ctas_wrapper).setPadding((int) ViewUtil.dpToPixels(10, context2), (int) ViewUtil.dpToPixels(0, context2), (int) ViewUtil.dpToPixels(10, context2), (int) ViewUtil.dpToPixels(10, context2));
            String str6 = this.ctaVideoDeepLinkUrl;
            if (str6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ctaVideoDeepLinkUrl");
                str6 = null;
            }
            String str7 = this.ctaVideoText;
            if (str7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ctaVideoText");
                str7 = null;
            }
            setPrimaryCta(str6, str7);
            String str8 = this.additionalVideoCtaText;
            if (str8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("additionalVideoCtaText");
                str8 = null;
            }
            String str9 = this.additionalVideoCtaDeepLinkUrl;
            if (str9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("additionalVideoCtaDeepLinkUrl");
            } else {
                str = str9;
            }
            setSecondaryCta(str8, str);
            if (this.isPrimaryCTAShowing) {
                ((HyperionButton) _$_findCachedViewById(R.id.videoDetailLandscapePrimaryButton)).setVisibility(8);
                ((HyperionButton) _$_findCachedViewById(R.id.videoDetailPrimaryButton)).setVisibility(0);
            } else if (this.isSecondaryCTAShowing) {
                ((HyperionButton) _$_findCachedViewById(R.id.videoDetailLandscapeSecondaryButton)).setVisibility(8);
                ((HyperionButton) _$_findCachedViewById(R.id.videoDetailSecondaryButton)).setVisibility(0);
            }
        }
        VideoPlayerDelegate videoPlayerDelegate = getVideoPlayerDelegate();
        String name = getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "javaClass.name");
        videoPlayerDelegate.trackStateWithSTEM(AnalyticsConstants.VIDEO_FULL_SCREEN_CONTENT, name, mapBuildAnalyticsMap);
    }

    protected void onStart() {
        super.onStart();
        if (Util.SDK_INT > 23) {
            initPlayer();
        }
        checkOrientationFromStart();
    }

    protected void onResume() {
        super.onResume();
        setVolumeControlStream(3);
        if (Util.SDK_INT <= 23) {
            initPlayer();
        }
        if (this.isVideoOnBackground) {
            pause();
            ((TextView) _$_findCachedViewById(R.id.videoPlayPause)).setText(getString(R.string.icon_video_media_player_play_button));
            TextView textView = (TextView) _$_findCachedViewById(R.id.videoPlayPause);
            Intrinsics.checkNotNullExpressionValue(textView, "videoPlayPause");
            updateViewPlayPauseContentDescription(textView, false);
            return;
        }
        VideoMediaStreamPlayable videoMediaStreamPlayable = this.videoMediaStreamPlayable;
        if (videoMediaStreamPlayable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            videoMediaStreamPlayable = null;
        }
        videoMediaStreamPlayable.play();
        ((TextView) _$_findCachedViewById(R.id.videoPlayPause)).setText(getString(R.string.icon_video_media_player_pause_button));
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.videoPlayPause);
        Intrinsics.checkNotNullExpressionValue(textView2, "videoPlayPause");
        updateViewPlayPauseContentDescription(textView2, true);
    }

    protected void onPause() {
        super.onPause();
        if (Util.SDK_INT <= 23) {
            releasePlayer();
        }
        this.isVideoOnBackground = true;
    }

    protected void onStop() {
        super.onStop();
        if (Util.SDK_INT > 23) {
            releasePlayer();
        }
    }

    private final void initPlayer() {
        hideErrorAndLoadingState();
        ((VideoDisneyView) _$_findCachedViewById(R.id.videoPlayerView)).setVisibility(8);
        _$_findCachedViewById(R.id.image_view).setVisibility(8);
        int i = WhenMappings.$EnumSwitchMapping$0[this.displayConfig.ordinal()];
        if (i == 1) {
            setupVideo();
        } else {
            if (i == 2) {
                setupImage();
                return;
            }
            String string = getString(R.string.video_full_screen_error_unavailable, new Object[]{MEDIA});
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.video…error_unavailable, MEDIA)");
            displayErrorMessage(string, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Map<String, String> buildAnalyticsMap() {
        String str;
        if (SharedPreferenceUtility.getBoolean((Context) this, PREF_VIDEO_HUB_VIDEO_SOURCE, false)) {
            str = VIDEO_CONTENT_HUB_SOURCE;
        } else {
            str = VIDEO_DASHBOARD_SOURCE;
        }
        this.analyticsDiscoverySource = str;
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to(AnalyticsConstants.LINK_CATEGORY, AnalyticsConstants.VIDEO_CATEGORY);
        String str2 = this.mediaTitle;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaTitle");
            str2 = null;
        }
        pairArr[1] = TuplesKt.to(AnalyticsConstants.PAGE_DETAIL_NAME, str2);
        pairArr[2] = TuplesKt.to(AnalyticsConstants.VIDEO_DISCOVERY_SOURCE, this.analyticsDiscoverySource);
        pairArr[3] = TuplesKt.to(AnalyticsConstants.VIDEO_SCREEN_VARIANT, this.analyticsScreenVariant);
        pairArr[4] = TuplesKt.to(AnalyticsConstants.ASSETID, getAssetId(this.videoUrl));
        return MapsKt.mutableMapOf(pairArr);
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

    private final Animation getFadeAnimation(float fromAlpha, float toAlpha, long duration) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(fromAlpha, toAlpha);
        alphaAnimation.setDuration(duration);
        alphaAnimation.setInterpolator(new LinearInterpolator());
        return alphaAnimation;
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamListener
    public void onVideoStateBuffering() {
        displayLoadingState$default(this, false, 1, null);
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamListener
    public void onVideoStateEnded() {
        updateContentDescription(false);
        ((TextView) _$_findCachedViewById(R.id.videoPlayPause)).setText(getString(R.string.icon_video_media_player_play_button));
        pause();
        Map<String, String> mapBuildAnalyticsMap = buildAnalyticsMap();
        String str = this.mediaTitle;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaTitle");
            str = null;
        }
        mapBuildAnalyticsMap.put(AnalyticsConstants.PAGE_DETAIL_NAME, str);
        getVideoPlayerDelegate().trackAction(AnalyticsConstants.VIDEO_END, mapBuildAnalyticsMap);
        TextView textView = (TextView) _$_findCachedViewById(R.id.videoPlayPause);
        Intrinsics.checkNotNullExpressionValue(textView, "videoPlayPause");
        updateViewPlayPauseContentDescription(textView, false);
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamListener
    public void onPlaybackError() {
        Map<String, String> mapBuildAnalyticsMap = buildAnalyticsMap();
        mapBuildAnalyticsMap.put(AnalyticsConstants.VIDEO_DISCOVERY_SOURCE, this.analyticsDiscoverySource);
        mapBuildAnalyticsMap.put(AnalyticsConstants.VIDEO_SCREEN_VARIANT, this.analyticsScreenVariant);
        getVideoPlayerDelegate().trackAction(AnalyticsConstants.VIDEO_NETWORK_ERROR, mapBuildAnalyticsMap);
        getVideoPlayerDelegate().trackAction(AnalyticsConstants.VIDEO_ERROR, mapBuildAnalyticsMap);
        if (getReachabilityMonitor().getPreviousEvent().isReachable()) {
            String string = getString(R.string.video_full_screen_error_unavailable, new Object[]{VIDEO});
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.video…error_unavailable, VIDEO)");
            displayErrorMessage(string, false);
        } else {
            String string2 = getString(R.string.video_full_screen_error_weak_or_no_internet_connection_message);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.video…ernet_connection_message)");
            displayErrorMessage(string2, true);
        }
    }

    private final void displayErrorMessage(String text, boolean displayRetryButton) {
        _$_findCachedViewById(R.id.errorAndLoadingBackground).setVisibility(0);
        ((TextView) _$_findCachedViewById(R.id.videoErrorMessage)).setText(text);
        ((TextView) _$_findCachedViewById(R.id.videoErrorMessage)).setVisibility(0);
        if (displayRetryButton) {
            ((TextView) _$_findCachedViewById(R.id.videoRetry)).setVisibility(0);
        } else {
            ((TextView) _$_findCachedViewById(R.id.videoRetry)).setVisibility(8);
        }
        ((Loader) _$_findCachedViewById(R.id.loadingProgress)).clearAnimation();
        ((Loader) _$_findCachedViewById(R.id.loadingProgress)).setVisibility(4);
        disableTapControls();
        AccessibilityUtil.setCompositeViewContentDescription((ConstraintLayout) _$_findCachedViewById(R.id.errorAndLoadingBackground), text);
    }

    private final void hideErrorAndLoadingState() {
        _$_findCachedViewById(R.id.errorAndLoadingBackground).setVisibility(4);
        ((TextView) _$_findCachedViewById(R.id.videoErrorMessage)).setVisibility(4);
        ((TextView) _$_findCachedViewById(R.id.videoRetry)).setVisibility(4);
        ((Loader) _$_findCachedViewById(R.id.loadingProgress)).clearAnimation();
        ((Loader) _$_findCachedViewById(R.id.loadingProgress)).setVisibility(4);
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

    private final void displayLoadingState(boolean isDisableTapControls) {
        if (isDisableTapControls) {
            disableTapControls();
        }
        ((TextView) _$_findCachedViewById(R.id.videoErrorMessage)).setVisibility(4);
        ((TextView) _$_findCachedViewById(R.id.videoRetry)).setVisibility(4);
        _$_findCachedViewById(R.id.errorAndLoadingBackground).setVisibility(0);
        ((Loader) _$_findCachedViewById(R.id.loadingProgress)).setVisibility(0);
        AccessibilityUtil.setCompositeViewContentDescription((ConstraintLayout) _$_findCachedViewById(R.id.errorAndLoadingBackground), getString(R.string.video_loading_state));
    }

    private final void enableTapControls() {
        _$_findCachedViewById(R.id.tapWrapper).setVisibility(0);
    }

    private final void disableTapControls() {
        _$_findCachedViewById(R.id.tapWrapper).setVisibility(8);
    }

    private final boolean isValidUrl(String url) {
        return Patterns.WEB_URL.matcher(url).matches() || StringsKt.startsWith$default(url, "asset:///", false, 2, (Object) null);
    }

    private final void populateVideoContent(Intent sourceIntent) {
        setDetailInfo(getVideoPlayerDelegate().extractVideoContent(sourceIntent));
    }

    protected void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        releasePlayer();
        populateVideoContent(intent);
        this.videoLastKnownPosition = C.TIME_UNSET;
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
        this.analyticsDiscoverySource = VIDEO_PUSH;
        Map<String, String> mapBuildAnalyticsMap = buildAnalyticsMap();
        mapBuildAnalyticsMap.put(AnalyticsConstants.VIDEO_DISCOVERY_SOURCE, this.analyticsDiscoverySource);
        VideoPlayerDelegate videoPlayerDelegate = getVideoPlayerDelegate();
        String name = getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "javaClass.name");
        videoPlayerDelegate.trackStateWithSTEM(AnalyticsConstants.VIDEO_FULL_SCREEN_CONTENT, name, mapBuildAnalyticsMap);
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamListener
    public void onVideoStateStarted() {
        AppCompatSeekBar appCompatSeekBar_$_findCachedViewById = _$_findCachedViewById(R.id.video_seekbar);
        VideoMediaStreamPlayable videoMediaStreamPlayable = this.videoMediaStreamPlayable;
        if (videoMediaStreamPlayable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            videoMediaStreamPlayable = null;
        }
        appCompatSeekBar_$_findCachedViewById.setMax((int) videoMediaStreamPlayable.getVideoDuration());
        updateContentDescription(true);
        ((TextView) _$_findCachedViewById(R.id.videoPlayPause)).setText(getString(R.string.icon_video_media_player_pause_button));
        if (shouldDisplayCCButton()) {
            toggleSubtitleDisplay(shouldDisplayCC());
            if (!isOrientationLandscape()) {
                ((TextView) _$_findCachedViewById(R.id.closedCaptionButton)).setVisibility(0);
                ((TextView) _$_findCachedViewById(R.id.closedCaptionLandscapeButton)).setVisibility(8);
            } else {
                ((TextView) _$_findCachedViewById(R.id.closedCaptionLandscapeButton)).setVisibility(0);
                ((TextView) _$_findCachedViewById(R.id.closedCaptionButton)).setVisibility(8);
            }
        } else {
            ((TextView) _$_findCachedViewById(R.id.closedCaptionButton)).setAlpha(0.0f);
            ((TextView) _$_findCachedViewById(R.id.closedCaptionLandscapeButton)).setAlpha(0.0f);
            ((TextView) _$_findCachedViewById(R.id.closedCaptionButton)).setVisibility(8);
            ((TextView) _$_findCachedViewById(R.id.closedCaptionLandscapeButton)).setVisibility(8);
        }
        ConstraintLayout constraintLayout_$_findCachedViewById = _$_findCachedViewById(R.id.video_ctas_wrapper);
        Intrinsics.checkNotNullExpressionValue(constraintLayout_$_findCachedViewById, "video_ctas_wrapper");
        ConstraintLayout constraintLayout_$_findCachedViewById2 = _$_findCachedViewById(R.id.ctas_wrapper);
        Intrinsics.checkNotNullExpressionValue(constraintLayout_$_findCachedViewById2, "ctas_wrapper");
        TextView textView = (TextView) _$_findCachedViewById(R.id.closeVideoButton);
        Intrinsics.checkNotNullExpressionValue(textView, "closeVideoButton");
        ConstraintLayout constraintLayout_$_findCachedViewById3 = _$_findCachedViewById(R.id.ctas_landscape_wrapper);
        Intrinsics.checkNotNullExpressionValue(constraintLayout_$_findCachedViewById3, "ctas_landscape_wrapper");
        hideVideoCtas((View) constraintLayout_$_findCachedViewById, (View) constraintLayout_$_findCachedViewById2, textView, (View) constraintLayout_$_findCachedViewById3);
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.videoPlayPause);
        Intrinsics.checkNotNullExpressionValue(textView2, "videoPlayPause");
        updateViewPlayPauseContentDescription(textView2, true);
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamListener
    public void onVideoStateReady() {
        hideErrorAndLoadingState();
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamListener
    public void onTimelineChanged(long durationInMs) {
        VideoMediaStreamPlayable videoMediaStreamPlayable;
        if (this.videoLastKnownPosition != C.TIME_UNSET && (videoMediaStreamPlayable = this.videoMediaStreamPlayable) != null) {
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
        ((VideoDisneyView) _$_findCachedViewById(R.id.videoPlayerView)).postDelayed(this.seekProcessedAction, 500L);
    }

    @Override // com.disney.wdpro.support.widget.video.VideoMediaStreamListener
    public void onLoadingChanged(boolean isLoading) {
        if (isLoading && !this.isVideoOnBackground) {
            getVideoPlayerDelegate().startDownloadingVideo();
        } else {
            getVideoPlayerDelegate().stopDownloadingVideo();
        }
    }

    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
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
        super.onBackPressed();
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

    @Override // com.disney.wdpro.support.util.ImageCallback
    public void onError(Exception e) {
        _$_findCachedViewById(R.id.image_view).setBackgroundColor(getResources().getColor(R.color.video_view_loader_background));
        if (getReachabilityMonitor().getPreviousEvent().isReachable()) {
            String string = getString(R.string.video_full_screen_error_unavailable, new Object[]{IMAGE});
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.video…error_unavailable, IMAGE)");
            displayErrorMessage(string, false);
        } else {
            String string2 = getString(R.string.video_full_screen_error_weak_or_no_internet_connection_message);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.video…ernet_connection_message)");
            displayErrorMessage(string2, true);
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
    public boolean onLandscapeActive() {
        return isOrientationLandscape();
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

    private final void finishVideo(boolean withSwipe) {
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
        mapBuildAnalyticsMap.put(AnalyticsConstants.PAGE_DETAIL_NAME, str2);
        if (this.hasVideoMaxProgress) {
            mapBuildAnalyticsMap.put(AnalyticsConstants.VIDEO_MAX_PROGRESS_EVENT, VIDEO_MAX_PROGRESS_EVENT_VALUE);
        }
        if (withSwipe) {
            str = AnalyticsConstants.VIDEO_DISMISS_WITH_SWIPE_ACTION;
        } else {
            str = AnalyticsConstants.VIDEO_DISMISS_ACTION;
        }
        getVideoPlayerDelegate().trackAction(str, mapBuildAnalyticsMap);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x004c  */
    /* JADX WARN: Code duplicated, block: B:16:0x0066 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0068  */
    /* JADX WARN: Code duplicated, block: B:18:0x0072  */
    /* JADX WARN: Code duplicated, block: B:19:0x0074  */
    private final void changeVolumeTo(int newVolume) {
        Map<String, String> mapBuildAnalyticsMap = buildAnalyticsMap();
        mapBuildAnalyticsMap.put(AnalyticsConstants.VIDEO_DISCOVERY_SOURCE, this.analyticsDiscoverySource);
        mapBuildAnalyticsMap.put(AnalyticsConstants.VIDEO_SCREEN_VARIANT, this.analyticsScreenVariant);
        AudioManager audioManager = this.audioManager;
        AudioManager audioManager2 = null;
        if (audioManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioManager");
            audioManager = null;
        }
        audioManager.setStreamVolume(3, newVolume, 0);
        ((ProgressBar) _$_findCachedViewById(R.id.volumeProgressBar)).setProgress(newVolume);
        VideoMediaStreamPlayable videoMediaStreamPlayable = this.videoMediaStreamPlayable;
        if (videoMediaStreamPlayable != null) {
            if (videoMediaStreamPlayable == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                videoMediaStreamPlayable = null;
            }
            if (videoMediaStreamPlayable.isVideoMuted()) {
                getVideoPlayerDelegate().trackAction(AnalyticsConstants.VIDEO_VOLUME_UNMUTE, mapBuildAnalyticsMap);
            } else if (newVolume <= 1) {
                if (newVolume == 0) {
                    getVideoPlayerDelegate().trackAction(AnalyticsConstants.VIDEO_VOLUME_MUTE, mapBuildAnalyticsMap);
                } else if (1 <= newVolume) {
                    getVideoPlayerDelegate().trackAction(AnalyticsConstants.VIDEO_VOLUME_UNMUTE, mapBuildAnalyticsMap);
                }
            } else if (newVolume == 0) {
                getVideoPlayerDelegate().trackAction(AnalyticsConstants.VIDEO_VOLUME_MUTE, mapBuildAnalyticsMap);
            } else if (1 <= newVolume) {
                getVideoPlayerDelegate().trackAction(AnalyticsConstants.VIDEO_VOLUME_UNMUTE, mapBuildAnalyticsMap);
            }
        } else if (newVolume <= 1 && newVolume <= ((ProgressBar) _$_findCachedViewById(R.id.volumeProgressBar)).getMax()) {
            getVideoPlayerDelegate().trackAction(AnalyticsConstants.VIDEO_VOLUME_CHANGE, mapBuildAnalyticsMap);
        } else if (newVolume == 0) {
            getVideoPlayerDelegate().trackAction(AnalyticsConstants.VIDEO_VOLUME_MUTE, mapBuildAnalyticsMap);
        } else if (1 <= newVolume && newVolume < 2) {
            getVideoPlayerDelegate().trackAction(AnalyticsConstants.VIDEO_VOLUME_UNMUTE, mapBuildAnalyticsMap);
        }
        AudioManager audioManager3 = this.audioManager;
        if (audioManager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioManager");
        } else {
            audioManager2 = audioManager3;
        }
        audioManager2.adjustStreamVolume(3, 0, 1);
    }

    private final void setTrackPositionAccessibility(View view, long startTime, long endTime) {
        AccessibilityUtil.setCompositeViewContentDescription(view, getString(R.string.video_full_screen_track_chapter_position, new Object[]{Long.valueOf(startTime), Long.valueOf(endTime)}), getString(R.string.video_full_screen_track_chapter_replay));
    }

    private final boolean isCaptionManagerEnabled() {
        Object systemService = getSystemService("captioning");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.CaptioningManager");
        return ((CaptioningManager) systemService).isEnabled();
    }

    private final void toggleSubtitleDisplay(boolean show) {
        String string;
        VideoMediaStreamPlayable videoMediaStreamPlayable = this.videoMediaStreamPlayable;
        if (videoMediaStreamPlayable != null) {
            if (videoMediaStreamPlayable == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                videoMediaStreamPlayable = null;
            }
            videoMediaStreamPlayable.toggleSubtitleDisplay(show);
        }
        if (show) {
            ((TextView) _$_findCachedViewById(R.id.closedCaptionButton)).setText(getString(R.string.icon_video_media_player_cc_on_button));
            ((TextView) _$_findCachedViewById(R.id.closedCaptionLandscapeButton)).setText(getString(R.string.icon_video_media_player_cc_on_button));
            string = getString(R.string.video_turn_close_caption_button_off);
        } else {
            ((TextView) _$_findCachedViewById(R.id.closedCaptionButton)).setText(getString(R.string.icon_video_media_player_cc_off_button));
            ((TextView) _$_findCachedViewById(R.id.closedCaptionLandscapeButton)).setText(getString(R.string.icon_video_media_player_cc_off_button));
            string = getString(R.string.video_turn_close_caption_button_on);
        }
        Intrinsics.checkNotNullExpressionValue(string, "if (show) {\n            …tion_button_on)\n        }");
        AccessibilityUtil.setCompositeViewContentDescription((TextView) _$_findCachedViewById(R.id.closedCaptionButton), string);
        ((TextView) _$_findCachedViewById(R.id.closedCaptionButton)).setTag(Boolean.valueOf(show));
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

    private final void updateProgress() {
        final VideoPlayerActivity videoPlayerActivity;
        VideoMediaStreamPlayable videoMediaStreamPlayable = this.videoMediaStreamPlayable;
        AccessibilityUtil accessibilityUtil = null;
        if (videoMediaStreamPlayable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            videoMediaStreamPlayable = null;
        }
        this.videoLastKnownPosition = videoMediaStreamPlayable.getCurrentVideoPosition();
        videoMediaStreamPlayable.updateProgress(this.updateProgressAction, 13L);
        long j = this.videoLastKnownPosition;
        ((TextView) _$_findCachedViewById(R.id.videoTime)).setText(convertMillisToHhMmSs(this.videoLastKnownPosition));
        _$_findCachedViewById(R.id.video_seekbar).setProgress((int) j);
        if (videoMediaStreamPlayable.getVideoDuration() > 0) {
            if ((((long) 100) * j) / (videoMediaStreamPlayable.getVideoDuration() / 1000) >= 75) {
                this.hasVideoMaxProgress = true;
            }
            AccessibilityUtil accessibilityUtil2 = this.accessibilityUtil;
            if (accessibilityUtil2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("accessibilityUtil");
            } else {
                accessibilityUtil = accessibilityUtil2;
            }
            if (accessibilityUtil.isVoiceOverEnabled() && this.accessibilityFirstPlay) {
                updateContentDescription(isVideoPlaying());
                pause();
            }
            long videoDuration = videoMediaStreamPlayable.getVideoDuration() / 1000;
            AppCompatSeekBar appCompatSeekBar_$_findCachedViewById = _$_findCachedViewById(R.id.video_seekbar);
            Intrinsics.checkNotNullExpressionValue(appCompatSeekBar_$_findCachedViewById, "video_seekbar");
            videoPlayerActivity = this;
            videoPlayerActivity.setTrackPositionAccessibility((View) appCompatSeekBar_$_findCachedViewById, j, videoDuration);
        } else {
            videoPlayerActivity = this;
        }
        videoPlayerActivity._$_findCachedViewById(R.id.video_seekbar).setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$updateProgress$1$1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser) {
                    ((VideoDisneyView) this.this$0._$_findCachedViewById(R.id.videoPlayerView)).seek(progress);
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
                this.this$0.showVideoCtas();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showVideoCtas() {
        ((TextView) _$_findCachedViewById(R.id.videoPlayPause)).setAlpha(1.0f);
        ((TextView) _$_findCachedViewById(R.id.videoTime)).setAlpha(1.0f);
        _$_findCachedViewById(R.id.video_seekbar).setAlpha(1.0f);
        _$_findCachedViewById(R.id.video_ctas_wrapper).setAlpha(1.0f);
        _$_findCachedViewById(R.id.video_ctas_wrapper).setVisibility(0);
        ((TextView) _$_findCachedViewById(R.id.closeVideoButton)).setAlpha(1.0f);
        ((TextView) _$_findCachedViewById(R.id.closeVideoButton)).setVisibility(0);
        if (isOrientationLandscape()) {
            _$_findCachedViewById(R.id.ctas_landscape_wrapper).setAlpha(1.0f);
            _$_findCachedViewById(R.id.ctas_landscape_wrapper).setVisibility(0);
        } else {
            _$_findCachedViewById(R.id.ctas_wrapper).setAlpha(1.0f);
            _$_findCachedViewById(R.id.ctas_wrapper).setVisibility(0);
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
        ArrayList arrayList = new ArrayList();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(videoProgressCtasView, AnimUtils.ALPHA_PROPERTY_NAME, new float[]{1.0f, 0.0f});
        ExperienceInfo.Config configuration = getExperienceRepository().getConfiguration();
        long activationTimeInMs = 0;
        objectAnimatorOfFloat.setDuration((configuration == null || (videoSection5 = configuration.getVideoSection()) == null || (theaterMode5 = videoSection5.getTheaterMode()) == null) ? 0L : theaterMode5.getActivationTimeInMs());
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$hideVideoCtas$animFadeOutVideoProgressCtas$1$1
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                videoProgressCtasView.setVisibility(8);
            }
        });
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(videoProgressCta…         })\n            }");
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(closeVideoCta, AnimUtils.ALPHA_PROPERTY_NAME, new float[]{1.0f, 0.0f});
        ExperienceInfo.Config configuration2 = getExperienceRepository().getConfiguration();
        objectAnimatorOfFloat2.setDuration((configuration2 == null || (videoSection4 = configuration2.getVideoSection()) == null || (theaterMode4 = videoSection4.getTheaterMode()) == null) ? 0L : theaterMode4.getActivationTimeInMs());
        objectAnimatorOfFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$hideVideoCtas$animFadeOutCloseVideoCta$1$1
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                closeVideoCta.setVisibility(8);
            }
        });
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(closeVideoCta, \"…         })\n            }");
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(videoViewLandscapeCtas, AnimUtils.ALPHA_PROPERTY_NAME, new float[]{1.0f, 0.0f});
        ExperienceInfo.Config configuration3 = getExperienceRepository().getConfiguration();
        objectAnimatorOfFloat3.setDuration((configuration3 == null || (videoSection3 = configuration3.getVideoSection()) == null || (theaterMode3 = videoSection3.getTheaterMode()) == null) ? 0L : theaterMode3.getActivationTimeInMs());
        objectAnimatorOfFloat3.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$hideVideoCtas$animFadeOutVideoLandscapeCtas$1$1
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                videoViewLandscapeCtas.setVisibility(8);
            }
        });
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat3, "ofFloat(videoViewLandsca…         })\n            }");
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(videoViewCtas, AnimUtils.ALPHA_PROPERTY_NAME, new float[]{1.0f, 0.0f});
        ExperienceInfo.Config configuration4 = getExperienceRepository().getConfiguration();
        objectAnimatorOfFloat4.setDuration((configuration4 == null || (videoSection2 = configuration4.getVideoSection()) == null || (theaterMode2 = videoSection2.getTheaterMode()) == null) ? 0L : theaterMode2.getActivationTimeInMs());
        objectAnimatorOfFloat4.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.video.VideoPlayerActivity$hideVideoCtas$animFadeOutVideoCtas$1$1
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                videoViewCtas.setVisibility(8);
            }
        });
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat4, "ofFloat(videoViewCtas, \"…\n            })\n        }");
        arrayList.add(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat2);
        arrayList.add(objectAnimatorOfFloat3);
        arrayList.add(objectAnimatorOfFloat4);
        Object[] array = arrayList.toArray(new ObjectAnimator[0]);
        Intrinsics.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        ObjectAnimator[] objectAnimatorArr = (ObjectAnimator[]) array;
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
        _$_findCachedViewById(R.id.left_backward_background).setVisibility(0);
        ((TextView) _$_findCachedViewById(R.id.icon_left_backward)).setVisibility(0);
        ((TextView) _$_findCachedViewById(R.id.icon_video_backward)).setVisibility(0);
        _$_findCachedViewById(R.id.right_forward_background).setVisibility(8);
        ((TextView) _$_findCachedViewById(R.id.icon_video_forward)).setVisibility(8);
        ((TextView) _$_findCachedViewById(R.id.icon_right_forward)).setVisibility(8);
        VideoMediaStreamPlayable videoMediaStreamPlayable = this.videoMediaStreamPlayable;
        Handler handler = null;
        if (videoMediaStreamPlayable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            videoMediaStreamPlayable = null;
        }
        ((VideoDisneyView) _$_findCachedViewById(R.id.videoPlayerView)).removeCallbacks(this.seekProcessedAction);
        videoMediaStreamPlayable.cancelPendingProgressUpdates();
        videoMediaStreamPlayable.seek(videoMediaStreamPlayable.getCurrentVideoPosition() - ((long) 10000));
        mapBuildAnalyticsMap.put(AnalyticsConstants.VIDEO_DISCOVERY_SOURCE, this.analyticsDiscoverySource);
        mapBuildAnalyticsMap.put(AnalyticsConstants.VIDEO_SCREEN_VARIANT, this.analyticsScreenVariant);
        String str = this.mediaTitle;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaTitle");
            str = null;
        }
        mapBuildAnalyticsMap.put(AnalyticsConstants.PAGE_DETAIL_NAME, str);
        getVideoPlayerDelegate().trackAction(AnalyticsConstants.VIDEO_BACKWARD, mapBuildAnalyticsMap);
        Handler handler2 = this.handler;
        if (handler2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handler");
            handler2 = null;
        }
        handler2.removeCallbacks(this.runnableHideLeft);
        Handler handler3 = this.handler;
        if (handler3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handler");
        } else {
            handler = handler3;
        }
        handler.postDelayed(this.runnableHideLeft, VIDEO_BACKWARD_FORWARD_HIDE_COMPONENTS_TIME_MS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void skipToNext() {
        if (isSkipNextAvailable()) {
            Map<String, String> mapBuildAnalyticsMap = buildAnalyticsMap();
            mapBuildAnalyticsMap.put(AnalyticsConstants.VIDEO_DISCOVERY_SOURCE, this.analyticsDiscoverySource);
            mapBuildAnalyticsMap.put(AnalyticsConstants.VIDEO_SCREEN_VARIANT, this.analyticsScreenVariant);
            String str = this.mediaTitle;
            Handler handler = null;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaTitle");
                str = null;
            }
            mapBuildAnalyticsMap.put(AnalyticsConstants.PAGE_DETAIL_NAME, str);
            getVideoPlayerDelegate().trackAction(AnalyticsConstants.VIDEO_FORWARD, mapBuildAnalyticsMap);
            showVideoCtas();
            _$_findCachedViewById(R.id.right_forward_background).setVisibility(0);
            ((TextView) _$_findCachedViewById(R.id.icon_video_forward)).setVisibility(0);
            ((TextView) _$_findCachedViewById(R.id.icon_right_forward)).setVisibility(0);
            _$_findCachedViewById(R.id.left_backward_background).setVisibility(8);
            ((TextView) _$_findCachedViewById(R.id.icon_left_backward)).setVisibility(8);
            ((TextView) _$_findCachedViewById(R.id.icon_video_backward)).setVisibility(8);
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
                videoMediaStreamPlayable.seek(videoMediaStreamPlayable2.getCurrentVideoPosition() + ((long) 10000));
            }
            Handler handler2 = this.handler;
            if (handler2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("handler");
                handler2 = null;
            }
            handler2.removeCallbacks(this.runnableHideRight);
            Handler handler3 = this.handler;
            if (handler3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("handler");
            } else {
                handler = handler3;
            }
            handler.postDelayed(this.runnableHideRight, VIDEO_BACKWARD_FORWARD_HIDE_COMPONENTS_TIME_MS);
            TextView textView = (TextView) _$_findCachedViewById(R.id.icon_right_forward);
            Intrinsics.checkNotNullExpressionValue(textView, "icon_right_forward");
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
        boolean z = currentVideoPosition + ((long) 10000) < videoMediaStreamPlayable3.getVideoDuration();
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
        return (mediaName == null || (lastPathSegment = Uri.parse(mediaName).getLastPathSegment()) == null) ? AnalyticsConstants.UNKNOWN : lastPathSegment;
    }

    private final String numberOfCTAsOnScreen() {
        boolean z = this.isPrimaryCTAShowing;
        if (z && this.isSecondaryCTAShowing) {
            return VIDEO_SECONDARY_CTA_ON_SCREEN;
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
            mapBuildAnalyticsMap.put(AnalyticsConstants.PAGE_DETAIL_NAME, str);
            getVideoPlayerDelegate().trackAction(AnalyticsConstants.VIDEO_PAUSE, mapBuildAnalyticsMap);
        }
    }

    private final boolean hasFlexSpace() {
        return _$_findCachedViewById(R.id.flex_space).getHeight() > 0;
    }

    private final void showFullScreenUIWithFlexSpace() {
        ExperienceInfo.Config configuration;
        VideoPlayer videoSection;
        RotationCue rotationCue;
        ExperienceRepository experienceRepository = getExperienceRepository();
        AnimUtils.setAlphaAnimation((CardView) _$_findCachedViewById(R.id.video_rotation_cue_container), (experienceRepository == null || (configuration = experienceRepository.getConfiguration()) == null || (videoSection = configuration.getVideoSection()) == null || (rotationCue = videoSection.getRotationCue()) == null) ? 0 : rotationCue.getTimeoutInMs());
    }

    private final void showFullScreenUIWithoutFlexSpace() {
        getWindow().getDecorView().setSystemUiVisibility(4098);
        Drawable background = _$_findCachedViewById(R.id.media_player_wrapper).getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable != null) {
            gradientDrawable.setCornerRadius(0.0f);
        }
    }

    private final void setupVideo() {
        String str = this.videoUrl;
        if (str != null) {
            boolean z = false;
            String str2 = null;
            if (!isValidUrl(str)) {
                getVideoPlayerDelegate().trackAction(AnalyticsConstants.VIDEO_ERROR, buildAnalyticsMap());
                String string = getString(R.string.video_full_screen_error_unavailable, new Object[]{VIDEO});
                Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.video…error_unavailable, VIDEO)");
                displayErrorMessage(string, false);
            } else {
                ((VideoDisneyView) _$_findCachedViewById(R.id.videoPlayerView)).setVisibility(0);
                VideoMediaStreamPlayable videoMediaStreamPlayable = this.videoMediaStreamPlayable;
                if (videoMediaStreamPlayable != null) {
                    if (videoMediaStreamPlayable == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                        videoMediaStreamPlayable = null;
                    }
                    videoMediaStreamPlayable.setVideoMediaStreamListener(this);
                    int i = this.fill ? 4 : 0;
                    VideoMediaStreamPlayable videoMediaStreamPlayable2 = this.videoMediaStreamPlayable;
                    if (videoMediaStreamPlayable2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                        videoMediaStreamPlayable2 = null;
                    }
                    videoMediaStreamPlayable2.initVideoWithConfig(new DisneyVideoPlayerConfig.Builder(str).resizeMode(i).build());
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
                        TextView textView = (TextView) _$_findCachedViewById(R.id.videoVolume);
                        Intrinsics.checkNotNullExpressionValue(textView, "videoVolume");
                        TextView textView2 = textView;
                        AccessibilityUtil accessibilityUtil2 = this.accessibilityUtil;
                        if (accessibilityUtil2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("accessibilityUtil");
                            accessibilityUtil2 = null;
                        }
                        updateViewMuteContentDescription(textView2, (accessibilityUtil2.isVoiceOverEnabled() || isUnmutedByDefault) ? false : true);
                        TextView textView3 = (TextView) _$_findCachedViewById(R.id.videoVolumeLandscape);
                        Intrinsics.checkNotNullExpressionValue(textView3, "videoVolumeLandscape");
                        TextView textView4 = textView3;
                        AccessibilityUtil accessibilityUtil3 = this.accessibilityUtil;
                        if (accessibilityUtil3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("accessibilityUtil");
                            accessibilityUtil3 = null;
                        }
                        if (!accessibilityUtil3.isVoiceOverEnabled() && !isUnmutedByDefault) {
                            z = true;
                        }
                        updateViewMuteContentDescription(textView4, z);
                    }
                    ((TextView) _$_findCachedViewById(R.id.videoPlayPause)).setText(getString(R.string.icon_video_media_player_pause_button));
                }
            }
            Map<String, String> mapBuildAnalyticsMap = buildAnalyticsMap();
            String str3 = this.mediaTitle;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaTitle");
            } else {
                str2 = str3;
            }
            mapBuildAnalyticsMap.put(AnalyticsConstants.PAGE_DETAIL_NAME, str2);
            mapBuildAnalyticsMap.put(AnalyticsConstants.VIDEO_DISCOVERY_SOURCE, this.analyticsDiscoverySource);
            mapBuildAnalyticsMap.put(AnalyticsConstants.VIDEO_SCREEN_VARIANT, this.analyticsScreenVariant);
            getVideoPlayerDelegate().trackAction(AnalyticsConstants.VIDEO_START, mapBuildAnalyticsMap);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setupImage() {
        ImageView.ScaleType scaleType;
        String str = this.imageUrl;
        if (str != null) {
            if (!isValidUrl(str)) {
                String string = getString(R.string.video_full_screen_error_unavailable, new Object[]{IMAGE});
                Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.video…error_unavailable, IMAGE)");
                displayErrorMessage(string, false);
                return;
            }
            displayLoadingState$default(this, false, 1, null);
            _$_findCachedViewById(R.id.image_view).setVisibility(0);
            LottieAnimationView lottieAnimationView_$_findCachedViewById = _$_findCachedViewById(R.id.image_view);
            if (this.fill) {
                scaleType = ImageView.ScaleType.CENTER_CROP;
            } else {
                scaleType = ImageView.ScaleType.CENTER_INSIDE;
            }
            lottieAnimationView_$_findCachedViewById.setScaleType(scaleType);
            if (StringsKt.endsWith(str, GIF_EXTENSION, true)) {
                Context context = (Context) this;
                LottieAnimationView lottieAnimationView_$_findCachedViewById2 = _$_findCachedViewById(R.id.image_view);
                Intrinsics.checkNotNullExpressionValue(lottieAnimationView_$_findCachedViewById2, "image_view");
                ImageType imageType = ImageType.GIF;
                Integer num = this.gifLoopCount;
                ImageUtils.loadImage$default(context, lottieAnimationView_$_findCachedViewById2, new ImageDefinition(str, imageType, null, null, null, null, null, null, null, num != null ? num.intValue() : -1, null, null, 3580, null), (Integer) null, (Drawable) null, (ImageCallback) this, false, 88, (Object) null);
                return;
            }
            LottieAnimationView lottieAnimationView_$_findCachedViewById3 = _$_findCachedViewById(R.id.image_view);
            Intrinsics.checkNotNullExpressionValue(lottieAnimationView_$_findCachedViewById3, "image_view");
            ImageUtils.loadImageAsync$default((Context) this, str, (ImageView) lottieAnimationView_$_findCachedViewById3, null, this, 8, null);
        }
    }

    private final String convertMillisToHhMmSs(long millis) {
        long j = millis / ((long) 1000);
        long hours = TimeUnit.SECONDS.toHours(j) - ((long) (((int) TimeUnit.SECONDS.toDays(j)) * 24));
        long j2 = 60;
        long minutes = TimeUnit.SECONDS.toMinutes(j) - (TimeUnit.SECONDS.toHours(j) * j2);
        long seconds = TimeUnit.SECONDS.toSeconds(j) - (TimeUnit.SECONDS.toMinutes(j) * j2);
        if (hours > 0) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(hours), Long.valueOf(minutes), Long.valueOf(seconds)}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
            return str;
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str2 = String.format("%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(minutes), Long.valueOf(seconds)}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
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
        CardView cardView_$_findCachedViewById = _$_findCachedViewById(R.id.video_rotation_cue_container);
        Context context = (Context) this;
        ExperienceInfo.Config configuration = getExperienceRepository().getConfiguration();
        String textColor = null;
        cardView_$_findCachedViewById.setCardBackgroundColor(ViewUtil.computeEffectiveColor(context, (configuration == null || (videoSection3 = configuration.getVideoSection()) == null || (rotationCue3 = videoSection3.getRotationCue()) == null) ? null : rotationCue3.getBackgroundColor(), R.color.video_full_screen_default_background_color));
        ((TextView) _$_findCachedViewById(R.id.video_rotation_cue_container).findViewById(R.id.video_pop_up_image)).setText(IconUtilKt.toIcon$default(rotationCueIcon, null, 1, null));
        ((TextView) _$_findCachedViewById(R.id.video_rotation_cue_container).findViewById(R.id.video_pop_up_message)).setText(getVideoCueTextByOrientation());
        TextView textView = (TextView) _$_findCachedViewById(R.id.video_rotation_cue_container).findViewById(R.id.video_pop_up_message);
        ExperienceInfo.Config configuration2 = getExperienceRepository().getConfiguration();
        if (configuration2 != null && (videoSection2 = configuration2.getVideoSection()) != null && (rotationCue2 = videoSection2.getRotationCue()) != null) {
            textColor = rotationCue2.getTextColor();
        }
        textView.setTextColor(ViewUtil.computeEffectiveColor(context, textColor, R.color.video_full_screen_default_text_color));
        View view = (CardView) _$_findCachedViewById(R.id.video_rotation_cue_container);
        ExperienceInfo.Config configuration3 = getExperienceRepository().getConfiguration();
        AnimUtils.setAlphaAnimation(view, (configuration3 == null || (videoSection = configuration3.getVideoSection()) == null || (rotationCue = videoSection.getRotationCue()) == null) ? 0 : rotationCue.getTimeoutInMs());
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
        ((TextView) _$_findCachedViewById(R.id.closedCaptionButton)).setAlpha(1.0f);
        ((TextView) _$_findCachedViewById(R.id.closedCaptionButton)).setVisibility(0);
    }

    private final void hidePortraitClosedCaptionButton() {
        ((TextView) _$_findCachedViewById(R.id.closedCaptionButton)).setAlpha(0.0f);
        ((TextView) _$_findCachedViewById(R.id.closedCaptionButton)).setVisibility(8);
    }

    private final void showLandscapeClosedCaptionButton() {
        ((TextView) _$_findCachedViewById(R.id.closedCaptionLandscapeButton)).setAlpha(1.0f);
        ((TextView) _$_findCachedViewById(R.id.closedCaptionLandscapeButton)).setVisibility(0);
    }

    private final void hideLandscapeClosedCaptionButton() {
        ((TextView) _$_findCachedViewById(R.id.closedCaptionLandscapeButton)).setAlpha(0.0f);
        ((TextView) _$_findCachedViewById(R.id.closedCaptionLandscapeButton)).setVisibility(8);
    }

    public final CTA toPrimaryCTA(CtaDTO ctaDTO, String str, String str2) {
        Intrinsics.checkNotNullParameter(ctaDTO, "<this>");
        Intrinsics.checkNotNullParameter(str, "ctaText");
        Intrinsics.checkNotNullParameter(str2, "ctaDeepLinkUrl");
        ColorsDTO defaultColors = ctaDTO.getDefaultColors();
        ColorsDTO filledColors = ctaDTO.getFilledColors();
        ColorsDTO defaultColors2 = ctaDTO.getDefaultColors();
        Text text = new Text(str, null, null, null, null, null, 62, null);
        Action.DeepLink deepLink = new Action.DeepLink(str2, null, null, 6, null);
        String textColor = defaultColors != null ? defaultColors.getTextColor() : null;
        String backgroundColor = defaultColors != null ? defaultColors.getBackgroundColor() : null;
        String borderColor = defaultColors != null ? defaultColors.getBorderColor() : null;
        String textColor2 = filledColors != null ? filledColors.getTextColor() : null;
        String backgroundColor2 = filledColors != null ? filledColors.getBackgroundColor() : null;
        String borderColor2 = filledColors != null ? filledColors.getBorderColor() : null;
        String textColor3 = defaultColors2 != null ? defaultColors2.getTextColor() : null;
        String backgroundColor3 = defaultColors2 != null ? defaultColors2.getBackgroundColor() : null;
        String borderColor3 = defaultColors2 != null ? defaultColors2.getBorderColor() : null;
        Boolean boolIsEnabled = ctaDTO.isEnabled();
        return new CTA(text, deepLink, null, null, null, boolIsEnabled != null ? boolIsEnabled.booleanValue() : true, textColor, backgroundColor, borderColor, textColor2, backgroundColor2, borderColor2, textColor3, backgroundColor3, borderColor3, null, null, 98332, null);
    }

    public final CTA toCTA(CtaDTO ctaDTO) {
        Intrinsics.checkNotNullParameter(ctaDTO, "<this>");
        ColorsDTO defaultColors = ctaDTO.getDefaultColors();
        ColorsDTO filledColors = ctaDTO.getFilledColors();
        ColorsDTO defaultColors2 = ctaDTO.getDefaultColors();
        String title = ctaDTO.getTitle();
        if (title == null) {
            title = "";
        }
        Text text = new Text(title, null, null, null, null, null, 62, null);
        Action.DeepLink deepLink = new Action.DeepLink("", null, null, 6, null);
        String textColor = defaultColors != null ? defaultColors.getTextColor() : null;
        String backgroundColor = defaultColors != null ? defaultColors.getBackgroundColor() : null;
        String borderColor = defaultColors != null ? defaultColors.getBorderColor() : null;
        String textColor2 = filledColors != null ? filledColors.getTextColor() : null;
        String backgroundColor2 = filledColors != null ? filledColors.getBackgroundColor() : null;
        String borderColor2 = filledColors != null ? filledColors.getBorderColor() : null;
        String textColor3 = defaultColors2 != null ? defaultColors2.getTextColor() : null;
        String backgroundColor3 = defaultColors2 != null ? defaultColors2.getBackgroundColor() : null;
        String borderColor3 = defaultColors2 != null ? defaultColors2.getBorderColor() : null;
        Boolean boolIsEnabled = ctaDTO.isEnabled();
        return new CTA(text, deepLink, null, null, null, boolIsEnabled != null ? boolIsEnabled.booleanValue() : true, textColor, backgroundColor, borderColor, textColor2, backgroundColor2, borderColor2, textColor3, backgroundColor3, borderColor3, null, null, 98332, null);
    }
}
