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
import android.os.Build;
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
import androidx.core.view.d0;
import androidx.core.view.f1;
import androidx.core.view.l1;
import androidx.core.view.n1;
import androidx.core.view.r0;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.commons.deeplink.q0;
import com.disney.wdpro.facility.flex.ColorsDTO;
import com.disney.wdpro.facility.flex.CtaDTO;
import com.disney.wdpro.facility.flex.f0;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.facility.model.RotationCue;
import com.disney.wdpro.facility.model.TheaterMode;
import com.disney.wdpro.facility.model.VideoPlayer;
import com.disney.wdpro.facility.model.VideoProgressBar;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.views.HyperionButton;
import com.disney.wdpro.support.widget.video.VideoDisneyView;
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
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0088\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010%\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b1\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 \u0091\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0004\u0092\u0002\u0093\u0002B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u0006J\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0014\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0018\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0015J\u0019\u0010\u001b\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ/\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010(\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020 H\u0002¢\u0006\u0004\b(\u0010%J\u000f\u0010)\u001a\u00020\u0007H\u0002¢\u0006\u0004\b)\u0010\u0006J\u000f\u0010*\u001a\u00020\u0007H\u0002¢\u0006\u0004\b*\u0010\u0006J\u001b\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0+H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0007H\u0002¢\u0006\u0004\b.\u0010\u0006J\u001f\u00101\u001a\u00020\u00072\u0006\u0010/\u001a\u00020\n2\u0006\u00100\u001a\u00020 H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0007H\u0002¢\u0006\u0004\b3\u0010\u0006J\u0019\u00105\u001a\u00020\u00072\b\b\u0002\u00104\u001a\u00020 H\u0002¢\u0006\u0004\b5\u0010#J\u000f\u00106\u001a\u00020\u0007H\u0002¢\u0006\u0004\b6\u0010\u0006J\u000f\u00107\u001a\u00020\u0007H\u0002¢\u0006\u0004\b7\u0010\u0006J\u0017\u00109\u001a\u00020 2\u0006\u00108\u001a\u00020\nH\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020\u00072\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0007H\u0002¢\u0006\u0004\b?\u0010\u0006J\u0019\u0010A\u001a\u00020\u00072\b\b\u0002\u0010@\u001a\u00020 H\u0002¢\u0006\u0004\bA\u0010#J\u0017\u0010B\u001a\u00020\u00072\u0006\u0010@\u001a\u00020 H\u0002¢\u0006\u0004\bB\u0010#J\u0017\u0010E\u001a\u00020\u00072\u0006\u0010D\u001a\u00020CH\u0002¢\u0006\u0004\bE\u0010FJ\u001f\u0010I\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010H\u001a\u00020GH\u0002¢\u0006\u0004\bI\u0010JJ'\u0010M\u001a\u00020\u00072\u0006\u0010K\u001a\u00020\u000e2\u0006\u0010H\u001a\u00020G2\u0006\u0010L\u001a\u00020GH\u0002¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020 H\u0002¢\u0006\u0004\bO\u0010PJ\u0017\u0010R\u001a\u00020\u00072\u0006\u0010Q\u001a\u00020 H\u0002¢\u0006\u0004\bR\u0010#J\u000f\u0010S\u001a\u00020 H\u0002¢\u0006\u0004\bS\u0010PJ\u000f\u0010T\u001a\u00020 H\u0002¢\u0006\u0004\bT\u0010PJ\u000f\u0010U\u001a\u00020 H\u0002¢\u0006\u0004\bU\u0010PJ\u000f\u0010V\u001a\u00020\u0007H\u0002¢\u0006\u0004\bV\u0010\u0006J\u000f\u0010W\u001a\u00020\u0007H\u0002¢\u0006\u0004\bW\u0010\u0006J/\u0010\\\u001a\u00020\u00072\u0006\u0010X\u001a\u00020\u000e2\u0006\u0010Y\u001a\u00020\u000e2\u0006\u0010Z\u001a\u00020\u000e2\u0006\u0010[\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\\\u0010]J\u000f\u0010^\u001a\u00020\u0007H\u0002¢\u0006\u0004\b^\u0010\u0006J\u000f\u0010_\u001a\u00020\u0007H\u0002¢\u0006\u0004\b_\u0010\u0006J\u000f\u0010`\u001a\u00020\u0007H\u0002¢\u0006\u0004\b`\u0010\u0006J\u000f\u0010a\u001a\u00020 H\u0002¢\u0006\u0004\ba\u0010PJ\u0019\u0010c\u001a\u00020\n2\b\u0010b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bc\u0010dJ\u000f\u0010e\u001a\u00020\nH\u0002¢\u0006\u0004\be\u0010\fJ\u000f\u0010f\u001a\u00020\u0007H\u0002¢\u0006\u0004\bf\u0010\u0006J\u000f\u0010g\u001a\u00020 H\u0002¢\u0006\u0004\bg\u0010PJ\u000f\u0010h\u001a\u00020\u0007H\u0002¢\u0006\u0004\bh\u0010\u0006J\u000f\u0010i\u001a\u00020\u0007H\u0002¢\u0006\u0004\bi\u0010\u0006J\u000f\u0010j\u001a\u00020\u0007H\u0003¢\u0006\u0004\bj\u0010\u0006J\u000f\u0010k\u001a\u00020\u0007H\u0002¢\u0006\u0004\bk\u0010\u0006J\u0017\u0010m\u001a\u00020\n2\u0006\u0010l\u001a\u00020GH\u0002¢\u0006\u0004\bm\u0010nJ\u0017\u0010p\u001a\u00020\u00072\u0006\u0010o\u001a\u00020\nH\u0002¢\u0006\u0004\bp\u0010qJ\u000f\u0010r\u001a\u00020\u0007H\u0002¢\u0006\u0004\br\u0010\u0006J\u000f\u0010s\u001a\u00020 H\u0002¢\u0006\u0004\bs\u0010PJ\u000f\u0010t\u001a\u00020\u0007H\u0002¢\u0006\u0004\bt\u0010\u0006J\u000f\u0010u\u001a\u00020\u0007H\u0002¢\u0006\u0004\bu\u0010\u0006J\u000f\u0010v\u001a\u00020\u0007H\u0002¢\u0006\u0004\bv\u0010\u0006J\u000f\u0010w\u001a\u00020\u0007H\u0002¢\u0006\u0004\bw\u0010\u0006J\u000f\u0010x\u001a\u00020\u0007H\u0002¢\u0006\u0004\bx\u0010\u0006J\u0019\u0010{\u001a\u00020\u00072\b\u0010z\u001a\u0004\u0018\u00010yH\u0014¢\u0006\u0004\b{\u0010|J\u0018\u0010\u007f\u001a\u00020\u00072\u0006\u0010~\u001a\u00020}H\u0016¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0011\u0010\u0081\u0001\u001a\u00020\u0007H\u0014¢\u0006\u0005\b\u0081\u0001\u0010\u0006J\u0011\u0010\u0082\u0001\u001a\u00020\u0007H\u0014¢\u0006\u0005\b\u0082\u0001\u0010\u0006J\u0011\u0010\u0083\u0001\u001a\u00020\u0007H\u0014¢\u0006\u0005\b\u0083\u0001\u0010\u0006J\u0011\u0010\u0084\u0001\u001a\u00020\u0007H\u0014¢\u0006\u0005\b\u0084\u0001\u0010\u0006J\u0011\u0010\u0085\u0001\u001a\u00020\u0007H\u0014¢\u0006\u0005\b\u0085\u0001\u0010\u0006J\u0011\u0010\u0086\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b\u0086\u0001\u0010\u0006J\u0011\u0010\u0087\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b\u0087\u0001\u0010\u0006J\u0011\u0010\u0088\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b\u0088\u0001\u0010\u0006J\u0011\u0010\u0089\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b\u0089\u0001\u0010\u0006J\u001a\u0010\u008b\u0001\u001a\u00020\u00072\u0007\u0010\u008a\u0001\u001a\u00020;H\u0014¢\u0006\u0005\b\u008b\u0001\u0010>J\u0011\u0010\u008c\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b\u008c\u0001\u0010\u0006J\u0011\u0010\u008d\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b\u008d\u0001\u0010\u0006J\u001b\u0010\u008f\u0001\u001a\u00020\u00072\u0007\u0010\u008e\u0001\u001a\u00020GH\u0016¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u0011\u0010\u0091\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b\u0091\u0001\u0010\u0006J\u001a\u0010\u0093\u0001\u001a\u00020\u00072\u0007\u0010\u0092\u0001\u001a\u00020 H\u0016¢\u0006\u0005\b\u0093\u0001\u0010#J\u001a\u0010\u0095\u0001\u001a\u00020\u00072\u0007\u0010\u0094\u0001\u001a\u00020 H\u0016¢\u0006\u0005\b\u0095\u0001\u0010#J\u0011\u0010\u0096\u0001\u001a\u00020 H\u0016¢\u0006\u0005\b\u0096\u0001\u0010PJ\u0011\u0010\u0097\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b\u0097\u0001\u0010\u0006J'\u0010\u009b\u0001\u001a\u00020 2\u0007\u0010\u0098\u0001\u001a\u00020C2\n\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0099\u0001H\u0016¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u0011\u0010\u009d\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b\u009d\u0001\u0010\u0006J%\u0010¡\u0001\u001a\u00020\u00072\u0011\u0010 \u0001\u001a\f\u0018\u00010\u009e\u0001j\u0005\u0018\u0001`\u009f\u0001H\u0016¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u0011\u0010£\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b£\u0001\u0010\u0006J\u0011\u0010¤\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b¤\u0001\u0010\u0006J\u0011\u0010¥\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b¥\u0001\u0010\u0006J&\u0010¨\u0001\u001a\u00030§\u0001*\u00030¦\u00012\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u0016\u0010ª\u0001\u001a\u00030§\u0001*\u00030¦\u0001¢\u0006\u0006\bª\u0001\u0010«\u0001R*\u0010\u00ad\u0001\u001a\u00030¬\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u00ad\u0001\u0010®\u0001\u001a\u0006\b¯\u0001\u0010°\u0001\"\u0006\b±\u0001\u0010²\u0001R*\u0010´\u0001\u001a\u00030³\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b´\u0001\u0010µ\u0001\u001a\u0006\b¶\u0001\u0010·\u0001\"\u0006\b¸\u0001\u0010¹\u0001R*\u0010»\u0001\u001a\u00030º\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b»\u0001\u0010¼\u0001\u001a\u0006\b½\u0001\u0010¾\u0001\"\u0006\b¿\u0001\u0010À\u0001R*\u0010Â\u0001\u001a\u00030Á\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÂ\u0001\u0010Ã\u0001\u001a\u0006\bÄ\u0001\u0010Å\u0001\"\u0006\bÆ\u0001\u0010Ç\u0001R\u001a\u0010É\u0001\u001a\u00030È\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÉ\u0001\u0010Ê\u0001R\u001a\u0010Ì\u0001\u001a\u00030Ë\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÌ\u0001\u0010Í\u0001R\u0019\u0010Î\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010Ï\u0001R\u0019\u0010Ð\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010Ï\u0001R\u001b\u0010Ñ\u0001\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010Ò\u0001R\u001b\u0010Ó\u0001\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010Ò\u0001R\u001b\u0010Ô\u0001\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÔ\u0001\u0010Õ\u0001R\u0019\u0010Ö\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010Ï\u0001R\u0019\u0010×\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b×\u0001\u0010Ï\u0001R\u001a\u0010Ù\u0001\u001a\u00030Ø\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÙ\u0001\u0010Ú\u0001R\u0019\u0010Û\u0001\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0001\u0010Ü\u0001R\u001a\u0010Þ\u0001\u001a\u00030Ý\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÞ\u0001\u0010ß\u0001R\u001a\u0010á\u0001\u001a\u00030à\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bá\u0001\u0010â\u0001R\u001a\u0010ä\u0001\u001a\u00030ã\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bä\u0001\u0010å\u0001R\u0019\u0010æ\u0001\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bæ\u0001\u0010Ò\u0001R\u0019\u0010ç\u0001\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bç\u0001\u0010Ò\u0001R\u0019\u0010è\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bè\u0001\u0010Ï\u0001R\u0019\u0010é\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bé\u0001\u0010Ï\u0001R\u0019\u0010ê\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bê\u0001\u0010Ï\u0001R\u0019\u0010ë\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bë\u0001\u0010Ï\u0001R\u0019\u0010ì\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0001\u0010Ï\u0001R\u0019\u0010í\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bí\u0001\u0010Ï\u0001R\u0019\u0010î\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bî\u0001\u0010Ï\u0001R\u0019\u0010ï\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bï\u0001\u0010Ï\u0001R\u0019\u0010ð\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bð\u0001\u0010Ò\u0001R\u0019\u0010ñ\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bñ\u0001\u0010Ò\u0001R\u0019\u0010ò\u0001\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bò\u0001\u0010Ü\u0001R\u0019\u0010ó\u0001\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bó\u0001\u0010Ò\u0001R\u0019\u0010ô\u0001\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bô\u0001\u0010Ò\u0001R\u0019\u0010õ\u0001\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bõ\u0001\u0010Ò\u0001R\u0019\u0010ö\u0001\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bö\u0001\u0010Ò\u0001R\u0018\u0010ø\u0001\u001a\u00030÷\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bø\u0001\u0010ù\u0001R\u0018\u0010ú\u0001\u001a\u00030÷\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bú\u0001\u0010ù\u0001R\u001c\u0010û\u0001\u001a\u0005\u0018\u00010÷\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bû\u0001\u0010ù\u0001R\u001c\u0010ü\u0001\u001a\u0005\u0018\u00010÷\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bü\u0001\u0010ù\u0001R\u001c\u0010ý\u0001\u001a\u0005\u0018\u00010÷\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bý\u0001\u0010ù\u0001R\u001c\u0010ÿ\u0001\u001a\u0005\u0018\u00010þ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÿ\u0001\u0010\u0080\u0002R\u001c\u0010\u0081\u0002\u001a\u0005\u0018\u00010þ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0002\u0010\u0080\u0002R\u001c\u0010\u0083\u0002\u001a\u0005\u0018\u00010\u0082\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0002\u0010\u0084\u0002R\u0019\u0010\u0085\u0002\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0002\u0010Ï\u0001R\u001c\u0010\u0087\u0002\u001a\u0005\u0018\u00010\u0086\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0002\u0010\u0088\u0002R\u0016\u0010\u008a\u0002\u001a\u00020 8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0089\u0002\u0010PR\u0016\u0010\u008c\u0002\u001a\u00020 8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u008b\u0002\u0010PR$\u0010\u0090\u0002\u001a\t\u0012\u0004\u0012\u00020\u000e0\u008d\u0002*\u0004\u0018\u00010\u000e8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u008e\u0002\u0010\u008f\u0002¨\u0006\u0094\u0002"}, d2 = {"Lcom/disney/wdpro/support/video/w;", "Lcom/disney/wdpro/commons/d;", "Lcom/disney/wdpro/support/widget/video/l;", "Lcom/disney/wdpro/support/util/q;", "Lcom/disney/wdpro/support/widget/video/e;", "<init>", "()V", w.EMPTY_STRING, "l3", "p3", w.EMPTY_STRING, "g2", "()Ljava/lang/String;", "o2", "Landroid/view/View;", "view", "n2", "(Landroid/view/View;)V", "ctaDeepLinkUrl", "ctaText", "P2", "(Ljava/lang/String;Ljava/lang/String;)V", "additionalCtaText", "additionalCtaDeepLinkUrl", "Q2", "Lcom/disney/wdpro/support/video/b;", "pushContent", "O2", "(Lcom/disney/wdpro/support/video/b;)V", "action", "n3", "(Landroid/view/View;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", w.EMPTY_STRING, "isPlaying", "r3", "(Z)V", "y3", "(Landroid/view/View;Z)V", "muteView", "isMuted", "x3", "S1", "initPlayer", w.EMPTY_STRING, "Q1", "()Ljava/util/Map;", "K2", "text", "displayRetryButton", "V1", "(Ljava/lang/String;Z)V", "j2", "isDisableTapControls", "W1", "Y1", "U1", "url", "u2", "(Ljava/lang/String;)Z", "Landroid/content/Intent;", "sourceIntent", "J2", "(Landroid/content/Intent;)V", "d3", "withSwipe", "Z1", "N2", w.EMPTY_STRING, "newVolume", "R1", "(I)V", w.EMPTY_STRING, "currentTime", "S2", "(Landroid/view/View;J)V", "videoViewTime", "remainingTime", "R2", "(Landroid/view/View;JJ)V", "r2", "()Z", "show", "m3", "W2", "V2", "q2", "s3", "g3", "videoProgressCtasView", "videoViewCtas", "closeVideoCta", "videoViewLandscapeCtas", "m2", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;)V", "L2", "i3", "h3", "t2", "mediaName", "b2", "(Ljava/lang/String;)Ljava/lang/String;", "w2", "I2", "i2", "X2", "Y2", "U2", "T2", "millis", "T1", "(J)Ljava/lang/String;", "rotationCueIcon", "c3", "(Ljava/lang/String;)V", "a3", "s2", "b3", "l2", "Z2", "k2", "q3", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onStart", "onResume", "onPause", "onStop", "onDestroy", "onVideoStateBuffering", "onVideoStateIdle", "onVideoStateEnded", "onPlaybackError", "intent", "onNewIntent", "onVideoStateStarted", "onVideoStateReady", "durationInMs", "onTimelineChanged", "(J)V", "onSeekProcessed", "isLoading", "onLoadingChanged", "hasFocus", "onWindowFocusChanged", "displayNetworkErrorBanners", "onBackPressed", "keyCode", "Landroid/view/KeyEvent;", "event", "onKeyDown", "(ILandroid/view/KeyEvent;)Z", "onSuccess", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "onError", "(Ljava/lang/Exception;)V", "D0", "D", "P", "Lcom/disney/wdpro/facility/flex/CtaDTO;", "Lcom/disney/wdpro/support/dashboard/CTA;", "k3", "(Lcom/disney/wdpro/facility/flex/CtaDTO;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/support/dashboard/CTA;", "j3", "(Lcom/disney/wdpro/facility/flex/CtaDTO;)Lcom/disney/wdpro/support/dashboard/CTA;", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "Lcom/disney/wdpro/commons/monitor/v;", "f2", "()Lcom/disney/wdpro/commons/monitor/v;", "setReachabilityMonitor", "(Lcom/disney/wdpro/commons/monitor/v;)V", "Lcom/disney/wdpro/support/video/a0;", "videoPlayerDelegate", "Lcom/disney/wdpro/support/video/a0;", "h2", "()Lcom/disney/wdpro/support/video/a0;", "setVideoPlayerDelegate", "(Lcom/disney/wdpro/support/video/a0;)V", "Loo/j;", "experienceRepository", "Loo/j;", "c2", "()Loo/j;", "setExperienceRepository", "(Loo/j;)V", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "Lcom/disney/wdpro/commons/utils/l;", "getGlueTextUtil", "()Lcom/disney/wdpro/commons/utils/l;", "setGlueTextUtil", "(Lcom/disney/wdpro/commons/utils/l;)V", "Lp80/a;", "binding", "Lp80/a;", "Lcom/disney/wdpro/support/util/b;", "accessibilityUtil", "Lcom/disney/wdpro/support/util/b;", "accessibilityFirstPlay", "Z", "isVideoOnBackground", "videoUrl", "Ljava/lang/String;", "imageUrl", "gifLoopCount", "Ljava/lang/Integer;", "fill", "enableCapture", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "videoLastKnownPosition", "J", "Lcom/disney/wdpro/support/widget/video/m;", "videoMediaStreamPlayable", "Lcom/disney/wdpro/support/widget/video/m;", "Landroid/media/AudioManager;", "audioManager", "Landroid/media/AudioManager;", "Lcom/disney/wdpro/support/video/w$b;", "displayConfig", "Lcom/disney/wdpro/support/video/w$b;", "mediaTitle", "refTitle", "isVideoBackward", "isVideoForward", "hasVideoMaxProgress", "isPrimaryCTAShowing", "isSecondaryCTAShowing", "isPrimaryLandscapeCTAShowing", "isSecondaryLandscapeCTAShowing", "isVideoMuted", "analyticsDiscoverySource", "analyticsScreenVariant", "videoDurationInSecs", "ctaVideoText", "ctaVideoDeepLinkUrl", "additionalVideoCtaText", "additionalVideoCtaDeepLinkUrl", "Ljava/lang/Runnable;", "updateProgressAction", "Ljava/lang/Runnable;", "seekProcessedAction", "hideAction", "runnableHideLeft", "runnableHideRight", "Lcom/disney/wdpro/support/widget/video/b;", "leftAreaTouchDelegate", "Lcom/disney/wdpro/support/widget/video/b;", "rightAreaTouchDelegate", "Lcom/disney/wdpro/support/widget/video/j;", "swipeToCloseHelper", "Lcom/disney/wdpro/support/widget/video/j;", "videoHasEnded", "Landroid/database/ContentObserver;", "volumeContentObserver", "Landroid/database/ContentObserver;", "v2", "isVideoPlaying", "d2", "hasVideoFinished", "Lpo0/i;", "e2", "(Landroid/view/View;)Lpo0/i;", "onClickEvents", "Companion", "a", "b", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoPlayerActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoPlayerActivity.kt\ncom/disney/wdpro/support/video/VideoPlayerActivity\n+ 2 ColorDrawable.kt\nandroidx/core/graphics/drawable/ColorDrawableKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,1995:1\n27#2:1996\n1#3:1997\n37#4,2:1998\n*S KotlinDebug\n*F\n+ 1 VideoPlayerActivity.kt\ncom/disney/wdpro/support/video/VideoPlayerActivity\n*L\n343#1:1996\n1631#1:1998,2\n*E\n"})
public class w extends com.disney.wdpro.commons.d implements com.disney.wdpro.support.widget.video.l, com.disney.wdpro.facility.flex.q, com.disney.wdpro.support.widget.video.e {

    @NotNull
    private static final String CAMPAIGN_CODE_KEY = "campaignCode";
    private static final boolean DEFAULT_CAPTURE_STATUS = false;

    @NotNull
    private static final String DESCRIPTION_KEY = "descriptionKey";

    @NotNull
    private static final String EMPTY_STRING = "";

    @NotNull
    private static final String ENABLE_CAPTURE_BY_DEFAULT_KEY = "enableCaptureKey";

    @NotNull
    private static final String FILL_KEY = "fillKey";

    @NotNull
    private static final String GIF_EXTENSION = "gif";

    @NotNull
    private static final String GIF_LOOP_COUNT_KEY = "gifLoopCountKey";

    @NotNull
    private static final String HIDE_INFO_WINDOW_DELAY_KEY = "hideInfoWindowDelayKey";

    @NotNull
    private static final String IMAGE = "Image";

    @NotNull
    private static final String IMAGE_URL_KEY = "imageUrlKey";

    @NotNull
    private static final String MEDIA = "Media";
    private static final long NUM_OF_MS_IN_A_SEC = 1000;

    @NotNull
    private static final String PREF_VIDEO_HUB_VIDEO_SOURCE = "hubvideosource";

    @NotNull
    private static final String PRIMARY_ACTION_TEXT_KEY = "primaryActionTextKey";

    @NotNull
    private static final String PRIMARY_ACTION_URL_KEY = "primaryActionUrlKey";
    private static final long PROCESS_TAP_DELAY_IN_MS = 500;
    private static final int PROGRESS_BAR_DP_10 = 10;
    private static final int PROGRESS_BAR_DP_40 = 40;

    @NotNull
    private static final String SECONDARY_ACTION_TEXT_KEY = "secondaryActionTextKey";

    @NotNull
    private static final String SECONDARY_ACTION_URL_KEY = "secondaryActionUrlKey";

    @NotNull
    private static final String TITLE_KEY = "titleKey";

    @NotNull
    private static final String URL_KEY = "videoUrlKey";

    @NotNull
    private static final String VIDEO = "Video";
    private static final long VIDEO_ALPHA_CTA_IN_MS = 3000;
    private static final long VIDEO_BACKWARD_FORWARD_HIDE_COMPONENTS_TIME_MS = 3500;
    private static final int VIDEO_BACKWARD_FORWARD_TIME_MS = 10000;

    @NotNull
    private static final String VIDEO_CONTENT_HUB_SOURCE = "Content Hub";

    @NotNull
    private static final String VIDEO_DASHBOARD_SOURCE = "Homescreen";

    @NotNull
    private static final String VIDEO_LANDSCAPE = "Landscape";
    private static final int VIDEO_MAX_PROGRESS = 75;

    @NotNull
    private static final String VIDEO_PAUSE = "VideoPause";

    @NotNull
    private static final String VIDEO_PLAY = "VideoPlay";

    @NotNull
    private static final String VIDEO_PORTRAIT = "Portrait";

    @NotNull
    private static final String VIDEO_PRIMARY_CTA_ON_SCREEN = "1";

    @NotNull
    private static final String VIDEO_PUSH = "Push";

    @NotNull
    private static final String VIDEO_SECONDARY_CTA_ON_SCREEN = "2";
    private static final long VOLUME_BAR_FADE_IN_ANIMATION_DURATION_MS = 300;
    private static final long VOLUME_BAR_FADE_OUT_ANIMATION_DURATION_MS = 1000;

    @NotNull
    private static final String VOLUME_UNMUTED_BY_DEFAULT_KEY = "volumeUnmutedByDefaultKey";

    @NotNull
    private static final String ZERO = "0";

    @Nullable
    private static m4.e defaultInsets;
    private static boolean isUnmutedByDefault;
    private com.disney.wdpro.facility.flex.b accessibilityUtil;
    private String additionalVideoCtaDeepLinkUrl;
    private String additionalVideoCtaText;
    private AudioManager audioManager;
    private p80.a binding;
    private String ctaVideoDeepLinkUrl;
    private String ctaVideoText;
    private boolean enableCapture;

    @Inject
    public oo.j experienceRepository;
    private boolean fill;

    @Nullable
    private Integer gifLoopCount;

    @Inject
    public com.disney.wdpro.commons.utils.l glueTextUtil;
    private Handler handler;
    private boolean hasVideoMaxProgress;

    @Nullable
    private Runnable hideAction;

    @Nullable
    private String imageUrl;
    private boolean isPrimaryCTAShowing;
    private boolean isPrimaryLandscapeCTAShowing;
    private boolean isSecondaryCTAShowing;
    private boolean isSecondaryLandscapeCTAShowing;
    private boolean isVideoBackward;
    private boolean isVideoForward;
    private boolean isVideoMuted;
    private boolean isVideoOnBackground;

    @Nullable
    private com.disney.wdpro.support.widget.video.b leftAreaTouchDelegate;
    private String mediaTitle;

    @Inject
    public com.disney.wdpro.commons.monitor.v reachabilityMonitor;
    private String refTitle;

    @Nullable
    private com.disney.wdpro.support.widget.video.b rightAreaTouchDelegate;

    @Nullable
    private Runnable runnableHideLeft;

    @Nullable
    private Runnable runnableHideRight;

    @Nullable
    private com.disney.wdpro.support.widget.video.j swipeToCloseHelper;
    private long videoDurationInSecs;
    private boolean videoHasEnded;
    private com.disney.wdpro.support.widget.video.m videoMediaStreamPlayable;

    @Inject
    public a0 videoPlayerDelegate;

    @Nullable
    private String videoUrl;

    @Nullable
    private ContentObserver volumeContentObserver;
    public static final int $stable = 8;
    private boolean accessibilityFirstPlay = true;
    private long videoLastKnownPosition = -9223372036854775807L;

    @NotNull
    private b displayConfig = b.VIDEO;

    @NotNull
    private String analyticsDiscoverySource = EMPTY_STRING;

    @NotNull
    private String analyticsScreenVariant = EMPTY_STRING;

    @NotNull
    private final Runnable updateProgressAction = new Runnable() { // from class: com.disney.wdpro.support.video.d
        @Override // java.lang.Runnable
        public final void run() {
            w.w3(this.a);
        }
    };

    @NotNull
    private final Runnable seekProcessedAction = new Runnable() { // from class: com.disney.wdpro.support.video.e
        @Override // java.lang.Runnable
        public final void run() {
            w.M2(this.a);
        }
    };

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/support/video/w$b;", w.EMPTY_STRING, "<init>", "(Ljava/lang/String;I)V", "VIDEO", "IMAGE", "UNKNOWN", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum b {
        VIDEO,
        IMAGE,
        UNKNOWN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.IMAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/support/video/w$d", "Lj4/e;", "Lj4/d;", "animation", w.EMPTY_STRING, "onAnimationEnd", "(Lj4/d;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends j4.e {
        final /* synthetic */ View $closeVideoCta;

        d(View view) {
            this.$closeVideoCta = view;
        }

        public void onAnimationEnd(j4.d animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            this.$closeVideoCta.setVisibility(8);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/support/video/w$e", "Lj4/e;", "Lj4/d;", "animation", w.EMPTY_STRING, "onAnimationEnd", "(Lj4/d;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e extends j4.e {
        final /* synthetic */ View $videoViewCtas;

        e(View view) {
            this.$videoViewCtas = view;
        }

        public void onAnimationEnd(j4.d animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            this.$videoViewCtas.setVisibility(8);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/support/video/w$f", "Lj4/e;", "Lj4/d;", "animation", w.EMPTY_STRING, "onAnimationEnd", "(Lj4/d;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class f extends j4.e {
        final /* synthetic */ View $videoViewLandscapeCtas;

        f(View view) {
            this.$videoViewLandscapeCtas = view;
        }

        public void onAnimationEnd(j4.d animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            this.$videoViewLandscapeCtas.setVisibility(8);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/support/video/w$g", "Lj4/e;", "Lj4/d;", "animation", w.EMPTY_STRING, "onAnimationEnd", "(Lj4/d;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class g extends j4.e {
        final /* synthetic */ View $videoProgressCtasView;

        g(View view) {
            this.$videoProgressCtasView = view;
        }

        public void onAnimationEnd(j4.d animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            this.$videoProgressCtasView.setVisibility(8);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Loo0/v;", "Landroid/view/View;", w.EMPTY_STRING, "<anonymous>", "(Loo0/v;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.support.video.VideoPlayerActivity$onClickEvents$1", f = "VideoPlayerActivity.kt", i = {0, 0}, l = {534}, m = "invokeSuspend", n = {"$this$callbackFlow", "onClickListener"}, s = {"L$0", "L$1"}, v = 1)
    static final class h extends SuspendLambda implements Function2<oo0.v<? super View>, Continuation<? super Unit>, Object> {
        final /* synthetic */ View $this_onClickEvents;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(View view, Continuation<? super h> continuation) {
            super(2, continuation);
            this.$this_onClickEvents = view;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(oo0.v vVar, View view) {
            Intrinsics.checkNotNull(view);
            vVar.e(view);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit e(View view) {
            if (view != null) {
                view.setOnClickListener(null);
            }
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            h hVar = new h(this.$this_onClickEvents, continuation);
            hVar.L$0 = obj;
            return hVar;
        }

        public final Object invokeSuspend(Object obj) {
            final oo0.v vVar = (oo0.v) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.disney.wdpro.support.video.x
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        w.h.d(vVar, view);
                    }
                };
                View view = this.$this_onClickEvents;
                if (view != null) {
                    view.setOnClickListener(onClickListener);
                }
                final View view2 = this.$this_onClickEvents;
                Function0 function0 = new Function0() { // from class: com.disney.wdpro.support.video.y
                    public final Object invoke() {
                        return w.h.e(view2);
                    }
                };
                this.L$0 = SpillingKt.nullOutSpilledVariable(vVar);
                this.L$1 = SpillingKt.nullOutSpilledVariable(onClickListener);
                this.label = 1;
                if (oo0.t.b(vVar, function0, this) == coroutine_suspended) {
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

        public final Object invoke(oo0.v<? super View> vVar, Continuation<? super Unit> continuation) {
            return create(vVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/disney/wdpro/support/video/w$i", "Landroidx/core/view/a;", "Landroid/view/View;", "host", "Ly4/j;", "info", w.EMPTY_STRING, "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;Ly4/j;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class i extends androidx.core.view.a {
        i() {
        }

        public void onInitializeAccessibilityNodeInfo(View host, y4.j info) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, "info");
            p80.a aVar = w.this.binding;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar = null;
            }
            info.c1(aVar.videoPlayerView);
            super.onInitializeAccessibilityNodeInfo(host, info);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", w.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.support.video.VideoPlayerActivity$onCreate$15", f = "VideoPlayerActivity.kt", i = {}, l = {425}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class j extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", w.EMPTY_STRING, "it", "Landroid/view/View;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.support.video.VideoPlayerActivity$onCreate$15$1", f = "VideoPlayerActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<View, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ w this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(w wVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = wVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(View view, Continuation<? super Unit> continuation) {
                return create(view, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, continuation);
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
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Map<String, String> mapQ1 = this.this$0.Q1();
                p80.a aVar = null;
                if (this.this$0.v2()) {
                    this.this$0.I2();
                    p80.a aVar2 = this.this$0.binding;
                    if (aVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        aVar2 = null;
                    }
                    aVar2.videoPlayPause.setText(this.this$0.getString(h80.l.icon_video_media_player_play_button));
                    this.this$0.g3();
                    this.this$0.h2().b(w.VIDEO_PAUSE, mapQ1);
                } else {
                    this.this$0.isVideoOnBackground = false;
                    if (this.this$0.d2()) {
                        com.disney.wdpro.support.widget.video.m mVar = this.this$0.videoMediaStreamPlayable;
                        if (mVar == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                            mVar = null;
                        }
                        mVar.a(0L);
                        p80.a aVar3 = this.this$0.binding;
                        if (aVar3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            aVar3 = null;
                        }
                        aVar3.videoPlayPause.setText(this.this$0.getString(h80.l.icon_video_media_player_pause_button));
                    }
                    com.disney.wdpro.support.widget.video.m mVar2 = this.this$0.videoMediaStreamPlayable;
                    if (mVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                        mVar2 = null;
                    }
                    mVar2.play();
                    p80.a aVar4 = this.this$0.binding;
                    if (aVar4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        aVar4 = null;
                    }
                    aVar4.videoPlayPause.setText(this.this$0.getString(h80.l.icon_video_media_player_pause_button));
                    w wVar = this.this$0;
                    p80.a aVar5 = wVar.binding;
                    if (aVar5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        aVar5 = null;
                    }
                    ConstraintLayout constraintLayout = aVar5.videoCtasWrapper;
                    Intrinsics.checkNotNullExpressionValue(constraintLayout, "videoCtasWrapper");
                    p80.a aVar6 = this.this$0.binding;
                    if (aVar6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        aVar6 = null;
                    }
                    ConstraintLayout constraintLayout2 = aVar6.ctasWrapper;
                    Intrinsics.checkNotNullExpressionValue(constraintLayout2, "ctasWrapper");
                    p80.a aVar7 = this.this$0.binding;
                    if (aVar7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        aVar7 = null;
                    }
                    TextView textView = aVar7.closeVideoButton;
                    Intrinsics.checkNotNullExpressionValue(textView, "closeVideoButton");
                    p80.a aVar8 = this.this$0.binding;
                    if (aVar8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        aVar8 = null;
                    }
                    ConstraintLayout constraintLayout3 = aVar8.ctasLandscapeWrapper;
                    Intrinsics.checkNotNullExpressionValue(constraintLayout3, "ctasLandscapeWrapper");
                    wVar.m2(constraintLayout, constraintLayout2, textView, constraintLayout3);
                    this.this$0.h2().b(w.VIDEO_PLAY, mapQ1);
                }
                w wVar2 = this.this$0;
                p80.a aVar9 = wVar2.binding;
                if (aVar9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    aVar = aVar9;
                }
                TextView textView2 = aVar.videoPlayPause;
                Intrinsics.checkNotNullExpressionValue(textView2, "videoPlayPause");
                wVar2.y3(textView2, this.this$0.v2());
                return Unit.INSTANCE;
            }
        }

        j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return w.this.new j(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                w wVar = w.this;
                p80.a aVar = wVar.binding;
                if (aVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aVar = null;
                }
                po0.i iVarS = po0.k.s(wVar.e2(aVar.videoPlayPause), w.VOLUME_BAR_FADE_IN_ANIMATION_DURATION_MS);
                a aVar2 = new a(w.this, null);
                this.label = 1;
                if (po0.k.l(iVarS, aVar2, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/disney/wdpro/support/video/w$k", "Lcom/disney/wdpro/support/widget/video/b;", w.EMPTY_STRING, "onClick", "()V", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class k implements com.disney.wdpro.support.widget.video.b {
        k() {
        }

        @Override // com.disney.wdpro.support.widget.video.b
        public void a() {
            w.this.i3();
        }

        @Override // com.disney.wdpro.support.widget.video.b
        public void onClick() {
            w.this.g3();
            w wVar = w.this;
            p80.a aVar = wVar.binding;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar = null;
            }
            VideoDisneyView videoDisneyView = aVar.videoPlayerView;
            Intrinsics.checkNotNullExpressionValue(videoDisneyView, "videoPlayerView");
            wVar.n2(videoDisneyView);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/disney/wdpro/support/video/w$l", "Lcom/disney/wdpro/support/widget/video/b;", w.EMPTY_STRING, "onClick", "()V", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class l implements com.disney.wdpro.support.widget.video.b {
        l() {
        }

        @Override // com.disney.wdpro.support.widget.video.b
        public void a() {
            w.this.h3();
        }

        @Override // com.disney.wdpro.support.widget.video.b
        public void onClick() {
            w.this.g3();
            w wVar = w.this;
            p80.a aVar = wVar.binding;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar = null;
            }
            VideoDisneyView videoDisneyView = aVar.videoPlayerView;
            Intrinsics.checkNotNullExpressionValue(videoDisneyView, "videoPlayerView");
            wVar.n2(videoDisneyView);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/disney/wdpro/support/video/w$m", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", w.EMPTY_STRING, "onPreDraw", "()Z", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class m implements ViewTreeObserver.OnPreDrawListener {
        m() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            p80.a aVar = w.this.binding;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar = null;
            }
            aVar.uiContainer.getViewTreeObserver().removeOnPreDrawListener(this);
            w.this.o2();
            return true;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/support/video/w$n", "Landroid/database/ContentObserver;", w.EMPTY_STRING, "selfChange", w.EMPTY_STRING, "onChange", "(Z)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class n extends ContentObserver {
        n(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange) {
            super.onChange(selfChange);
            AudioManager audioManager = w.this.audioManager;
            if (audioManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("audioManager");
                audioManager = null;
            }
            w.this.R1(audioManager.getStreamVolume(3));
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/disney/wdpro/support/video/w$o", "Landroidx/core/view/a;", "Landroid/view/View;", "host", "Ly4/j;", "info", w.EMPTY_STRING, "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;Ly4/j;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class o extends androidx.core.view.a {
        o() {
        }

        public void onInitializeAccessibilityNodeInfo(View host, y4.j info) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, "info");
            p80.a aVar = w.this.binding;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar = null;
            }
            info.c1(aVar.closeVideoButton);
            super.onInitializeAccessibilityNodeInfo(host, info);
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"com/disney/wdpro/support/video/w$p", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "Landroid/widget/SeekBar;", "seekBar", w.EMPTY_STRING, "progress", w.EMPTY_STRING, "fromUser", w.EMPTY_STRING, "onProgressChanged", "(Landroid/widget/SeekBar;IZ)V", "onStartTrackingTouch", "(Landroid/widget/SeekBar;)V", "onStopTrackingTouch", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class p implements SeekBar.OnSeekBarChangeListener {
        p() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
            if (fromUser) {
                p80.a aVar = w.this.binding;
                if (aVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aVar = null;
                }
                aVar.videoPlayerView.a(progress);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            w.this.g3();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void A2(w wVar, View view) {
        Map<String, String> mapQ1 = wVar.Q1();
        com.disney.wdpro.support.widget.video.m mVar = wVar.videoMediaStreamPlayable;
        p80.a aVar = null;
        if (mVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            mVar = null;
        }
        if (mVar.e()) {
            wVar.isVideoMuted = false;
            p80.a aVar2 = wVar.binding;
            if (aVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar2 = null;
            }
            aVar2.videoVolumeLandscape.setText(wVar.getString(h80.l.icon_video_media_player_sound_on_button));
            com.disney.wdpro.support.widget.video.m mVar2 = wVar.videoMediaStreamPlayable;
            if (mVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                mVar2 = null;
            }
            mVar2.b(false);
            wVar.h2().b("Volume_Off", mapQ1);
        } else {
            wVar.isVideoMuted = true;
            p80.a aVar3 = wVar.binding;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar3 = null;
            }
            aVar3.videoVolumeLandscape.setText(wVar.getString(h80.l.icon_video_media_player_sound_off_button));
            com.disney.wdpro.support.widget.video.m mVar3 = wVar.videoMediaStreamPlayable;
            if (mVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                mVar3 = null;
            }
            mVar3.b(true);
            wVar.h2().b("Volume_On", mapQ1);
        }
        p80.a aVar4 = wVar.binding;
        if (aVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aVar = aVar4;
        }
        TextView textView = aVar.videoVolume;
        Intrinsics.checkNotNullExpressionValue(textView, "videoVolume");
        wVar.x3(textView, wVar.isVideoMuted);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B2(w wVar) {
        p80.a aVar = wVar.binding;
        p80.a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar = null;
        }
        aVar.leftBackwardBackground.setVisibility(8);
        p80.a aVar3 = wVar.binding;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar3 = null;
        }
        aVar3.iconLeftBackward.setVisibility(8);
        p80.a aVar4 = wVar.binding;
        if (aVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aVar2 = aVar4;
        }
        aVar2.iconVideoBackward.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C2(w wVar) {
        p80.a aVar = wVar.binding;
        p80.a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar = null;
        }
        aVar.rightForwardBackground.setVisibility(8);
        p80.a aVar3 = wVar.binding;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar3 = null;
        }
        aVar3.iconVideoForward.setVisibility(8);
        p80.a aVar4 = wVar.binding;
        if (aVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aVar2 = aVar4;
        }
        aVar2.iconRightForward.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D2(w wVar, View view) {
        a2(wVar, false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E2(w wVar, View view) {
        wVar.initPlayer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F2(w wVar, View view) {
        wVar.l3();
        wVar.p3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G2(w wVar, View view) {
        wVar.l3();
        wVar.p3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void H2(w wVar, View view) {
        Map<String, String> mapQ1 = wVar.Q1();
        com.disney.wdpro.support.widget.video.m mVar = wVar.videoMediaStreamPlayable;
        p80.a aVar = null;
        if (mVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            mVar = null;
        }
        if (mVar.e()) {
            wVar.isVideoMuted = false;
            p80.a aVar2 = wVar.binding;
            if (aVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar2 = null;
            }
            aVar2.videoVolume.setText(wVar.getString(h80.l.icon_video_media_player_sound_on_button));
            com.disney.wdpro.support.widget.video.m mVar2 = wVar.videoMediaStreamPlayable;
            if (mVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                mVar2 = null;
            }
            mVar2.b(false);
            wVar.h2().b("Volume_On", mapQ1);
        } else {
            wVar.isVideoMuted = true;
            p80.a aVar3 = wVar.binding;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar3 = null;
            }
            aVar3.videoVolume.setText(wVar.getString(h80.l.icon_video_media_player_sound_off_button));
            com.disney.wdpro.support.widget.video.m mVar3 = wVar.videoMediaStreamPlayable;
            if (mVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                mVar3 = null;
            }
            mVar3.b(true);
            wVar.h2().b("Volume_Off", mapQ1);
        }
        p80.a aVar4 = wVar.binding;
        if (aVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aVar = aVar4;
        }
        TextView textView = aVar.videoVolume;
        Intrinsics.checkNotNullExpressionValue(textView, "videoVolume");
        wVar.x3(textView, wVar.isVideoMuted);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I2() {
        com.disney.wdpro.support.widget.video.m mVar = this.videoMediaStreamPlayable;
        if (mVar != null) {
            String str = null;
            if (mVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                mVar = null;
            }
            mVar.pause();
            Map<String, String> mapQ1 = Q1();
            String str2 = this.mediaTitle;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaTitle");
            } else {
                str = str2;
            }
            mapQ1.put("page.detailname", str);
            if (this.videoHasEnded) {
                return;
            }
            h2().b(VIDEO_PAUSE, mapQ1);
        }
    }

    private final void J2(Intent sourceIntent) {
        O2(h2().e(sourceIntent));
    }

    private final void K2() {
        com.disney.wdpro.support.widget.video.m mVar = this.videoMediaStreamPlayable;
        if (mVar != null) {
            if (mVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                mVar = null;
            }
            mVar.release();
        }
    }

    private final void L2() {
        this.videoHasEnded = false;
        if (this.videoMediaStreamPlayable != null && !this.isVideoOnBackground && v2()) {
            com.disney.wdpro.support.widget.video.m mVar = this.videoMediaStreamPlayable;
            if (mVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                mVar = null;
            }
            mVar.play();
        }
        s3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M2(w wVar) {
        wVar.L2();
    }

    private final void N2(boolean withSwipe) {
        Map<String, String> mapQ1 = Q1();
        String str = this.mediaTitle;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaTitle");
            str = null;
        }
        mapQ1.put("page.detailname", str);
        if (this.hasVideoMaxProgress) {
            mapQ1.put("&&events", "event183");
        }
        h2().b(withSwipe ? "VideoExit_Swipe" : "VideoExit", mapQ1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void O2(VideoContentData pushContent) {
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        String stringExtra4;
        String title;
        String ref;
        p80.a aVar = null;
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
            List<Cta> listA = pushContent.a();
            Cta cta = listA != null ? (Cta) CollectionsKt.firstOrNull(listA) : null;
            stringExtra3 = cta != null ? cta.getCtaText() : null;
            stringExtra4 = cta != null ? cta.getCtaDeeplink() : null;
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
            String stringExtra5 = getIntent().getStringExtra(TITLE_KEY);
            getIntent().getStringExtra(DESCRIPTION_KEY);
            stringExtra = getIntent().getStringExtra(PRIMARY_ACTION_TEXT_KEY);
            stringExtra2 = getIntent().getStringExtra(PRIMARY_ACTION_URL_KEY);
            stringExtra3 = getIntent().getStringExtra(SECONDARY_ACTION_TEXT_KEY);
            stringExtra4 = getIntent().getStringExtra(SECONDARY_ACTION_URL_KEY);
            this.enableCapture = getIntent().getBooleanExtra(ENABLE_CAPTURE_BY_DEFAULT_KEY, false);
            title = stringExtra5;
            ref = null;
        }
        String str = this.videoUrl;
        if (str == null || str.length() == 0) {
            String str2 = this.imageUrl;
            this.displayConfig = (str2 == null || str2.length() == 0) ? b.UNKNOWN : b.IMAGE;
        }
        if (title == null) {
            title = EMPTY_STRING;
        }
        this.mediaTitle = title;
        this.refTitle = String.valueOf(ref);
        if (stringExtra == null) {
            stringExtra = EMPTY_STRING;
        }
        this.ctaVideoText = stringExtra;
        if (stringExtra2 == null) {
            stringExtra2 = EMPTY_STRING;
        }
        this.ctaVideoDeepLinkUrl = stringExtra2;
        if (stringExtra3 == null) {
            stringExtra3 = EMPTY_STRING;
        }
        this.additionalVideoCtaText = stringExtra3;
        if (stringExtra4 == null) {
            stringExtra4 = EMPTY_STRING;
        }
        this.additionalVideoCtaDeepLinkUrl = stringExtra4;
        String str3 = this.ctaVideoText;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctaVideoText");
            str3 = null;
        }
        P2(stringExtra2, str3);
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
        Q2(str4, str5);
        a0 a0VarH2 = h2();
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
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
        a0VarH2.d("content/InAppVideo", simpleName, MapsKt.mapOf(new Pair[]{pair, TuplesKt.to("view.type", str7), TuplesKt.to("assetid", b2(this.videoUrl)), TuplesKt.to("imageorder", w2()), TuplesKt.to("discovery.source", this.analyticsDiscoverySource), TuplesKt.to("screen.variant", this.analyticsScreenVariant)}));
        p80.a aVar2 = this.binding;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aVar = aVar2;
        }
        r0.n0(aVar.videoPlayerView, new o());
        if (this.enableCapture) {
            getWindow().clearFlags(8192);
        } else {
            getWindow().setFlags(8192, 8192);
        }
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
    private final void P2(String ctaDeepLinkUrl, String ctaText) {
        VideoPlayer videoSection;
        ExperienceInfo.Config configuration = c2().getConfiguration();
        p80.a aVar = null;
        CtaDTO primaryCTA = (configuration == null || (videoSection = configuration.getVideoSection()) == null) ? null : videoSection.getPrimaryCTA();
        int i2 = 0;
        if (ctaDeepLinkUrl == null || ctaDeepLinkUrl.length() == 0 || ctaText == null || ctaText.length() == 0) {
            if (s2()) {
                p80.a aVar2 = this.binding;
                if (aVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    aVar = aVar2;
                }
                aVar.videoDetailLandscapePrimaryButton.setVisibility(4);
            } else {
                p80.a aVar3 = this.binding;
                if (aVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aVar3 = null;
                }
                aVar3.videoDetailPrimaryButton.setVisibility(4);
                p80.a aVar4 = this.binding;
                if (aVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    aVar = aVar4;
                }
                aVar.videoDetailLandscapePrimaryButton.setVisibility(4);
            }
            this.isPrimaryCTAShowing = false;
            this.isPrimaryLandscapeCTAShowing = false;
            return;
        }
        if (s2()) {
            p80.a aVar5 = this.binding;
            if (aVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar5 = null;
            }
            AppCompatButton appCompatButton = aVar5.videoDetailLandscapePrimaryButton;
            p80.a aVar6 = this.binding;
            if (aVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar6 = null;
            }
            HyperionButton hyperionButton = aVar6.videoDetailLandscapePrimaryButton;
            if (hyperionButton != null) {
                if (primaryCTA != null) {
                    hyperionButton.setButtonProperties(k3(primaryCTA, ctaText, ctaDeepLinkUrl));
                }
                this.isPrimaryLandscapeCTAShowing = true;
            } else {
                i2 = 8;
            }
            appCompatButton.setVisibility(i2);
        } else {
            p80.a aVar7 = this.binding;
            if (aVar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar7 = null;
            }
            aVar7.videoDetailLandscapePrimaryButton.setVisibility(8);
            p80.a aVar8 = this.binding;
            if (aVar8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar8 = null;
            }
            AppCompatButton appCompatButton2 = aVar8.videoDetailPrimaryButton;
            p80.a aVar9 = this.binding;
            if (aVar9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar9 = null;
            }
            HyperionButton hyperionButton2 = aVar9.videoDetailPrimaryButton;
            if (hyperionButton2 != null) {
                if (primaryCTA != null) {
                    hyperionButton2.setButtonProperties(k3(primaryCTA, ctaText, ctaDeepLinkUrl));
                }
                this.isPrimaryCTAShowing = true;
            } else {
                i2 = 8;
            }
            appCompatButton2.setVisibility(i2);
        }
        p80.a aVar10 = this.binding;
        if (aVar10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar10 = null;
        }
        aVar10.videoDetailPrimaryButton.setText(ctaText);
        p80.a aVar11 = this.binding;
        if (aVar11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar11 = null;
        }
        aVar11.videoDetailLandscapePrimaryButton.setText(ctaText);
        p80.a aVar12 = this.binding;
        if (aVar12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar12 = null;
        }
        AppCompatButton appCompatButton3 = aVar12.videoDetailPrimaryButton;
        Intrinsics.checkNotNullExpressionValue(appCompatButton3, "videoDetailPrimaryButton");
        n3(appCompatButton3, "VideoContentButton1", ctaText, ctaDeepLinkUrl);
        p80.a aVar13 = this.binding;
        if (aVar13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aVar = aVar13;
        }
        AppCompatButton appCompatButton4 = aVar.videoDetailLandscapePrimaryButton;
        Intrinsics.checkNotNullExpressionValue(appCompatButton4, "videoDetailLandscapePrimaryButton");
        n3(appCompatButton4, "VideoContentButton1", ctaText, ctaDeepLinkUrl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final Map<String, String> Q1() {
        this.analyticsDiscoverySource = com.disney.wdpro.commons.utils.x.c(this, PREF_VIDEO_HUB_VIDEO_SOURCE, false) ? VIDEO_CONTENT_HUB_SOURCE : VIDEO_DASHBOARD_SOURCE;
        this.analyticsScreenVariant = s2() ? VIDEO_LANDSCAPE : VIDEO_PORTRAIT;
        Pair pair = TuplesKt.to("link.category", "InAppVideo");
        String str = this.mediaTitle;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaTitle");
            str = null;
        }
        return MapsKt.mutableMapOf(new Pair[]{pair, TuplesKt.to("page.detailname", str), TuplesKt.to("discovery.source", this.analyticsDiscoverySource), TuplesKt.to("screen.variant", this.analyticsScreenVariant), TuplesKt.to("assetid", b2(this.videoUrl))});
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
    private final void Q2(String additionalCtaText, String additionalCtaDeepLinkUrl) {
        VideoPlayer videoSection;
        ExperienceInfo.Config configuration = c2().getConfiguration();
        p80.a aVar = null;
        CtaDTO secondaryCTA = (configuration == null || (videoSection = configuration.getVideoSection()) == null) ? null : videoSection.getSecondaryCTA();
        int i2 = 0;
        if (additionalCtaText == null || additionalCtaText.length() == 0 || additionalCtaDeepLinkUrl == null || additionalCtaDeepLinkUrl.length() == 0) {
            if (s2()) {
                p80.a aVar2 = this.binding;
                if (aVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    aVar = aVar2;
                }
                aVar.videoDetailLandscapeSecondaryButton.setVisibility(8);
            } else {
                p80.a aVar3 = this.binding;
                if (aVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aVar3 = null;
                }
                aVar3.videoDetailSecondaryButton.setVisibility(8);
                p80.a aVar4 = this.binding;
                if (aVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    aVar = aVar4;
                }
                aVar.videoDetailLandscapeSecondaryButton.setVisibility(8);
            }
            this.isSecondaryCTAShowing = false;
            this.isSecondaryLandscapeCTAShowing = false;
            return;
        }
        if (s2()) {
            p80.a aVar5 = this.binding;
            if (aVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar5 = null;
            }
            aVar5.videoDetailSecondaryButton.setVisibility(8);
            p80.a aVar6 = this.binding;
            if (aVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar6 = null;
            }
            AppCompatButton appCompatButton = aVar6.videoDetailLandscapeSecondaryButton;
            p80.a aVar7 = this.binding;
            if (aVar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar7 = null;
            }
            HyperionButton hyperionButton = aVar7.videoDetailLandscapeSecondaryButton;
            if (hyperionButton != null) {
                if (secondaryCTA != null) {
                    hyperionButton.setButtonProperties(j3(secondaryCTA));
                }
                this.isSecondaryLandscapeCTAShowing = true;
            } else {
                i2 = 8;
            }
            appCompatButton.setVisibility(i2);
        } else {
            p80.a aVar8 = this.binding;
            if (aVar8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar8 = null;
            }
            aVar8.videoDetailLandscapeSecondaryButton.setVisibility(8);
            p80.a aVar9 = this.binding;
            if (aVar9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar9 = null;
            }
            AppCompatButton appCompatButton2 = aVar9.videoDetailSecondaryButton;
            p80.a aVar10 = this.binding;
            if (aVar10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar10 = null;
            }
            HyperionButton hyperionButton2 = aVar10.videoDetailSecondaryButton;
            if (hyperionButton2 != null) {
                if (secondaryCTA != null) {
                    hyperionButton2.setButtonProperties(j3(secondaryCTA));
                }
                this.isSecondaryCTAShowing = true;
            } else {
                i2 = 8;
            }
            appCompatButton2.setVisibility(i2);
        }
        p80.a aVar11 = this.binding;
        if (aVar11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar11 = null;
        }
        aVar11.videoDetailSecondaryButton.setText(additionalCtaText);
        p80.a aVar12 = this.binding;
        if (aVar12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar12 = null;
        }
        aVar12.videoDetailLandscapeSecondaryButton.setText(additionalCtaText);
        p80.a aVar13 = this.binding;
        if (aVar13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar13 = null;
        }
        AppCompatButton appCompatButton3 = aVar13.videoDetailSecondaryButton;
        Intrinsics.checkNotNullExpressionValue(appCompatButton3, "videoDetailSecondaryButton");
        n3(appCompatButton3, "VideoContentButton2", additionalCtaText, additionalCtaDeepLinkUrl);
        p80.a aVar14 = this.binding;
        if (aVar14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aVar = aVar14;
        }
        AppCompatButton appCompatButton4 = aVar.videoDetailLandscapeSecondaryButton;
        Intrinsics.checkNotNullExpressionValue(appCompatButton4, "videoDetailLandscapeSecondaryButton");
        n3(appCompatButton4, "VideoContentButton2", additionalCtaText, additionalCtaDeepLinkUrl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void R1(int newVolume) {
        AudioManager audioManager = this.audioManager;
        com.disney.wdpro.support.widget.video.m mVar = null;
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
        Map<String, String> mapQ1 = Q1();
        mapQ1.put("discovery.source", this.analyticsDiscoverySource);
        mapQ1.put("screen.variant", this.analyticsScreenVariant);
        AudioManager audioManager4 = this.audioManager;
        if (audioManager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioManager");
            audioManager4 = null;
        }
        audioManager4.setStreamVolume(3, newVolume, 1);
        p80.a aVar = this.binding;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar = null;
        }
        aVar.volumeProgressBar.setProgress(newVolume);
        if (streamVolume <= streamMinVolume && newVolume > streamMinVolume) {
            com.disney.wdpro.support.widget.video.m mVar2 = this.videoMediaStreamPlayable;
            if (mVar2 != null) {
                if (mVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                    mVar2 = null;
                }
                if (mVar2.e()) {
                    com.disney.wdpro.support.widget.video.m mVar3 = this.videoMediaStreamPlayable;
                    if (mVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                    } else {
                        mVar = mVar3;
                    }
                    mVar.b(false);
                }
            }
            h2().b("Volume_On", mapQ1);
            return;
        }
        if (newVolume > streamMinVolume && newVolume <= streamMaxVolume) {
            com.disney.wdpro.support.widget.video.m mVar4 = this.videoMediaStreamPlayable;
            if (mVar4 != null) {
                if (mVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                    mVar4 = null;
                }
                if (mVar4.e()) {
                    com.disney.wdpro.support.widget.video.m mVar5 = this.videoMediaStreamPlayable;
                    if (mVar5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                    } else {
                        mVar = mVar5;
                    }
                    mVar.b(false);
                }
            }
            h2().b("Volume_Change", mapQ1);
            return;
        }
        if (newVolume != streamMinVolume || streamVolume <= streamMinVolume) {
            return;
        }
        com.disney.wdpro.support.widget.video.m mVar6 = this.videoMediaStreamPlayable;
        if (mVar6 != null) {
            if (mVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                mVar6 = null;
            }
            if (!mVar6.e()) {
                com.disney.wdpro.support.widget.video.m mVar7 = this.videoMediaStreamPlayable;
                if (mVar7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                } else {
                    mVar = mVar7;
                }
                mVar.b(true);
            }
        }
        h2().b("Volume_Off", mapQ1);
    }

    private final void R2(View videoViewTime, long currentTime, long remainingTime) {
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
        String quantityString = getResources().getQuantityString(h80.j.minutes_number, minutes2, Integer.valueOf(minutes2));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        String quantityString2 = getResources().getQuantityString(h80.j.seconds_number, seconds2, Integer.valueOf(seconds2));
        Intrinsics.checkNotNullExpressionValue(quantityString2, "getQuantityString(...)");
        String quantityString3 = getResources().getQuantityString(h80.j.minutes_number, minutes3, Integer.valueOf(minutes3));
        Intrinsics.checkNotNullExpressionValue(quantityString3, "getQuantityString(...)");
        String quantityString4 = getResources().getQuantityString(h80.j.seconds_number, seconds3, Integer.valueOf(seconds3));
        Intrinsics.checkNotNullExpressionValue(quantityString4, "getQuantityString(...)");
        if (seconds3 < 0) {
            String quantityString5 = getResources().getQuantityString(h80.j.seconds_number, seconds3, 0);
            Intrinsics.checkNotNullExpressionValue(quantityString5, "getQuantityString(...)");
            string = getResources().getString(h80.l.video_full_screen_accessibility_track_current_remaining_time, quantityString, quantityString2, quantityString3, quantityString5);
            Intrinsics.checkNotNull(string);
        } else {
            string = getResources().getString(h80.l.video_full_screen_accessibility_track_current_remaining_time, quantityString, quantityString2, quantityString3, quantityString4);
            Intrinsics.checkNotNull(string);
        }
        com.disney.wdpro.facility.flex.b.C(videoViewTime, string);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void S1() {
        p80.a aVar = null;
        if (s2()) {
            p80.a aVar2 = this.binding;
            if (aVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar2 = null;
            }
            aVar2.videoVolumeLandscape.setVisibility(0);
            p80.a aVar3 = this.binding;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar3 = null;
            }
            aVar3.closedCaptionLandscapeButton.setVisibility(W2() ? 0 : 8);
            p80.a aVar4 = this.binding;
            if (aVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar4 = null;
            }
            aVar4.videoVolume.setVisibility(8);
            p80.a aVar5 = this.binding;
            if (aVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar5 = null;
            }
            aVar5.closedCaptionButton.setVisibility(8);
            p80.a aVar6 = this.binding;
            if (aVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar6 = null;
            }
            aVar6.videoCtasWrapper.setPadding((int) f0.h(40, this), (int) f0.h(0, this), (int) f0.h(40, this), (int) f0.h(10, this));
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
            P2(str, str2);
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
            Q2(str3, str4);
            if (this.isPrimaryLandscapeCTAShowing) {
                p80.a aVar7 = this.binding;
                if (aVar7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aVar7 = null;
                }
                aVar7.videoDetailLandscapePrimaryButton.setVisibility(0);
                p80.a aVar8 = this.binding;
                if (aVar8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    aVar = aVar8;
                }
                aVar.videoDetailPrimaryButton.setVisibility(8);
                return;
            }
            if (this.isSecondaryLandscapeCTAShowing) {
                p80.a aVar9 = this.binding;
                if (aVar9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aVar9 = null;
                }
                aVar9.videoDetailLandscapeSecondaryButton.setVisibility(0);
                p80.a aVar10 = this.binding;
                if (aVar10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    aVar = aVar10;
                }
                aVar.videoDetailSecondaryButton.setVisibility(8);
                return;
            }
            return;
        }
        p80.a aVar11 = this.binding;
        if (aVar11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar11 = null;
        }
        aVar11.videoVolumeLandscape.setVisibility(8);
        p80.a aVar12 = this.binding;
        if (aVar12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar12 = null;
        }
        aVar12.closedCaptionLandscapeButton.setVisibility(8);
        p80.a aVar13 = this.binding;
        if (aVar13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar13 = null;
        }
        aVar13.videoDetailLandscapePrimaryButton.setVisibility(8);
        p80.a aVar14 = this.binding;
        if (aVar14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar14 = null;
        }
        aVar14.videoDetailLandscapeSecondaryButton.setVisibility(8);
        p80.a aVar15 = this.binding;
        if (aVar15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar15 = null;
        }
        aVar15.videoCtasWrapper.setPadding((int) f0.h(10, this), (int) f0.h(0, this), (int) f0.h(10, this), (int) f0.h(10, this));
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
        P2(str5, str6);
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
        Q2(str7, str8);
        if (this.isPrimaryCTAShowing) {
            p80.a aVar16 = this.binding;
            if (aVar16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar16 = null;
            }
            aVar16.videoDetailLandscapePrimaryButton.setVisibility(8);
            p80.a aVar17 = this.binding;
            if (aVar17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                aVar = aVar17;
            }
            aVar.videoDetailPrimaryButton.setVisibility(0);
            return;
        }
        if (this.isSecondaryCTAShowing) {
            p80.a aVar18 = this.binding;
            if (aVar18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar18 = null;
            }
            aVar18.videoDetailLandscapeSecondaryButton.setVisibility(8);
            p80.a aVar19 = this.binding;
            if (aVar19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                aVar = aVar19;
            }
            aVar.videoDetailSecondaryButton.setVisibility(0);
        }
    }

    private final void S2(View view, long currentTime) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        int minutes = (int) (timeUnit.toMinutes(currentTime) - TimeUnit.HOURS.toMinutes(timeUnit.toHours(currentTime)));
        int seconds = (int) (timeUnit.toSeconds(currentTime) - TimeUnit.MINUTES.toSeconds(timeUnit.toMinutes(currentTime)));
        String quantityString = getResources().getQuantityString(h80.j.minutes_number, minutes, Integer.valueOf(minutes));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        String quantityString2 = getResources().getQuantityString(h80.j.seconds_number, seconds, Integer.valueOf(seconds));
        Intrinsics.checkNotNullExpressionValue(quantityString2, "getQuantityString(...)");
        String string = getResources().getString(h80.l.video_full_screen_track_progress_bar_current_time, quantityString, quantityString2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        com.disney.wdpro.facility.flex.b.C(view, string);
    }

    private final String T1(long millis) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long seconds = timeUnit.toSeconds(millis);
        long hours = timeUnit.toHours(millis);
        long minutes = timeUnit.toMinutes(millis);
        long j2 = seconds % ((long) 60);
        if (hours > 0) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(hours), Long.valueOf(minutes), Long.valueOf(j2)}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str2 = String.format("%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(minutes), Long.valueOf(j2)}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void T2() {
        String str = this.imageUrl;
        if (str != null) {
            if (!u2(str)) {
                V1(com.disney.wdpro.commons.utils.m.a(getString(h80.l.video_full_screen_error_unavailable, IMAGE)), false);
                return;
            }
            p80.a aVar = null;
            X1(this, false, 1, null);
            p80.a aVar2 = this.binding;
            if (aVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar2 = null;
            }
            aVar2.imageView.setVisibility(0);
            p80.a aVar3 = this.binding;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar3 = null;
            }
            aVar3.imageView.setScaleType(this.fill ? ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.CENTER_INSIDE);
            if (!StringsKt.endsWith(str, GIF_EXTENSION, true)) {
                p80.a aVar4 = this.binding;
                if (aVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    aVar = aVar4;
                }
                LottieAnimationView lottieAnimationView = aVar.imageView;
                Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "imageView");
                com.disney.wdpro.facility.flex.s.m(this, str, lottieAnimationView, null, this, 8, null);
                return;
            }
            p80.a aVar5 = this.binding;
            if (aVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                aVar = aVar5;
            }
            LottieAnimationView lottieAnimationView2 = aVar.imageView;
            Intrinsics.checkNotNullExpressionValue(lottieAnimationView2, "imageView");
            ImageType imageType = ImageType.GIF;
            Integer num = this.gifLoopCount;
            com.disney.wdpro.facility.flex.s.j(this, lottieAnimationView2, new ImageDefinition(str, imageType, null, null, null, null, null, null, null, num != null ? num.intValue() : -1, null, null, 3580, null), null, null, this, false, 88, null);
        }
    }

    private final void U1() {
        p80.a aVar = this.binding;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar = null;
        }
        aVar.tapWrapper.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void U2() {
        String str = this.videoUrl;
        if (str != null) {
            boolean z = false;
            String str2 = null;
            if (u2(str)) {
                p80.a aVar = this.binding;
                if (aVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aVar = null;
                }
                aVar.videoPlayerView.setVisibility(0);
                com.disney.wdpro.support.widget.video.m mVar = this.videoMediaStreamPlayable;
                if (mVar != null) {
                    if (mVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                        mVar = null;
                    }
                    mVar.setVideoMediaStreamListener(this);
                    com.disney.wdpro.support.widget.video.m mVar2 = this.videoMediaStreamPlayable;
                    if (mVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                        mVar2 = null;
                    }
                    mVar2.j(new com.disney.wdpro.support.widget.video.a.C0023a(str).a());
                    if (!this.isVideoOnBackground) {
                        com.disney.wdpro.support.widget.video.m mVar3 = this.videoMediaStreamPlayable;
                        if (mVar3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                            mVar3 = null;
                        }
                        com.disney.wdpro.facility.flex.b bVar = this.accessibilityUtil;
                        if (bVar == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("accessibilityUtil");
                            bVar = null;
                        }
                        mVar3.b((bVar.z() || isUnmutedByDefault) ? false : true);
                        p80.a aVar2 = this.binding;
                        if (aVar2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            aVar2 = null;
                        }
                        TextView textView = aVar2.videoVolume;
                        Intrinsics.checkNotNullExpressionValue(textView, "videoVolume");
                        com.disney.wdpro.facility.flex.b bVar2 = this.accessibilityUtil;
                        if (bVar2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("accessibilityUtil");
                            bVar2 = null;
                        }
                        x3(textView, (bVar2.z() || isUnmutedByDefault) ? false : true);
                        p80.a aVar3 = this.binding;
                        if (aVar3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            aVar3 = null;
                        }
                        TextView textView2 = aVar3.videoVolumeLandscape;
                        Intrinsics.checkNotNullExpressionValue(textView2, "videoVolumeLandscape");
                        com.disney.wdpro.facility.flex.b bVar3 = this.accessibilityUtil;
                        if (bVar3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("accessibilityUtil");
                            bVar3 = null;
                        }
                        if (!bVar3.z() && !isUnmutedByDefault) {
                            z = true;
                        }
                        x3(textView2, z);
                    }
                    p80.a aVar4 = this.binding;
                    if (aVar4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        aVar4 = null;
                    }
                    aVar4.videoPlayPause.setText(getString(h80.l.icon_video_media_player_pause_button));
                }
            } else {
                h2().b("ErrorVideo", Q1());
                V1(com.disney.wdpro.commons.utils.m.a(getString(h80.l.video_full_screen_error_unavailable, VIDEO)), false);
            }
            Map<String, String> mapQ1 = Q1();
            String str3 = this.mediaTitle;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaTitle");
            } else {
                str2 = str3;
            }
            mapQ1.put("page.detailname", str2);
            mapQ1.put("discovery.source", this.analyticsDiscoverySource);
            mapQ1.put("screen.variant", this.analyticsScreenVariant);
            h2().b("VideoStart", mapQ1);
        }
    }

    private final void V1(String text, boolean displayRetryButton) {
        p80.a aVar = this.binding;
        p80.a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar = null;
        }
        aVar.errorAndLoadingBackground.setVisibility(0);
        p80.a aVar3 = this.binding;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar3 = null;
        }
        aVar3.videoErrorMessage.setText(text);
        p80.a aVar4 = this.binding;
        if (aVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar4 = null;
        }
        aVar4.videoErrorMessage.setVisibility(0);
        if (displayRetryButton) {
            p80.a aVar5 = this.binding;
            if (aVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar5 = null;
            }
            aVar5.videoRetry.setVisibility(0);
        } else {
            p80.a aVar6 = this.binding;
            if (aVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar6 = null;
            }
            aVar6.videoRetry.setVisibility(8);
        }
        p80.a aVar7 = this.binding;
        if (aVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar7 = null;
        }
        aVar7.loadingProgress.clearAnimation();
        p80.a aVar8 = this.binding;
        if (aVar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar8 = null;
        }
        aVar8.loadingProgress.setVisibility(4);
        U1();
        p80.a aVar9 = this.binding;
        if (aVar9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aVar2 = aVar9;
        }
        com.disney.wdpro.facility.flex.b.C(aVar2.errorAndLoadingBackground, text);
    }

    private final boolean V2() {
        com.disney.wdpro.support.widget.video.m mVar;
        if (!r2() || (mVar = this.videoMediaStreamPlayable) == null) {
            return false;
        }
        if (mVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            mVar = null;
        }
        return mVar.l();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void W1(boolean isDisableTapControls) {
        if (isDisableTapControls) {
            U1();
        }
        p80.a aVar = this.binding;
        p80.a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar = null;
        }
        aVar.videoErrorMessage.setVisibility(4);
        p80.a aVar3 = this.binding;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar3 = null;
        }
        aVar3.videoRetry.setVisibility(4);
        p80.a aVar4 = this.binding;
        if (aVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar4 = null;
        }
        aVar4.errorAndLoadingBackground.setVisibility(0);
        p80.a aVar5 = this.binding;
        if (aVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar5 = null;
        }
        aVar5.loadingProgress.setVisibility(0);
        p80.a aVar6 = this.binding;
        if (aVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aVar2 = aVar6;
        }
        com.disney.wdpro.facility.flex.b.C(aVar2.errorAndLoadingBackground, getString(h80.l.video_loading_state));
    }

    private final boolean W2() {
        com.disney.wdpro.support.widget.video.m mVar = this.videoMediaStreamPlayable;
        if (mVar == null) {
            return false;
        }
        if (mVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            mVar = null;
        }
        return mVar.l();
    }

    static /* synthetic */ void X1(w wVar, boolean z, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: displayLoadingState");
        }
        if ((i2 & 1) != 0) {
            z = true;
        }
        wVar.W1(z);
    }

    private final void X2() {
        ExperienceInfo.Config configuration;
        VideoPlayer videoSection;
        RotationCue rotationCue;
        oo.j jVarC2 = c2();
        int timeoutInMs = (jVarC2 == null || (configuration = jVarC2.getConfiguration()) == null || (videoSection = configuration.getVideoSection()) == null || (rotationCue = videoSection.getRotationCue()) == null) ? 0 : rotationCue.getTimeoutInMs();
        p80.a aVar = this.binding;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar = null;
        }
        com.disney.wdpro.facility.flex.e.q(aVar.videoRotationCueContainer, timeoutInMs);
    }

    private final void Y1() {
        p80.a aVar = this.binding;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar = null;
        }
        aVar.tapWrapper.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Y2() {
        getWindow().getDecorView().setSystemUiVisibility(4098);
        p80.a aVar = this.binding;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar = null;
        }
        Drawable background = aVar.mediaPlayerWrapper.getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable != null) {
            gradientDrawable.setCornerRadius(0.0f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Z1(boolean withSwipe) {
        q3();
        N2(withSwipe);
        finish();
        if (withSwipe) {
            overridePendingTransition(0, 0);
        }
    }

    private final void Z2() {
        p80.a aVar = this.binding;
        p80.a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar = null;
        }
        aVar.closedCaptionLandscapeButton.setAlpha(1.0f);
        p80.a aVar3 = this.binding;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aVar2 = aVar3;
        }
        aVar2.closedCaptionLandscapeButton.setVisibility(0);
    }

    static /* synthetic */ void a2(w wVar, boolean z, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: finishVideo");
        }
        if ((i2 & 1) != 0) {
            z = false;
        }
        wVar.Z1(z);
    }

    private final void a3() {
        if (v2()) {
            if (!W2()) {
                l2();
                k2();
            } else if (s2()) {
                Z2();
                l2();
            } else {
                b3();
                k2();
            }
        }
    }

    private final String b2(String mediaName) {
        String lastPathSegment;
        return (mediaName == null || (lastPathSegment = Uri.parse(mediaName).getLastPathSegment()) == null) ? "unknown" : lastPathSegment;
    }

    private final void b3() {
        p80.a aVar = this.binding;
        p80.a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar = null;
        }
        aVar.closedCaptionButton.setAlpha(1.0f);
        p80.a aVar3 = this.binding;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aVar2 = aVar3;
        }
        aVar2.closedCaptionButton.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void c3(String rotationCueIcon) {
        VideoPlayer videoSection;
        RotationCue rotationCue;
        VideoPlayer videoSection2;
        RotationCue rotationCue2;
        VideoPlayer videoSection3;
        RotationCue rotationCue3;
        p80.a aVar = this.binding;
        p80.a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar = null;
        }
        CardView cardView = aVar.videoRotationCueContainer;
        ExperienceInfo.Config configuration = c2().getConfiguration();
        cardView.setCardBackgroundColor(f0.d(this, (configuration == null || (videoSection3 = configuration.getVideoSection()) == null || (rotationCue3 = videoSection3.getRotationCue()) == null) ? null : rotationCue3.getBackgroundColor(), h80.c.video_full_screen_default_background_color));
        p80.a aVar3 = this.binding;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar3 = null;
        }
        aVar3.videoPopUpImage.setText(com.disney.wdpro.facility.flex.p.c(rotationCueIcon, null, 1, null));
        p80.a aVar4 = this.binding;
        if (aVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar4 = null;
        }
        aVar4.videoPopUpMessage.setText(g2());
        p80.a aVar5 = this.binding;
        if (aVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar5 = null;
        }
        TextView textView = aVar5.videoPopUpMessage;
        ExperienceInfo.Config configuration2 = c2().getConfiguration();
        textView.setTextColor(f0.d(this, (configuration2 == null || (videoSection2 = configuration2.getVideoSection()) == null || (rotationCue2 = videoSection2.getRotationCue()) == null) ? null : rotationCue2.getTextColor(), h80.c.video_full_screen_default_text_color));
        p80.a aVar6 = this.binding;
        if (aVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aVar2 = aVar6;
        }
        CardView cardView2 = aVar2.videoRotationCueContainer;
        ExperienceInfo.Config configuration3 = c2().getConfiguration();
        com.disney.wdpro.facility.flex.e.q(cardView2, (configuration3 == null || (videoSection = configuration3.getVideoSection()) == null || (rotationCue = videoSection.getRotationCue()) == null) ? 0 : rotationCue.getTimeoutInMs());
        h2().a(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean d2() {
        com.disney.wdpro.support.widget.video.m mVar = this.videoMediaStreamPlayable;
        if (mVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            mVar = null;
        }
        return mVar.d();
    }

    private final void d3() {
        p80.a aVar = null;
        if (!q2()) {
            p80.a aVar2 = this.binding;
            if (aVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar2 = null;
            }
            aVar2.leftBackwardBackground.setVisibility(4);
            p80.a aVar3 = this.binding;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar3 = null;
            }
            aVar3.rightForwardBackground.setVisibility(4);
            p80.a aVar4 = this.binding;
            if (aVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar4 = null;
            }
            aVar4.iconLeftBackward.setVisibility(4);
            p80.a aVar5 = this.binding;
            if (aVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar5 = null;
            }
            aVar5.iconRightForward.setVisibility(4);
            p80.a aVar6 = this.binding;
            if (aVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                aVar = aVar6;
            }
            VideoDisneyView videoDisneyView = aVar.videoPlayerView;
            Intrinsics.checkNotNullExpressionValue(videoDisneyView, "videoPlayerView");
            n2(videoDisneyView);
            return;
        }
        p80.a aVar7 = this.binding;
        if (aVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar7 = null;
        }
        aVar7.leftBackwardBackground.setVisibility(0);
        p80.a aVar8 = this.binding;
        if (aVar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar8 = null;
        }
        aVar8.rightForwardBackground.setVisibility(0);
        p80.a aVar9 = this.binding;
        if (aVar9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar9 = null;
        }
        aVar9.iconLeftBackward.setVisibility(0);
        p80.a aVar10 = this.binding;
        if (aVar10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar10 = null;
        }
        aVar10.iconRightForward.setVisibility(0);
        g3();
        p80.a aVar11 = this.binding;
        if (aVar11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar11 = null;
        }
        aVar11.iconLeftBackward.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.video.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                w.e3(this.a, view);
            }
        });
        p80.a aVar12 = this.binding;
        if (aVar12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aVar = aVar12;
        }
        aVar.iconRightForward.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.video.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                w.f3(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final po0.i<View> e2(View view) {
        return po0.k.f(new h(view, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void e3(w wVar, View view) {
        view.setContentDescription(wVar.getString(h80.l.video_full_screen_go_backward));
        wVar.i3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void f3(w wVar, View view) {
        view.setContentDescription(wVar.getString(h80.l.video_full_screen_go_forward));
        wVar.h3();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String g2() {
        return com.disney.wdpro.commons.utils.m.a(s2() ? getString(h80.l.cb_videoPlayer_rotation_cue_in_landscape) : getString(h80.l.cb_videoPlayer_rotation_cue_in_portrait));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g3() {
        p80.a aVar = this.binding;
        p80.a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar = null;
        }
        aVar.videoPlayPause.setAlpha(1.0f);
        p80.a aVar3 = this.binding;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar3 = null;
        }
        aVar3.videoTime.setAlpha(1.0f);
        p80.a aVar4 = this.binding;
        if (aVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar4 = null;
        }
        aVar4.videoTotalTime.setAlpha(1.0f);
        p80.a aVar5 = this.binding;
        if (aVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar5 = null;
        }
        aVar5.videoSeekbar.setAlpha(1.0f);
        p80.a aVar6 = this.binding;
        if (aVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar6 = null;
        }
        aVar6.videoCtasWrapper.setAlpha(1.0f);
        p80.a aVar7 = this.binding;
        if (aVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar7 = null;
        }
        aVar7.videoCtasWrapper.setVisibility(0);
        p80.a aVar8 = this.binding;
        if (aVar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar8 = null;
        }
        aVar8.closeVideoButton.setAlpha(1.0f);
        p80.a aVar9 = this.binding;
        if (aVar9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar9 = null;
        }
        aVar9.closeVideoButton.setVisibility(0);
        if (s2()) {
            p80.a aVar10 = this.binding;
            if (aVar10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar10 = null;
            }
            aVar10.ctasLandscapeWrapper.setAlpha(1.0f);
            p80.a aVar11 = this.binding;
            if (aVar11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                aVar2 = aVar11;
            }
            aVar2.ctasLandscapeWrapper.setVisibility(0);
        } else {
            p80.a aVar12 = this.binding;
            if (aVar12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar12 = null;
            }
            aVar12.ctasWrapper.setAlpha(1.0f);
            p80.a aVar13 = this.binding;
            if (aVar13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                aVar2 = aVar13;
            }
            aVar2.ctasWrapper.setVisibility(0);
        }
        a3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h3() {
        if (t2()) {
            Map<String, String> mapQ1 = Q1();
            mapQ1.put("discovery.source", this.analyticsDiscoverySource);
            mapQ1.put("screen.variant", this.analyticsScreenVariant);
            String str = this.mediaTitle;
            p80.a aVar = null;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaTitle");
                str = null;
            }
            mapQ1.put("page.detailname", str);
            h2().b("VideoForward", mapQ1);
            g3();
            p80.a aVar2 = this.binding;
            if (aVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar2 = null;
            }
            aVar2.rightForwardBackground.setVisibility(0);
            if (q2()) {
                p80.a aVar3 = this.binding;
                if (aVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aVar3 = null;
                }
                aVar3.iconLeftBackward.setVisibility(0);
            } else {
                p80.a aVar4 = this.binding;
                if (aVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aVar4 = null;
                }
                aVar4.iconVideoForward.setVisibility(0);
                p80.a aVar5 = this.binding;
                if (aVar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aVar5 = null;
                }
                aVar5.iconLeftBackward.setVisibility(4);
            }
            p80.a aVar6 = this.binding;
            if (aVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar6 = null;
            }
            aVar6.iconRightForward.setVisibility(0);
            p80.a aVar7 = this.binding;
            if (aVar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar7 = null;
            }
            aVar7.leftBackwardBackground.setVisibility(8);
            p80.a aVar8 = this.binding;
            if (aVar8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar8 = null;
            }
            aVar8.iconVideoBackward.setVisibility(8);
            com.disney.wdpro.support.widget.video.m mVar = this.videoMediaStreamPlayable;
            if (mVar != null) {
                if (mVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                    mVar = null;
                }
                com.disney.wdpro.support.widget.video.m mVar2 = this.videoMediaStreamPlayable;
                if (mVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                    mVar2 = null;
                }
                mVar.a(mVar2.getCurrentVideoPosition() + ((long) VIDEO_BACKWARD_FORWARD_TIME_MS));
            }
            if (q2()) {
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
                handler2.postDelayed(runnable2, VIDEO_BACKWARD_FORWARD_HIDE_COMPONENTS_TIME_MS);
            }
            p80.a aVar9 = this.binding;
            if (aVar9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                aVar = aVar9;
            }
            TextView textView = aVar.iconRightForward;
            Intrinsics.checkNotNullExpressionValue(textView, "iconRightForward");
            n2(textView);
        }
    }

    private final boolean i2() {
        p80.a aVar = this.binding;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar = null;
        }
        return aVar.flexSpace.getHeight() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i3() {
        Map<String, String> mapQ1 = Q1();
        g3();
        p80.a aVar = this.binding;
        Handler handler = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar = null;
        }
        aVar.leftBackwardBackground.setVisibility(0);
        p80.a aVar2 = this.binding;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar2 = null;
        }
        aVar2.iconLeftBackward.setVisibility(0);
        if (q2()) {
            p80.a aVar3 = this.binding;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar3 = null;
            }
            aVar3.iconRightForward.setVisibility(0);
        } else {
            p80.a aVar4 = this.binding;
            if (aVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar4 = null;
            }
            aVar4.iconVideoBackward.setVisibility(0);
            p80.a aVar5 = this.binding;
            if (aVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar5 = null;
            }
            aVar5.iconRightForward.setVisibility(4);
        }
        p80.a aVar6 = this.binding;
        if (aVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar6 = null;
        }
        aVar6.rightForwardBackground.setVisibility(8);
        p80.a aVar7 = this.binding;
        if (aVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar7 = null;
        }
        aVar7.iconVideoForward.setVisibility(8);
        com.disney.wdpro.support.widget.video.m mVar = this.videoMediaStreamPlayable;
        if (mVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            mVar = null;
        }
        p80.a aVar8 = this.binding;
        if (aVar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar8 = null;
        }
        aVar8.videoPlayerView.removeCallbacks(this.seekProcessedAction);
        mVar.f();
        mVar.a(mVar.getCurrentVideoPosition() - ((long) VIDEO_BACKWARD_FORWARD_TIME_MS));
        mapQ1.put("discovery.source", this.analyticsDiscoverySource);
        mapQ1.put("screen.variant", this.analyticsScreenVariant);
        String str = this.mediaTitle;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaTitle");
            str = null;
        }
        mapQ1.put("page.detailname", str);
        h2().b("VideoBackward", mapQ1);
        if (q2()) {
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
            handler.postDelayed(runnable2, VIDEO_BACKWARD_FORWARD_HIDE_COMPONENTS_TIME_MS);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initPlayer() {
        j2();
        p80.a aVar = this.binding;
        p80.a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar = null;
        }
        aVar.videoPlayerView.setVisibility(8);
        p80.a aVar3 = this.binding;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aVar2 = aVar3;
        }
        aVar2.imageView.setVisibility(8);
        int i2 = c.$EnumSwitchMapping$0[this.displayConfig.ordinal()];
        if (i2 == 1) {
            U2();
        } else if (i2 != 2) {
            V1(com.disney.wdpro.commons.utils.m.a(getString(h80.l.video_full_screen_error_unavailable, MEDIA)), false);
        } else {
            T2();
        }
    }

    private final void j2() {
        p80.a aVar = this.binding;
        p80.a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar = null;
        }
        aVar.errorAndLoadingBackground.setVisibility(4);
        p80.a aVar3 = this.binding;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar3 = null;
        }
        aVar3.videoErrorMessage.setVisibility(4);
        p80.a aVar4 = this.binding;
        if (aVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar4 = null;
        }
        aVar4.videoRetry.setVisibility(4);
        p80.a aVar5 = this.binding;
        if (aVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar5 = null;
        }
        aVar5.loadingProgress.clearAnimation();
        p80.a aVar6 = this.binding;
        if (aVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aVar2 = aVar6;
        }
        aVar2.loadingProgress.setVisibility(4);
        Y1();
    }

    private final void k2() {
        p80.a aVar = this.binding;
        p80.a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar = null;
        }
        aVar.closedCaptionLandscapeButton.setAlpha(0.0f);
        p80.a aVar3 = this.binding;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aVar2 = aVar3;
        }
        aVar2.closedCaptionLandscapeButton.setVisibility(8);
    }

    private final void l2() {
        p80.a aVar = this.binding;
        p80.a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar = null;
        }
        aVar.closedCaptionButton.setAlpha(0.0f);
        p80.a aVar3 = this.binding;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aVar2 = aVar3;
        }
        aVar2.closedCaptionButton.setVisibility(8);
    }

    private final void l3() {
        p80.a aVar = this.binding;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar = null;
        }
        Object tag = aVar.closedCaptionButton.getTag();
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Boolean");
        m3(!((Boolean) tag).booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m2(View videoProgressCtasView, View videoViewCtas, View closeVideoCta, View videoViewLandscapeCtas) {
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
        if (q2()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        j4.r rVarH0 = j4.r.h0(videoProgressCtasView, com.disney.wdpro.facility.flex.e.ALPHA_PROPERTY_NAME, new float[]{1.0f, 0.0f});
        ExperienceInfo.Config configuration = c2().getConfiguration();
        long activationTimeInMs = 0;
        rVarH0.i0((configuration == null || (videoSection5 = configuration.getVideoSection()) == null || (theaterMode5 = videoSection5.getTheaterMode()) == null) ? 0L : theaterMode5.getActivationTimeInMs());
        rVarH0.c(new g(videoProgressCtasView));
        Intrinsics.checkNotNullExpressionValue(rVarH0, "apply(...)");
        j4.r rVarH1 = j4.r.h0(closeVideoCta, com.disney.wdpro.facility.flex.e.ALPHA_PROPERTY_NAME, new float[]{1.0f, 0.0f});
        ExperienceInfo.Config configuration2 = c2().getConfiguration();
        rVarH1.i0((configuration2 == null || (videoSection4 = configuration2.getVideoSection()) == null || (theaterMode4 = videoSection4.getTheaterMode()) == null) ? 0L : theaterMode4.getActivationTimeInMs());
        rVarH1.c(new d(closeVideoCta));
        Intrinsics.checkNotNullExpressionValue(rVarH1, "apply(...)");
        j4.r rVarH2 = j4.r.h0(videoViewLandscapeCtas, com.disney.wdpro.facility.flex.e.ALPHA_PROPERTY_NAME, new float[]{1.0f, 0.0f});
        ExperienceInfo.Config configuration3 = c2().getConfiguration();
        rVarH2.i0((configuration3 == null || (videoSection3 = configuration3.getVideoSection()) == null || (theaterMode3 = videoSection3.getTheaterMode()) == null) ? 0L : theaterMode3.getActivationTimeInMs());
        rVarH2.c(new f(videoViewLandscapeCtas));
        Intrinsics.checkNotNullExpressionValue(rVarH2, "apply(...)");
        j4.r rVarH3 = j4.r.h0(videoViewCtas, com.disney.wdpro.facility.flex.e.ALPHA_PROPERTY_NAME, new float[]{1.0f, 0.0f});
        ExperienceInfo.Config configuration4 = c2().getConfiguration();
        rVarH3.i0((configuration4 == null || (videoSection2 = configuration4.getVideoSection()) == null || (theaterMode2 = videoSection2.getTheaterMode()) == null) ? 0L : theaterMode2.getActivationTimeInMs());
        rVarH3.c(new e(videoViewCtas));
        Intrinsics.checkNotNullExpressionValue(rVarH3, "apply(...)");
        arrayList.add(rVarH0);
        arrayList.add(rVarH1);
        arrayList.add(rVarH2);
        arrayList.add(rVarH3);
        j4.r[] rVarArr = (j4.r[]) arrayList.toArray(new j4.r[0]);
        j4.f fVar = new j4.f();
        fVar.R((j4.d[]) Arrays.copyOf(rVarArr, rVarArr.length));
        fVar.u(new j4.b());
        ExperienceInfo.Config configuration5 = c2().getConfiguration();
        if (configuration5 != null && (videoSection = configuration5.getVideoSection()) != null && (theaterMode = videoSection.getTheaterMode()) != null) {
            activationTimeInMs = theaterMode.getActivationTimeInMs();
        }
        fVar.V(activationTimeInMs);
        fVar.w();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void m3(boolean show) {
        String string;
        com.disney.wdpro.support.widget.video.m mVar = this.videoMediaStreamPlayable;
        p80.a aVar = null;
        if (mVar != null) {
            if (mVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                mVar = null;
            }
            mVar.c(show);
        }
        if (show) {
            p80.a aVar2 = this.binding;
            if (aVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar2 = null;
            }
            aVar2.closedCaptionButton.setText(getString(h80.l.icon_video_media_player_cc_on_button));
            p80.a aVar3 = this.binding;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar3 = null;
            }
            aVar3.closedCaptionLandscapeButton.setText(getString(h80.l.icon_video_media_player_cc_on_button));
            string = getString(h80.l.video_turn_close_caption_button_off);
        } else {
            p80.a aVar4 = this.binding;
            if (aVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar4 = null;
            }
            aVar4.closedCaptionButton.setText(getString(h80.l.icon_video_media_player_cc_off_button));
            p80.a aVar5 = this.binding;
            if (aVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar5 = null;
            }
            aVar5.closedCaptionLandscapeButton.setText(getString(h80.l.icon_video_media_player_cc_off_button));
            string = getString(h80.l.video_turn_close_caption_button_on);
        }
        Intrinsics.checkNotNull(string);
        p80.a aVar6 = this.binding;
        if (aVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar6 = null;
        }
        com.disney.wdpro.facility.flex.b.C(aVar6.closedCaptionButton, string);
        p80.a aVar7 = this.binding;
        if (aVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aVar = aVar7;
        }
        aVar.closedCaptionButton.setTag(Boolean.valueOf(show));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n2(View view) {
        if (q2()) {
            return;
        }
        view.removeCallbacks(this.hideAction);
        view.postDelayed(this.hideAction, VIDEO_BACKWARD_FORWARD_HIDE_COMPONENTS_TIME_MS);
    }

    private final void n3(View view, final String action, final String ctaText, final String ctaDeepLinkUrl) {
        com.disney.wdpro.facility.flex.b.C(view, ctaText);
        view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.video.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                w.o3(this.a, ctaText, action, ctaDeepLinkUrl, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v2, types: [android.content.Context, com.disney.wdpro.support.video.w, com.disney.wdpro.support.widget.video.e] */
    public final void o2() {
        final w wVar;
        ?? r9;
        com.disney.wdpro.support.widget.video.b bVar;
        com.disney.wdpro.facility.flex.b bVar2 = this.accessibilityUtil;
        p80.a aVar = null;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("accessibilityUtil");
            bVar2 = null;
        }
        if (bVar2.z()) {
            wVar = this;
        } else {
            p80.a aVar2 = this.binding;
            if (aVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar2 = null;
            }
            ConstraintLayout constraintLayout = aVar2.mediaPlayerWrapper;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "mediaPlayerWrapper");
            p80.a aVar3 = this.binding;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar3 = null;
            }
            ConstraintLayout constraintLayout2 = aVar3.uiContainer;
            Intrinsics.checkNotNullExpressionValue(constraintLayout2, "uiContainer");
            p80.a aVar4 = this.binding;
            if (aVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar4 = null;
            }
            ConstraintLayout constraintLayout3 = aVar4.buttonsWrapper;
            Intrinsics.checkNotNullExpressionValue(constraintLayout3, "buttonsWrapper");
            p80.a aVar5 = this.binding;
            if (aVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar5 = null;
            }
            ConstraintLayout constraintLayout4 = aVar5.ctasWrapper;
            Intrinsics.checkNotNullExpressionValue(constraintLayout4, "ctasWrapper");
            p80.a aVar6 = this.binding;
            if (aVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar6 = null;
            }
            View view = aVar6.gradientVw;
            Intrinsics.checkNotNullExpressionValue(view, "gradientVw");
            r9 = this;
            com.disney.wdpro.support.widget.video.j jVar = new com.disney.wdpro.support.widget.video.j(constraintLayout, constraintLayout2, constraintLayout3, constraintLayout4, view, r9, s2());
            r9.swipeToCloseHelper = jVar;
            com.disney.wdpro.support.widget.video.b bVar3 = r9.leftAreaTouchDelegate;
            if (bVar3 != null) {
                p80.a aVar7 = r9.binding;
                if (aVar7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aVar7 = null;
                }
                aVar7.leftTap.setOnTouchListener(new com.disney.wdpro.support.widget.video.c(r9, bVar3, jVar));
            }
            com.disney.wdpro.support.widget.video.j jVar2 = r9.swipeToCloseHelper;
            wVar = r9;
            if (jVar2 != null && (bVar = r9.rightAreaTouchDelegate) != null) {
                p80.a aVar8 = r9.binding;
                if (aVar8 == null) {
                    wVar = r9;
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aVar8 = null;
                }
                wVar = r9;
                aVar8.rightTap.setOnTouchListener(new com.disney.wdpro.support.widget.video.c(r9, bVar, jVar2));
                wVar = r9;
            }
        }
        wVar = r9;
        p80.a aVar9 = wVar.binding;
        if (aVar9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aVar = aVar9;
        }
        aVar.videoPlayerView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.video.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                w.p2(this.a, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void o3(w wVar, String str, String str2, String str3, View view) {
        Map<String, String> mapQ1 = wVar.Q1();
        mapQ1.put("screen.variant", str);
        String str4 = wVar.mediaTitle;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaTitle");
            str4 = null;
        }
        mapQ1.put("page.detailname", str4);
        mapQ1.put("imageorder", wVar.w2());
        if (Intrinsics.areEqual(str2, "VideoContentButton1")) {
            mapQ1.put("link.type", "Button1:" + str);
        } else if (Intrinsics.areEqual(str2, "VideoContentButton2")) {
            mapQ1.put("link.type", "Button2:" + str);
        }
        if (wVar.hasVideoMaxProgress) {
            mapQ1.put("&&events", "event183");
        }
        wVar.h2().b(str2, mapQ1);
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) wVar).navigator;
        Context applicationContext = wVar.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        cVar.t(q0.a(applicationContext, str3)).navigate();
        if (((com.disney.wdpro.commons.d) wVar).navigator.i(String.valueOf(com.disney.wdpro.commons.d.REQUEST_SIGNIN)) == null) {
            wVar.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p2(w wVar, View view) {
        wVar.accessibilityFirstPlay = false;
        if (wVar.d2()) {
            wVar.r3(true);
        } else {
            wVar.r3(wVar.v2());
        }
        wVar.g3();
        Intrinsics.checkNotNull(view);
        wVar.n2(view);
    }

    private final void p3() {
        Map<String, String> mapQ1 = Q1();
        mapQ1.put("discovery.source", this.analyticsDiscoverySource);
        mapQ1.put("screen.variant", this.analyticsScreenVariant);
        String str = this.mediaTitle;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaTitle");
            str = null;
        }
        mapQ1.put("page.detailname", str);
        h2().b("ClosedCaptioning", mapQ1);
    }

    private final boolean q2() {
        com.disney.wdpro.facility.flex.b bVar = this.accessibilityUtil;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("accessibilityUtil");
            bVar = null;
        }
        return bVar.z();
    }

    private final void q3() {
        if (this.displayConfig != b.VIDEO) {
            return;
        }
        Map<String, String> mapQ1 = Q1();
        String str = this.mediaTitle;
        com.disney.wdpro.support.widget.video.m mVar = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaTitle");
            str = null;
        }
        mapQ1.put("page.detailname", str);
        com.disney.wdpro.support.widget.video.m mVar2 = this.videoMediaStreamPlayable;
        if (mVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            mVar2 = null;
        }
        long videoDuration = mVar2.getVideoDuration() / 1000;
        com.disney.wdpro.support.widget.video.m mVar3 = this.videoMediaStreamPlayable;
        if (mVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
        } else {
            mVar = mVar3;
        }
        long currentVideoPosition = mVar.getCurrentVideoPosition() / 1000;
        mapQ1.put("event43", String.valueOf(videoDuration));
        int i2 = videoDuration > 0 ? (int) ((currentVideoPosition * ((long) 100)) / videoDuration) : 0;
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (i2 >= 25) {
            listCreateListBuilder.add("event181");
        }
        if (i2 >= 50) {
            listCreateListBuilder.add("event182");
        }
        if (i2 >= VIDEO_MAX_PROGRESS) {
            listCreateListBuilder.add("event183");
        }
        mapQ1.put("&&events", CollectionsKt.joinToString$default(CollectionsKt.build(listCreateListBuilder), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        mapQ1.put("event237", String.valueOf(i2));
        h2().b("VideoProgress", mapQ1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean r2() {
        Object systemService = getSystemService("captioning");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.CaptioningManager");
        return ((CaptioningManager) systemService).isEnabled();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void r3(boolean isPlaying) {
        String string = isPlaying ? getString(h80.l.video_full_screen_view_pause_status) : getString(h80.l.video_full_screen_view_play_status);
        Intrinsics.checkNotNull(string);
        p80.a aVar = this.binding;
        String str = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar = null;
        }
        LottieAnimationView lottieAnimationView = aVar.videoPlayerView;
        Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "videoPlayerView");
        String string2 = getString(h80.l.video_full_screen_view_media_video);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = getString(h80.l.video_full_screen_view_action, string);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        if (this.displayConfig == b.IMAGE) {
            string2 = getString(h80.l.video_full_screen_view_media_image);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            p80.a aVar2 = this.binding;
            if (aVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar2 = null;
            }
            lottieAnimationView = aVar2.imageView;
            Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "imageView");
            string3 = EMPTY_STRING;
        }
        int i2 = h80.l.video_full_screen_view;
        String str2 = this.mediaTitle;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaTitle");
        } else {
            str = str2;
        }
        com.disney.wdpro.facility.flex.b.C(lottieAnimationView, getString(i2, string2, str, string3));
    }

    private final boolean s2() {
        return getResources().getConfiguration().orientation == 2;
    }

    private final void s3() {
        final w wVar;
        com.disney.wdpro.support.widget.video.m mVar = this.videoMediaStreamPlayable;
        p80.a aVar = null;
        if (mVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            mVar = null;
        }
        this.videoLastKnownPosition = mVar.getCurrentVideoPosition();
        mVar.k(this.updateProgressAction, 13L);
        final long j2 = this.videoLastKnownPosition;
        p80.a aVar2 = this.binding;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar2 = null;
        }
        aVar2.videoTime.setText(T1(this.videoLastKnownPosition));
        p80.a aVar3 = this.binding;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar3 = null;
        }
        aVar3.videoTotalTime.setText(T1(mVar.getVideoDuration()));
        p80.a aVar4 = this.binding;
        if (aVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar4 = null;
        }
        aVar4.videoSeekbar.setProgress((int) j2);
        this.videoDurationInSecs = mVar.getVideoDuration() / 1000;
        if (mVar.getVideoDuration() > 0) {
            if ((((long) 100) * j2) / this.videoDurationInSecs >= 75) {
                this.hasVideoMaxProgress = true;
            }
            com.disney.wdpro.facility.flex.b bVar = this.accessibilityUtil;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("accessibilityUtil");
                bVar = null;
            }
            if (bVar.z() && this.accessibilityFirstPlay) {
                r3(v2());
            }
            final long videoDuration = mVar.getVideoDuration() - this.videoLastKnownPosition;
            p80.a aVar5 = this.binding;
            if (aVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar5 = null;
            }
            AppCompatSeekBar appCompatSeekBar = aVar5.videoSeekbar;
            Intrinsics.checkNotNullExpressionValue(appCompatSeekBar, "videoSeekbar");
            S2(appCompatSeekBar, j2);
            p80.a aVar6 = this.binding;
            if (aVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar6 = null;
            }
            TextView textView = aVar6.videoTime;
            Intrinsics.checkNotNullExpressionValue(textView, "videoTime");
            wVar = this;
            wVar.R2(textView, j2, videoDuration);
            p80.a aVar7 = wVar.binding;
            if (aVar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar7 = null;
            }
            TextView textView2 = aVar7.videoTotalTime;
            Intrinsics.checkNotNullExpressionValue(textView2, "videoTotalTime");
            wVar.R2(textView2, j2, videoDuration);
            if (wVar.q2()) {
                p80.a aVar8 = wVar.binding;
                if (aVar8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aVar8 = null;
                }
                aVar8.videoSeekbar.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.video.j
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        w.t3(this.a, j2, view);
                    }
                });
                p80.a aVar9 = wVar.binding;
                if (aVar9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aVar9 = null;
                }
                aVar9.videoTime.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.video.k
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        w.u3(this.a, j2, videoDuration, view);
                    }
                });
                p80.a aVar10 = wVar.binding;
                if (aVar10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aVar10 = null;
                }
                TextView textView3 = aVar10.videoTotalTime;
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.disney.wdpro.support.video.l
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        w.v3(this.a, j2, videoDuration, view);
                    }
                };
                wVar = wVar;
                textView3.setOnClickListener(onClickListener);
            }
        } else {
            wVar = this;
        }
        p80.a aVar11 = wVar.binding;
        if (aVar11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aVar = aVar11;
        }
        aVar.videoSeekbar.setOnSeekBarChangeListener(wVar.new p());
    }

    private final boolean t2() {
        com.disney.wdpro.support.widget.video.m mVar = this.videoMediaStreamPlayable;
        if (mVar == null) {
            return false;
        }
        com.disney.wdpro.support.widget.video.m mVar2 = null;
        if (mVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            mVar = null;
        }
        long currentVideoPosition = mVar.getCurrentVideoPosition();
        com.disney.wdpro.support.widget.video.m mVar3 = this.videoMediaStreamPlayable;
        if (mVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            mVar3 = null;
        }
        boolean z = currentVideoPosition + ((long) VIDEO_BACKWARD_FORWARD_TIME_MS) < mVar3.getVideoDuration();
        com.disney.wdpro.support.widget.video.m mVar4 = this.videoMediaStreamPlayable;
        if (mVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
        } else {
            mVar2 = mVar4;
        }
        return !mVar2.d() && z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t3(w wVar, long j2, View view) {
        p80.a aVar = wVar.binding;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar = null;
        }
        TextView textView = aVar.videoTime;
        Intrinsics.checkNotNullExpressionValue(textView, "videoTime");
        wVar.S2(textView, j2);
    }

    private final boolean u2(String url) {
        return Patterns.WEB_URL.matcher(url).matches() || StringsKt.startsWith$default(url, "asset:///", false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u3(w wVar, long j2, long j3, View view) {
        p80.a aVar = wVar.binding;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar = null;
        }
        TextView textView = aVar.videoTime;
        Intrinsics.checkNotNullExpressionValue(textView, "videoTime");
        wVar.R2(textView, j2, j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean v2() {
        com.disney.wdpro.support.widget.video.m mVar = this.videoMediaStreamPlayable;
        if (mVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            mVar = null;
        }
        return mVar.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v3(w wVar, long j2, long j3, View view) {
        p80.a aVar = wVar.binding;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar = null;
        }
        TextView textView = aVar.videoTotalTime;
        Intrinsics.checkNotNullExpressionValue(textView, "videoTotalTime");
        wVar.R2(textView, j2, j3);
    }

    private final String w2() {
        boolean z = this.isPrimaryCTAShowing;
        if (z && this.isSecondaryCTAShowing) {
            return VIDEO_SECONDARY_CTA_ON_SCREEN;
        }
        return z ? VIDEO_PRIMARY_CTA_ON_SCREEN : "none";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w3(w wVar) {
        wVar.s3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l1 x2(w wVar, Integer num, View view, l1 l1Var) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(l1Var, "insets");
        m4.e eVar = defaultInsets;
        if (eVar == null) {
            return l1Var;
        }
        boolean zS2 = wVar.s2();
        view.setPadding(zS2 ? eVar.b : 0, (num != null && num.intValue() == 0) ? eVar.b : 0, zS2 ? eVar.b : 0, (num != null && num.intValue() == 2) ? eVar.b : 0);
        return l1.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void x3(View muteView, boolean isMuted) {
        String string = isMuted ? getString(h80.l.video_full_screen_volume_on_status) : getString(h80.l.video_full_screen_volume_off_status);
        Intrinsics.checkNotNull(string);
        com.disney.wdpro.facility.flex.b.C(muteView, string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l1 y2(View view, l1 l1Var) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(l1Var, "insets");
        m4.e eVarG = defaultInsets;
        if (eVarG == null) {
            eVarG = l1Var.g(l1.r.i());
            defaultInsets = eVarG;
            Intrinsics.checkNotNullExpressionValue(eVarG, "also(...)");
        }
        defaultInsets = eVarG;
        return l1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void y3(View view, boolean isPlaying) {
        String string = isPlaying ? getString(h80.l.video_full_screen_view_pause_status) : getString(h80.l.video_full_screen_view_play_status);
        Intrinsics.checkNotNull(string);
        com.disney.wdpro.facility.flex.b.C(view, string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z2(w wVar) {
        p80.a aVar = wVar.binding;
        p80.a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar = null;
        }
        ConstraintLayout constraintLayout = aVar.videoCtasWrapper;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "videoCtasWrapper");
        p80.a aVar3 = wVar.binding;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar3 = null;
        }
        ConstraintLayout constraintLayout2 = aVar3.ctasWrapper;
        Intrinsics.checkNotNullExpressionValue(constraintLayout2, "ctasWrapper");
        p80.a aVar4 = wVar.binding;
        if (aVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar4 = null;
        }
        TextView textView = aVar4.closeVideoButton;
        Intrinsics.checkNotNullExpressionValue(textView, "closeVideoButton");
        p80.a aVar5 = wVar.binding;
        if (aVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aVar2 = aVar5;
        }
        ConstraintLayout constraintLayout3 = aVar2.ctasLandscapeWrapper;
        Intrinsics.checkNotNullExpressionValue(constraintLayout3, "ctasLandscapeWrapper");
        wVar.m2(constraintLayout, constraintLayout2, textView, constraintLayout3);
    }

    @Override // com.disney.wdpro.support.widget.video.e
    public void D() {
        if (this.displayConfig == b.VIDEO) {
            com.disney.wdpro.support.widget.video.m mVar = this.videoMediaStreamPlayable;
            if (mVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                mVar = null;
            }
            mVar.play();
        }
    }

    @Override // com.disney.wdpro.support.widget.video.e
    public void D0() {
        if (this.displayConfig != b.VIDEO || s2()) {
            return;
        }
        com.disney.wdpro.support.widget.video.m mVar = this.videoMediaStreamPlayable;
        if (mVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            mVar = null;
        }
        mVar.pause();
    }

    @Override // com.disney.wdpro.support.widget.video.e
    public void P() {
        if (s2()) {
            return;
        }
        Z1(true);
    }

    @NotNull
    public final oo.j c2() {
        oo.j jVar = this.experienceRepository;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("experienceRepository");
        return null;
    }

    public boolean displayNetworkErrorBanners() {
        return false;
    }

    @NotNull
    public final com.disney.wdpro.commons.monitor.v f2() {
        com.disney.wdpro.commons.monitor.v vVar = this.reachabilityMonitor;
        if (vVar != null) {
            return vVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("reachabilityMonitor");
        return null;
    }

    @NotNull
    public final a0 h2() {
        a0 a0Var = this.videoPlayerDelegate;
        if (a0Var != null) {
            return a0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("videoPlayerDelegate");
        return null;
    }

    @NotNull
    public final CTA j3(@NotNull CtaDTO ctaDTO) {
        Intrinsics.checkNotNullParameter(ctaDTO, "<this>");
        ColorsDTO defaultColors = ctaDTO.getDefaultColors();
        ColorsDTO filledColors = ctaDTO.getFilledColors();
        ColorsDTO defaultColors2 = ctaDTO.getDefaultColors();
        String title = ctaDTO.getTitle();
        if (title == null) {
            title = EMPTY_STRING;
        }
        Text text = new Text(title, null, null, null, null, null, 62, null);
        Action.DeepLink deepLink = new Action.DeepLink(EMPTY_STRING, null, null, 6, null);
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

    @NotNull
    public final CTA k3(@NotNull CtaDTO ctaDTO, @NotNull String str, @NotNull String str2) {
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

    public void onBackPressed() {
        N2(false);
        super/*androidx.activity.s*/.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        final Integer numValueOf;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super/*androidx.appcompat.app.d*/.onConfigurationChanged(newConfig);
        int i2 = newConfig.orientation;
        com.disney.wdpro.support.widget.video.j jVar = this.swipeToCloseHelper;
        if (jVar != null) {
            jVar.n(s2());
        }
        p80.a aVar = null;
        if (Build.VERSION.SDK_INT >= 30) {
            Display display = getDisplay();
            numValueOf = display != null ? Integer.valueOf(display.getRotation()) : null;
        } else {
            numValueOf = Integer.valueOf(getWindowManager().getDefaultDisplay().getRotation());
        }
        p80.a aVar2 = this.binding;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar2 = null;
        }
        r0.A0(aVar2.getRoot(), new d0() { // from class: com.disney.wdpro.support.video.f
            public final l1 a(View view, l1 l1Var) {
                return w.x2(this.a, numValueOf, view, l1Var);
            }
        });
        Map<String, String> mapQ1 = Q1();
        if (i2 == 2) {
            this.analyticsScreenVariant = VIDEO_LANDSCAPE;
            mapQ1.put("screen.variant", VIDEO_LANDSCAPE);
            p80.a aVar3 = this.binding;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar3 = null;
            }
            aVar3.videoPopUpMessage.setText(g2());
            p80.a aVar4 = this.binding;
            if (aVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar4 = null;
            }
            aVar4.videoVolumeLandscape.setVisibility(0);
            p80.a aVar5 = this.binding;
            if (aVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar5 = null;
            }
            aVar5.videoVolume.setVisibility(8);
            p80.a aVar6 = this.binding;
            if (aVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar6 = null;
            }
            aVar6.closedCaptionLandscapeButton.setVisibility(W2() ? 0 : 8);
            p80.a aVar7 = this.binding;
            if (aVar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar7 = null;
            }
            aVar7.closedCaptionButton.setVisibility(8);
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
            P2(str, str2);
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
            Q2(str3, str4);
            if (this.isPrimaryLandscapeCTAShowing) {
                p80.a aVar8 = this.binding;
                if (aVar8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aVar8 = null;
                }
                aVar8.videoDetailLandscapePrimaryButton.setVisibility(0);
                p80.a aVar9 = this.binding;
                if (aVar9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aVar9 = null;
                }
                aVar9.videoDetailPrimaryButton.setVisibility(8);
            } else if (this.isSecondaryLandscapeCTAShowing) {
                p80.a aVar10 = this.binding;
                if (aVar10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aVar10 = null;
                }
                aVar10.videoDetailLandscapeSecondaryButton.setVisibility(0);
                p80.a aVar11 = this.binding;
                if (aVar11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aVar11 = null;
                }
                aVar11.videoDetailSecondaryButton.setVisibility(8);
            }
            p80.a aVar12 = this.binding;
            if (aVar12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                aVar = aVar12;
            }
            aVar.videoCtasWrapper.setPadding((int) f0.h(40, this), (int) f0.h(0, this), (int) f0.h(40, this), (int) f0.h(10, this));
            a3();
            return;
        }
        this.analyticsScreenVariant = VIDEO_PORTRAIT;
        mapQ1.put("screen.variant", VIDEO_PORTRAIT);
        p80.a aVar13 = this.binding;
        if (aVar13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar13 = null;
        }
        aVar13.videoPopUpMessage.setText(g2());
        p80.a aVar14 = this.binding;
        if (aVar14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar14 = null;
        }
        aVar14.videoVolumeLandscape.setVisibility(8);
        p80.a aVar15 = this.binding;
        if (aVar15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar15 = null;
        }
        aVar15.videoVolume.setVisibility(0);
        p80.a aVar16 = this.binding;
        if (aVar16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar16 = null;
        }
        aVar16.closedCaptionLandscapeButton.setVisibility(8);
        p80.a aVar17 = this.binding;
        if (aVar17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar17 = null;
        }
        aVar17.closedCaptionButton.setVisibility(0);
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
        P2(str5, str6);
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
        Q2(str7, str8);
        if (this.isPrimaryCTAShowing) {
            p80.a aVar18 = this.binding;
            if (aVar18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar18 = null;
            }
            aVar18.videoDetailLandscapePrimaryButton.setVisibility(8);
            p80.a aVar19 = this.binding;
            if (aVar19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar19 = null;
            }
            aVar19.videoDetailPrimaryButton.setVisibility(0);
        } else if (this.isSecondaryCTAShowing) {
            p80.a aVar20 = this.binding;
            if (aVar20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar20 = null;
            }
            aVar20.videoDetailLandscapeSecondaryButton.setVisibility(8);
            p80.a aVar21 = this.binding;
            if (aVar21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar21 = null;
            }
            aVar21.videoDetailSecondaryButton.setVisibility(0);
        }
        p80.a aVar22 = this.binding;
        if (aVar22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aVar = aVar22;
        }
        aVar.videoCtasWrapper.setPadding((int) f0.h(10, this), (int) f0.h(0, this), (int) f0.h(10, this), (int) f0.h(10, this));
        a3();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        VideoPlayer videoSection;
        VideoPlayer videoSection2;
        VideoPlayer videoSection3;
        VideoProgressBar progressBar;
        VideoPlayer videoSection4;
        VideoProgressBar progressBar2;
        VideoPlayer videoSection5;
        VideoProgressBar progressBar3;
        super.onCreate(savedInstanceState);
        p80.a aVarC = p80.a.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(aVarC, "inflate(...)");
        this.binding = aVarC;
        String backgroundColor = null;
        if (aVarC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVarC = null;
        }
        ConstraintLayout constraintLayoutB = aVarC.getRoot();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutB, "getRoot(...)");
        setContentView(constraintLayoutB);
        p80.a aVar = this.binding;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar = null;
        }
        r0.A0(aVar.getRoot(), new d0() { // from class: com.disney.wdpro.support.video.c
            public final l1 a(View view, l1 l1Var) {
                return w.y2(view, l1Var);
            }
        });
        this.hideAction = new Runnable() { // from class: com.disney.wdpro.support.video.n
            @Override // java.lang.Runnable
            public final void run() {
                w.z2(this.a);
            }
        };
        this.runnableHideLeft = new Runnable() { // from class: com.disney.wdpro.support.video.o
            @Override // java.lang.Runnable
            public final void run() {
                w.B2(this.a);
            }
        };
        this.runnableHideRight = new Runnable() { // from class: com.disney.wdpro.support.video.p
            @Override // java.lang.Runnable
            public final void run() {
                w.C2(this.a);
            }
        };
        this.leftAreaTouchDelegate = new k();
        this.rightAreaTouchDelegate = new l();
        p80.a aVar2 = this.binding;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar2 = null;
        }
        aVar2.uiContainer.getViewTreeObserver().addOnPreDrawListener(new m());
        p80.a aVar3 = this.binding;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar3 = null;
        }
        VideoDisneyView videoDisneyView = aVar3.videoPlayerView;
        Intrinsics.checkNotNull(videoDisneyView, "null cannot be cast to non-null type com.disney.wdpro.support.widget.video.VideoMediaStreamPlayable");
        this.videoMediaStreamPlayable = videoDisneyView;
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        J2(intent);
        com.disney.wdpro.facility.flex.b bVarU = com.disney.wdpro.facility.flex.b.u(this);
        Intrinsics.checkNotNullExpressionValue(bVarU, "getInstance(...)");
        this.accessibilityUtil = bVarU;
        getWindow().addFlags(128);
        p80.a aVar4 = this.binding;
        if (aVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar4 = null;
        }
        aVar4.uiContainer.setBackground(new ColorDrawable(-16777216));
        this.handler = new Handler();
        Object systemService = getSystemService("audio");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.audioManager = (AudioManager) systemService;
        Handler handler = this.handler;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handler");
            handler = null;
        }
        n nVar = new n(handler);
        this.volumeContentObserver = nVar;
        getApplicationContext().getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, nVar);
        p80.a aVar5 = this.binding;
        if (aVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar5 = null;
        }
        aVar5.closedCaptionButton.setTag(Boolean.FALSE);
        p80.a aVar6 = this.binding;
        if (aVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar6 = null;
        }
        aVar6.closeVideoButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.video.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                w.D2(this.a, view);
            }
        });
        p80.a aVar7 = this.binding;
        if (aVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar7 = null;
        }
        aVar7.videoTime.setText(T1(0L));
        p80.a aVar8 = this.binding;
        if (aVar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar8 = null;
        }
        aVar8.videoTotalTime.setText(T1(0L));
        p80.a aVar9 = this.binding;
        if (aVar9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar9 = null;
        }
        aVar9.videoSeekbar.setProgress(0);
        p80.a aVar10 = this.binding;
        if (aVar10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar10 = null;
        }
        Drawable thumb = aVar10.videoSeekbar.getThumb();
        ExperienceInfo.Config configuration = c2().getConfiguration();
        thumb.setTint(f0.d(this, (configuration == null || (videoSection5 = configuration.getVideoSection()) == null || (progressBar3 = videoSection5.getProgressBar()) == null) ? null : progressBar3.getDotColor(), h80.c.video_full_screen_default_background_color));
        p80.a aVar11 = this.binding;
        if (aVar11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar11 = null;
        }
        Drawable progressDrawable = aVar11.videoSeekbar.getProgressDrawable();
        ExperienceInfo.Config configuration2 = c2().getConfiguration();
        progressDrawable.setTint(f0.d(this, (configuration2 == null || (videoSection4 = configuration2.getVideoSection()) == null || (progressBar2 = videoSection4.getProgressBar()) == null) ? null : progressBar2.getBackgroundColor(), h80.c.video_full_screen_default_background_color));
        p80.a aVar12 = this.binding;
        if (aVar12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar12 = null;
        }
        AppCompatSeekBar appCompatSeekBar = aVar12.videoSeekbar;
        ExperienceInfo.Config configuration3 = c2().getConfiguration();
        appCompatSeekBar.setProgressTintList(ColorStateList.valueOf(f0.d(this, (configuration3 == null || (videoSection3 = configuration3.getVideoSection()) == null || (progressBar = videoSection3.getProgressBar()) == null) ? null : progressBar.getFillColor(), h80.c.video_full_screen_default_background_color)));
        p80.a aVar13 = this.binding;
        if (aVar13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar13 = null;
        }
        ProgressBar progressBar4 = aVar13.volumeProgressBar;
        AudioManager audioManager = this.audioManager;
        if (audioManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioManager");
            audioManager = null;
        }
        progressBar4.setMax(audioManager.getStreamMaxVolume(3));
        p80.a aVar14 = this.binding;
        if (aVar14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar14 = null;
        }
        aVar14.videoRetry.setText(com.disney.wdpro.commons.utils.m.a(getString(h80.l.video_full_screen_retry_message)));
        p80.a aVar15 = this.binding;
        if (aVar15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar15 = null;
        }
        TextView textView = aVar15.videoRetry;
        p80.a aVar16 = this.binding;
        if (aVar16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar16 = null;
        }
        textView.setPaintFlags(aVar16.videoRetry.getPaintFlags() | 8);
        p80.a aVar17 = this.binding;
        if (aVar17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar17 = null;
        }
        aVar17.videoRetry.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.video.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                w.E2(this.a, view);
            }
        });
        p80.a aVar18 = this.binding;
        if (aVar18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar18 = null;
        }
        aVar18.closedCaptionButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.video.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                w.F2(this.a, view);
            }
        });
        p80.a aVar19 = this.binding;
        if (aVar19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar19 = null;
        }
        aVar19.closedCaptionLandscapeButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.video.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                w.G2(this.a, view);
            }
        });
        p80.a aVar20 = this.binding;
        if (aVar20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar20 = null;
        }
        r0.n0(aVar20.closeVideoButton, new i());
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new j(null), 3, (Object) null);
        p80.a aVar21 = this.binding;
        if (aVar21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar21 = null;
        }
        aVar21.videoVolume.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.video.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                w.H2(this.a, view);
            }
        });
        p80.a aVar22 = this.binding;
        if (aVar22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar22 = null;
        }
        aVar22.videoVolumeLandscape.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.video.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                w.A2(this.a, view);
            }
        });
        String strA = com.disney.wdpro.commons.utils.m.a(getString(h80.l.cb_videoPlayer_rotation_cue_icon));
        if (h2().f() && strA.length() > 0) {
            c3(strA);
        }
        com.disney.wdpro.support.widget.video.m mVar = this.videoMediaStreamPlayable;
        if (mVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            mVar = null;
        }
        ExperienceInfo.Config configuration4 = c2().getConfiguration();
        mVar.h(f0.d(this, (configuration4 == null || (videoSection2 = configuration4.getVideoSection()) == null) ? null : videoSection2.getBackgroundColor(), h80.c.video_full_screen_default_background_color));
        com.disney.wdpro.support.widget.video.m mVar2 = this.videoMediaStreamPlayable;
        if (mVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            mVar2 = null;
        }
        ExperienceInfo.Config configuration5 = c2().getConfiguration();
        if (configuration5 != null && (videoSection = configuration5.getVideoSection()) != null) {
            backgroundColor = videoSection.getBackgroundColor();
        }
        mVar2.i(f0.d(this, backgroundColor, h80.c.video_full_screen_default_background_color));
        g3();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDestroy() {
        super/*androidx.appcompat.app.d*/.onDestroy();
        ContentObserver contentObserver = this.volumeContentObserver;
        if (contentObserver != null) {
            getApplicationContext().getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.facility.flex.q
    public void onError(@Nullable Exception e2) {
        p80.a aVar = this.binding;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar = null;
        }
        aVar.imageView.setBackgroundColor(getResources().getColor(h80.c.video_view_loader_background));
        if (f2().s().b()) {
            V1(com.disney.wdpro.commons.utils.m.a(getString(h80.l.video_full_screen_error_unavailable, IMAGE)), false);
        } else {
            V1(com.disney.wdpro.commons.utils.m.a(getString(h80.l.video_full_screen_error_weak_or_no_internet_connection_message)), true);
        }
    }

    public boolean onKeyDown(int keyCode, @Nullable KeyEvent event) {
        AudioManager audioManager = this.audioManager;
        if (audioManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioManager");
            audioManager = null;
        }
        int streamVolume = audioManager.getStreamVolume(3);
        if (keyCode == 24) {
            R1(streamVolume + 1);
            return true;
        }
        if (keyCode != 25) {
            return super/*androidx.appcompat.app.d*/.onKeyDown(keyCode, event);
        }
        R1(streamVolume - 1);
        return true;
    }

    @Override // com.disney.wdpro.support.widget.video.l
    public void onLoadingChanged(boolean isLoading) {
        if (!isLoading || this.isVideoOnBackground) {
            h2().g();
        } else {
            h2().c();
        }
    }

    protected void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        K2();
        J2(intent);
        this.videoLastKnownPosition = -9223372036854775807L;
        com.disney.wdpro.support.widget.video.m mVar = this.videoMediaStreamPlayable;
        if (mVar != null) {
            com.disney.wdpro.facility.flex.b bVar = null;
            if (mVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                mVar = null;
            }
            com.disney.wdpro.facility.flex.b bVar2 = this.accessibilityUtil;
            if (bVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("accessibilityUtil");
            } else {
                bVar = bVar2;
            }
            mVar.b(!bVar.z());
        }
        initPlayer();
        this.analyticsDiscoverySource = VIDEO_PUSH;
        Map<String, String> mapQ1 = Q1();
        mapQ1.put("discovery.source", this.analyticsDiscoverySource);
        a0 a0VarH2 = h2();
        String name = getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        a0VarH2.d("content/InAppVideo", name, mapQ1);
    }

    protected void onPause() {
        super.onPause();
        if (h6.q0.a <= 23) {
            K2();
        }
        this.isVideoOnBackground = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.support.widget.video.l
    public void onPlaybackError() {
        Map<String, String> mapQ1 = Q1();
        mapQ1.put("discovery.source", this.analyticsDiscoverySource);
        mapQ1.put("screen.variant", this.analyticsScreenVariant);
        com.disney.wdpro.commons.monitor.v.c cVarS = f2().s();
        if (cVarS == null || !cVarS.b()) {
            h2().b("ErrorNetwork", mapQ1);
            V1(com.disney.wdpro.commons.utils.m.a(getString(h80.l.video_full_screen_error_weak_or_no_internet_connection_message)), true);
        } else {
            h2().b("ErrorVideo", mapQ1);
            V1(com.disney.wdpro.commons.utils.m.a(getString(h80.l.video_full_screen_error_unavailable, VIDEO)), false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onResume() {
        super.onResume();
        setVolumeControlStream(3);
        if (h6.q0.a <= 23) {
            initPlayer();
        }
        p80.a aVar = null;
        if (this.isVideoOnBackground) {
            I2();
            p80.a aVar2 = this.binding;
            if (aVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar2 = null;
            }
            aVar2.videoPlayPause.setText(getString(h80.l.icon_video_media_player_play_button));
            p80.a aVar3 = this.binding;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                aVar = aVar3;
            }
            TextView textView = aVar.videoPlayPause;
            Intrinsics.checkNotNullExpressionValue(textView, "videoPlayPause");
            y3(textView, false);
        } else {
            com.disney.wdpro.support.widget.video.m mVar = this.videoMediaStreamPlayable;
            if (mVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                mVar = null;
            }
            mVar.play();
            p80.a aVar4 = this.binding;
            if (aVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar4 = null;
            }
            aVar4.videoPlayPause.setText(getString(h80.l.icon_video_media_player_pause_button));
            p80.a aVar5 = this.binding;
            if (aVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                aVar = aVar5;
            }
            TextView textView2 = aVar.videoPlayPause;
            Intrinsics.checkNotNullExpressionValue(textView2, "videoPlayPause");
            y3(textView2, true);
        }
        d3();
    }

    @Override // com.disney.wdpro.support.widget.video.l
    public void onSeekProcessed() {
        p80.a aVar = this.binding;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar = null;
        }
        aVar.videoPlayerView.postDelayed(this.seekProcessedAction, PROCESS_TAP_DELAY_IN_MS);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onStart() {
        super.onStart();
        if (h6.q0.a > 23) {
            initPlayer();
        }
        S1();
        n1 n1VarB = f1.b(getWindow(), getWindow().getDecorView());
        Intrinsics.checkNotNullExpressionValue(n1VarB, "getInsetsController(...)");
        n1VarB.a(l1.r.i());
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onStop() {
        super.onStop();
        if (h6.q0.a > 23) {
            K2();
        }
        n1 n1VarB = f1.b(getWindow(), getWindow().getDecorView());
        Intrinsics.checkNotNullExpressionValue(n1VarB, "getInsetsController(...)");
        n1VarB.f(l1.r.i());
    }

    @Override // com.disney.wdpro.facility.flex.q
    public void onSuccess() {
        j2();
        r3(false);
    }

    @Override // com.disney.wdpro.support.widget.video.l
    public void onTimelineChanged(long durationInMs) {
        com.disney.wdpro.support.widget.video.m mVar;
        if (this.videoLastKnownPosition != -9223372036854775807L && (mVar = this.videoMediaStreamPlayable) != null) {
            if (mVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
                mVar = null;
            }
            mVar.a(this.videoLastKnownPosition);
        }
        s3();
    }

    @Override // com.disney.wdpro.support.widget.video.l
    public void onVideoStateBuffering() {
        X1(this, false, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.support.widget.video.l
    public void onVideoStateEnded() {
        r3(false);
        Map<String, String> mapQ1 = Q1();
        String str = this.mediaTitle;
        p80.a aVar = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaTitle");
            str = null;
        }
        mapQ1.put("page.detailname", str);
        if (!this.videoHasEnded) {
            h2().b("VideoEnd", mapQ1);
            this.videoHasEnded = true;
        }
        p80.a aVar2 = this.binding;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar2 = null;
        }
        aVar2.videoPlayPause.setText(getString(h80.l.icon_video_media_player_play_button));
        I2();
        p80.a aVar3 = this.binding;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aVar = aVar3;
        }
        TextView textView = aVar.videoPlayPause;
        Intrinsics.checkNotNullExpressionValue(textView, "videoPlayPause");
        y3(textView, false);
    }

    @Override // com.disney.wdpro.support.widget.video.l
    public void onVideoStateIdle() {
    }

    @Override // com.disney.wdpro.support.widget.video.l
    public void onVideoStateReady() {
        j2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.support.widget.video.l
    public void onVideoStateStarted() {
        this.videoHasEnded = false;
        com.disney.wdpro.support.widget.video.m mVar = this.videoMediaStreamPlayable;
        p80.a aVar = null;
        if (mVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            mVar = null;
        }
        this.videoDurationInSecs = mVar.getVideoDuration() / 1000;
        p80.a aVar2 = this.binding;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar2 = null;
        }
        AppCompatSeekBar appCompatSeekBar = aVar2.videoSeekbar;
        com.disney.wdpro.support.widget.video.m mVar2 = this.videoMediaStreamPlayable;
        if (mVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoMediaStreamPlayable");
            mVar2 = null;
        }
        appCompatSeekBar.setMax((int) mVar2.getVideoDuration());
        r3(true);
        p80.a aVar3 = this.binding;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar3 = null;
        }
        aVar3.videoPlayPause.setText(getString(h80.l.icon_video_media_player_pause_button));
        if (W2()) {
            m3(V2());
            p3();
            if (s2()) {
                p80.a aVar4 = this.binding;
                if (aVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aVar4 = null;
                }
                aVar4.closedCaptionLandscapeButton.setVisibility(0);
                p80.a aVar5 = this.binding;
                if (aVar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aVar5 = null;
                }
                aVar5.closedCaptionButton.setVisibility(8);
            } else {
                p80.a aVar6 = this.binding;
                if (aVar6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aVar6 = null;
                }
                aVar6.closedCaptionButton.setVisibility(0);
                p80.a aVar7 = this.binding;
                if (aVar7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aVar7 = null;
                }
                aVar7.closedCaptionLandscapeButton.setVisibility(8);
            }
        } else {
            p80.a aVar8 = this.binding;
            if (aVar8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar8 = null;
            }
            aVar8.closedCaptionButton.setAlpha(0.0f);
            p80.a aVar9 = this.binding;
            if (aVar9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar9 = null;
            }
            aVar9.closedCaptionLandscapeButton.setAlpha(0.0f);
            p80.a aVar10 = this.binding;
            if (aVar10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar10 = null;
            }
            aVar10.closedCaptionButton.setVisibility(8);
            p80.a aVar11 = this.binding;
            if (aVar11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar11 = null;
            }
            aVar11.closedCaptionLandscapeButton.setVisibility(8);
        }
        p80.a aVar12 = this.binding;
        if (aVar12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar12 = null;
        }
        ConstraintLayout constraintLayout = aVar12.videoCtasWrapper;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "videoCtasWrapper");
        p80.a aVar13 = this.binding;
        if (aVar13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar13 = null;
        }
        ConstraintLayout constraintLayout2 = aVar13.ctasWrapper;
        Intrinsics.checkNotNullExpressionValue(constraintLayout2, "ctasWrapper");
        p80.a aVar14 = this.binding;
        if (aVar14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar14 = null;
        }
        TextView textView = aVar14.closeVideoButton;
        Intrinsics.checkNotNullExpressionValue(textView, "closeVideoButton");
        p80.a aVar15 = this.binding;
        if (aVar15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar15 = null;
        }
        ConstraintLayout constraintLayout3 = aVar15.ctasLandscapeWrapper;
        Intrinsics.checkNotNullExpressionValue(constraintLayout3, "ctasLandscapeWrapper");
        m2(constraintLayout, constraintLayout2, textView, constraintLayout3);
        p80.a aVar16 = this.binding;
        if (aVar16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aVar = aVar16;
        }
        TextView textView2 = aVar.videoPlayPause;
        Intrinsics.checkNotNullExpressionValue(textView2, "videoPlayPause");
        y3(textView2, true);
        d3();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onWindowFocusChanged(boolean hasFocus) {
        super/*android.app.Activity*/.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            if (i2()) {
                X2();
            } else {
                Y2();
            }
        }
    }
}
