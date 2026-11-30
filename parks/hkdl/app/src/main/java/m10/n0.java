package m10;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider;
import com.disney.wdpro.ma.accessibility.AccessibilityManagerExtensionsKt;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.park.activities.FinderActivity;
import com.disney.wdpro.park.dashboard.sources.ThemeableHeaderDetails;
import com.disney.wdpro.park.dashboard.sources.ThemeableHeaderProfileDetails;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.ActionHandler;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardAdapter;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.flex.ColorUI;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.squareup.otto.Subscribe;
import e20.StatusBarAnimationData;
import iu.f2;
import iu.g1;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import w00.i6;
import w00.j6;
import w00.k6;
import w00.o6;
import w00.z5;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000®\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u009b\u00022\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t:\u0004\u009c\u0002\u009d\u0002B\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u000bJ\u000f\u0010\u001d\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u000bJ\u001b\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\fH\u0002¢\u0006\u0004\b\"\u0010\u000bJ\u000f\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010\u000bJ\u000f\u0010$\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010\u000bJ\u0017\u0010&\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u001fH\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\fH\u0002¢\u0006\u0004\b(\u0010\u000bJ\u0017\u0010*\u001a\u00020)2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\fH\u0002¢\u0006\u0004\b,\u0010\u000bJ\u000f\u0010-\u001a\u00020\fH\u0002¢\u0006\u0004\b-\u0010\u000bJ\u000f\u0010.\u001a\u00020\fH\u0002¢\u0006\u0004\b.\u0010\u000bJ\u0017\u00101\u001a\u00020\f2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\fH\u0002¢\u0006\u0004\b3\u0010\u000bJ\u000f\u00104\u001a\u00020\fH\u0002¢\u0006\u0004\b4\u0010\u000bJ\u000f\u00105\u001a\u00020\fH\u0002¢\u0006\u0004\b5\u0010\u000bJ\u000f\u00106\u001a\u00020\fH\u0002¢\u0006\u0004\b6\u0010\u000bJ\u0017\u00108\u001a\u00020\f2\u0006\u00107\u001a\u00020/H\u0002¢\u0006\u0004\b8\u00102J\u000f\u00109\u001a\u00020\fH\u0002¢\u0006\u0004\b9\u0010\u000bJ\u0015\u0010<\u001a\b\u0012\u0004\u0012\u00020;0:H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010@\u001a\u00020\u00022\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\bB\u0010CJ\u0019\u0010F\u001a\u00020\f2\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bF\u0010GJ-\u0010M\u001a\u0004\u0018\u00010L2\u0006\u0010I\u001a\u00020H2\b\u0010K\u001a\u0004\u0018\u00010J2\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\fH\u0016¢\u0006\u0004\bO\u0010\u000bJ!\u0010Q\u001a\u00020\f2\u0006\u0010P\u001a\u00020L2\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\fH\u0016¢\u0006\u0004\bS\u0010\u000bJ\u000f\u0010T\u001a\u00020\fH\u0016¢\u0006\u0004\bT\u0010\u000bJ\u000f\u0010U\u001a\u00020\fH\u0016¢\u0006\u0004\bU\u0010\u000bJ\u0017\u0010W\u001a\u00020\f2\u0006\u0010V\u001a\u00020/H\u0016¢\u0006\u0004\bW\u00102J-\u0010]\u001a\u00020\f2\u0006\u0010Y\u001a\u00020X2\u0014\u0010\\\u001a\u0010\u0012\u0004\u0012\u00020[\u0012\u0004\u0012\u00020[\u0018\u00010ZH\u0016¢\u0006\u0004\b]\u0010^J;\u0010]\u001a\u00020\f2\u0006\u0010Y\u001a\u00020X2\u0014\u0010\\\u001a\u0010\u0012\u0004\u0012\u00020[\u0012\u0004\u0012\u00020[\u0018\u00010Z2\f\u0010`\u001a\b\u0012\u0004\u0012\u00020[0_H\u0016¢\u0006\u0004\b]\u0010aJ\u000f\u0010b\u001a\u00020[H\u0016¢\u0006\u0004\bb\u0010cJ\u0017\u0010f\u001a\u00020\f2\u0006\u0010e\u001a\u00020dH\u0007¢\u0006\u0004\bf\u0010gJ\u0017\u0010j\u001a\u00020\f2\u0006\u0010i\u001a\u00020hH\u0007¢\u0006\u0004\bj\u0010kJ\u0017\u0010n\u001a\u00020\f2\u0006\u0010m\u001a\u00020lH\u0007¢\u0006\u0004\bn\u0010oR(\u0010r\u001a\b\u0012\u0004\u0012\u00020q0p8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR.\u0010y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020[0x0p8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\by\u0010s\u001a\u0004\bz\u0010u\"\u0004\b{\u0010wR(\u0010}\u001a\b\u0012\u0004\u0012\u00020|0p8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b}\u0010s\u001a\u0004\b~\u0010u\"\u0004\b\u007f\u0010wR2\u0010\u0080\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020[0x0p8\u0016@\u0016X\u0096.¢\u0006\u0015\n\u0005\b\u0080\u0001\u0010s\u001a\u0005\b\u0081\u0001\u0010u\"\u0005\b\u0082\u0001\u0010wR,\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020[0p8\u0016@\u0016X\u0096.¢\u0006\u0015\n\u0005\b\u0083\u0001\u0010s\u001a\u0005\b\u0084\u0001\u0010u\"\u0005\b\u0085\u0001\u0010wR\u0019\u0010\u0086\u0001\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001b\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001b\u0010\u008a\u0001\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001b\u0010\u008c\u0001\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008b\u0001R)\u0010\u008d\u0001\u001a\u00020>8\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R*\u0010\u0094\u0001\u001a\u00030\u0093\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001R*\u0010\u009b\u0001\u001a\u00030\u009a\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001\"\u0006\b\u009f\u0001\u0010 \u0001R*\u0010¢\u0001\u001a\u00030¡\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¢\u0001\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001R*\u0010©\u0001\u001a\u00030¨\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0006\b\u00ad\u0001\u0010®\u0001R*\u0010°\u0001\u001a\u00030¯\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b°\u0001\u0010±\u0001\u001a\u0006\b²\u0001\u0010³\u0001\"\u0006\b´\u0001\u0010µ\u0001R1\u0010¸\u0001\u001a\n\u0012\u0005\u0012\u00030·\u00010¶\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¸\u0001\u0010¹\u0001\u001a\u0006\bº\u0001\u0010»\u0001\"\u0006\b¼\u0001\u0010½\u0001R*\u0010¿\u0001\u001a\u00030¾\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¿\u0001\u0010À\u0001\u001a\u0006\bÁ\u0001\u0010Â\u0001\"\u0006\bÃ\u0001\u0010Ä\u0001R*\u0010Æ\u0001\u001a\u00030Å\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÆ\u0001\u0010Ç\u0001\u001a\u0006\bÈ\u0001\u0010É\u0001\"\u0006\bÊ\u0001\u0010Ë\u0001R*\u0010Í\u0001\u001a\u00030Ì\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÍ\u0001\u0010Î\u0001\u001a\u0006\bÏ\u0001\u0010Ð\u0001\"\u0006\bÑ\u0001\u0010Ò\u0001R*\u0010Ô\u0001\u001a\u00030Ó\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÔ\u0001\u0010Õ\u0001\u001a\u0006\bÖ\u0001\u0010×\u0001\"\u0006\bØ\u0001\u0010Ù\u0001R*\u0010Û\u0001\u001a\u00030Ú\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bÛ\u0001\u0010Ü\u0001\u001a\u0006\bÝ\u0001\u0010Þ\u0001\"\u0006\bß\u0001\u0010à\u0001R*\u0010â\u0001\u001a\u00030á\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bâ\u0001\u0010ã\u0001\u001a\u0006\bä\u0001\u0010å\u0001\"\u0006\bæ\u0001\u0010ç\u0001R*\u0010é\u0001\u001a\u00030è\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bé\u0001\u0010ê\u0001\u001a\u0006\bë\u0001\u0010ì\u0001\"\u0006\bí\u0001\u0010î\u0001R*\u0010ð\u0001\u001a\u00030ï\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bð\u0001\u0010ñ\u0001\u001a\u0006\bò\u0001\u0010ó\u0001\"\u0006\bô\u0001\u0010õ\u0001R*\u0010÷\u0001\u001a\u00030ö\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b÷\u0001\u0010ø\u0001\u001a\u0006\bù\u0001\u0010ú\u0001\"\u0006\bû\u0001\u0010ü\u0001R\u001c\u0010þ\u0001\u001a\u0005\u0018\u00010ý\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bþ\u0001\u0010ÿ\u0001R\u001c\u0010\u0081\u0002\u001a\u0005\u0018\u00010\u0080\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0002\u0010\u0082\u0002R\u001a\u0010\u0084\u0002\u001a\u00030\u0083\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0084\u0002\u0010\u0085\u0002R\u001c\u0010\u0087\u0002\u001a\u0005\u0018\u00010\u0086\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0002\u0010\u0088\u0002R\u001c\u0010\u008a\u0002\u001a\u0005\u0018\u00010\u0089\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0002\u0010\u008b\u0002R\u001a\u0010\u008d\u0002\u001a\u00030\u008c\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0002\u0010\u008e\u0002R\u0018\u0010\u0090\u0002\u001a\u00030\u008f\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0002\u0010\u0091\u0002R\u001a\u0010\u0093\u0002\u001a\u00030\u0092\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0093\u0002\u0010\u0094\u0002R\u001a\u0010\u0096\u0002\u001a\u00030\u0095\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0096\u0002\u0010\u0097\u0002R\u0018\u0010\u009a\u0002\u001a\u00030\u0089\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0098\u0002\u0010\u0099\u0002¨\u0006\u009e\u0002"}, d2 = {"Lm10/n0;", "Lcp/b;", "Lm10/r;", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "Ls70/b0;", "Lq80/a;", "Lwo/a;", "Lq80/l;", "Lwo/b;", "Lwo/c;", "<init>", "()V", "", "M2", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/park/dashboard/sources/c0;", "themableHeaderData", "L3", "(Landroid/content/Context;Lcom/disney/wdpro/park/dashboard/sources/c0;)V", "Lcom/disney/wdpro/park/dashboard/sources/d0;", "profileDetails", "M3", "(Landroid/content/Context;Lcom/disney/wdpro/park/dashboard/sources/d0;)V", "Lm10/r$b;", "navigateDeepLinkData", "s3", "(Lm10/r$b;)V", "W2", "y3", "Lkotlin/Pair;", "", "T3", "()Lkotlin/Pair;", "P3", "O3", "X2", "verticalOffset", "R3", "(I)V", "E3", "Lq80/r;", "n3", "(Landroid/content/Context;)Lq80/r;", "Z2", "Y2", "a3", "", "showHeader", "N3", "(Z)V", "V2", "u3", "v3", "S3", "shouldShowMap", "Q3", "F3", "", "Landroidx/recyclerview/widget/RecyclerView;", "getInsetTargetViews", "()Ljava/util/List;", "Landroidx/lifecycle/u1$c;", "factory", "j3", "(Landroidx/lifecycle/u1$c;)Lm10/r;", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroyView", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "onResume", "onPause", "hidden", "onHiddenChanged", "Lcom/disney/wdpro/support/dashboard/Action;", "action", "", "", "analytics", "handleAction", "(Lcom/disney/wdpro/support/dashboard/Action;Ljava/util/Map;)V", "", "forceAnalyticsKeys", "(Lcom/disney/wdpro/support/dashboard/Action;Ljava/util/Map;Ljava/util/Set;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "loginDataEvent", "onLoginDataEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$CreateAccountDataEvent;", "createAccountDataEvent", "onCreateAccountDataEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$CreateAccountDataEvent;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LogoutDataEvent;", "logoutDataEvent", "onLogoutEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LogoutDataEvent;)V", "Lg/b;", "Landroid/content/Intent;", "bluetoothServiceLauncher", "Lg/b;", "b2", "()Lg/b;", "H3", "(Lg/b;)V", "", "bluetoothPermissionLauncher", "o1", "G3", "Landroidx/activity/result/IntentSenderRequest;", "locationServiceLauncher", "getLocationServiceLauncher", "J3", "locationPermissionLauncher", "getLocationPermissionLauncher", "I3", "notificationsPermissionLauncher", "b1", "K3", "isFragmentVisible", "Z", "statusBarVisibility", "Ljava/lang/Integer;", "startStatusBarColor", "Ljava/lang/String;", "greetingText", "viewModelProviderFactory", "Landroidx/lifecycle/u1$c;", "r3", "()Landroidx/lifecycle/u1$c;", "setViewModelProviderFactory$park_lib_release", "(Landroidx/lifecycle/u1$c;)V", "Lb30/v;", "performanceTrackingUtil", "Lb30/v;", "m3", "()Lb30/v;", "setPerformanceTrackingUtil$park_lib_release", "(Lb30/v;)V", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;", "authenticationDataProvider", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;", "getAuthenticationDataProvider$park_lib_release", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;", "setAuthenticationDataProvider$park_lib_release", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;)V", "Lb30/d;", "appLifeCycleState", "Lb30/d;", "d3", "()Lb30/d;", "setAppLifeCycleState", "(Lb30/d;)V", "La30/o;", "tutorailUtils", "La30/o;", "q3", "()La30/o;", "setTutorailUtils", "(La30/o;)V", "Lcom/disney/wdpro/park/analytics/f;", "analyticsUtil", "Lcom/disney/wdpro/park/analytics/f;", "b3", "()Lcom/disney/wdpro/park/analytics/f;", "setAnalyticsUtil", "(Lcom/disney/wdpro/park/analytics/f;)V", "Lcom/google/common/base/m;", "Lw00/z5;", "parkReservationApiClient", "Lcom/google/common/base/m;", "l3", "()Lcom/google/common/base/m;", "setParkReservationApiClient", "(Lcom/google/common/base/m;)V", "Le20/c;", "appBarStatusAnimationHelper", "Le20/c;", "c3", "()Le20/c;", "setAppBarStatusAnimationHelper", "(Le20/c;)V", "Lv80/t;", "mediaTypeUtil", "Lv80/t;", "getMediaTypeUtil", "()Lv80/t;", "setMediaTypeUtil", "(Lv80/t;)V", "Lq10/c;", "themeableHeaderNewRelicHelper", "Lq10/c;", "p3", "()Lq10/c;", "setThemeableHeaderNewRelicHelper", "(Lq10/c;)V", "Lb30/q;", "parkLibLocalizationUtils", "Lb30/q;", "k3", "()Lb30/q;", "setParkLibLocalizationUtils", "(Lb30/q;)V", "Ln70/g;", "launcherRegistration", "Ln70/g;", "g3", "()Ln70/g;", "setLauncherRegistration$park_lib_release", "(Ln70/g;)V", "Lq80/m;", "onboardingLocationSettings", "Lq80/m;", "i3", "()Lq80/m;", "setOnboardingLocationSettings$park_lib_release", "(Lq80/m;)V", "Lq80/b;", "bluetoothSettingsHelper", "Lq80/b;", "e3", "()Lq80/b;", "setBluetoothSettingsHelper", "(Lq80/b;)V", "Lq80/n;", "notificationsSettingsHelper", "Lq80/n;", "h3", "()Lq80/n;", "setNotificationsSettingsHelper", "(Lq80/n;)V", "Lq80/a0;", "permissionsUtil", "Lq80/a0;", "o3", "()Lq80/a0;", "setPermissionsUtil", "(Lq80/a0;)V", "Lcom/disney/wdpro/facilityui/fragments/g0;", "mapFragment", "Lcom/disney/wdpro/facilityui/fragments/g0;", "Lt80/e;", "adapterObserver", "Lt80/e;", "Lcom/disney/wdpro/support/dashboard/CardAdapter;", "cardAdapter", "Lcom/disney/wdpro/support/dashboard/CardAdapter;", "Lu10/k;", "binding", "Lu10/k;", "Lu10/b;", "_dashboardHeaderBinding", "Lu10/b;", "Lm10/n0$b;", "mCurrentState", "Lm10/n0$b;", "Lcom/google/android/material/appbar/AppBarLayout$h;", "offsetListener", "Lcom/google/android/material/appbar/AppBarLayout$h;", "Liu/f2;", "mapPeekViewModel", "Liu/f2;", "Lv20/e;", "moreViewModel", "Lv20/e;", "f3", "()Lu10/b;", "dashboardHeaderBinding", "Companion", "a", "b", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHomeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeFragment.kt\ncom/disney/wdpro/park/dashboard/HomeFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,886:1\n257#2,2:887\n192#2,3:893\n192#2,3:896\n1878#3,3:889\n1#4:892\n*S KotlinDebug\n*F\n+ 1 HomeFragment.kt\ncom/disney/wdpro/park/dashboard/HomeFragment\n*L\n368#1:887,2\n686#1:893,3\n821#1:896,3\n400#1:889,3\n*E\n"})
public final class n0 extends cp.b<r> implements ActionHandler, s70.b0, q80.a, wo.a, q80.l, wo.b, wo.c {
    private u10.b _dashboardHeaderBinding;
    private t80.e adapterObserver;

    @Inject
    public com.disney.wdpro.park.analytics.f analyticsUtil;

    @Inject
    public e20.c appBarStatusAnimationHelper;

    @Inject
    public ep.d appLifeCycleState;

    @Inject
    public AuthenticationDataProvider authenticationDataProvider;
    private u10.k binding;
    public g.b<String[]> bluetoothPermissionLauncher;
    public g.b<Intent> bluetoothServiceLauncher;

    @Inject
    public q80.b bluetoothSettingsHelper;
    private CardAdapter cardAdapter;
    private String greetingText;
    private boolean isFragmentVisible;

    @Inject
    @Named("")
    public n70.g launcherRegistration;
    public g.b<String[]> locationPermissionLauncher;
    public g.b<IntentSenderRequest> locationServiceLauncher;
    private b mCurrentState;
    private com.disney.wdpro.facilityui.fragments.g0 mapFragment;
    private f2 mapPeekViewModel;

    @Inject
    public v80.t mediaTypeUtil;
    private v20.e moreViewModel;
    public g.b<String> notificationsPermissionLauncher;

    @Inject
    public q80.n notificationsSettingsHelper;
    private final AppBarLayout.h offsetListener;

    @Inject
    @Named("locationSettingsOnboarding")
    public q80.m onboardingLocationSettings;

    @Inject
    public ep.q parkLibLocalizationUtils;

    @Inject
    public com.google.common.base.m<z5> parkReservationApiClient;

    @Inject
    public ep.v performanceTrackingUtil;

    @Inject
    public q80.a0 permissionsUtil;
    private String startStatusBarColor;
    private Integer statusBarVisibility;

    @Inject
    public q10.c themeableHeaderNewRelicHelper;

    @Inject
    public a30.o tutorailUtils;

    @Inject
    public u1.c viewModelProviderFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: m10.n0$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\tR\u0014\u0010\u000f\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\tR\u0014\u0010\u0010\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\t¨\u0006\u0011"}, d2 = {"Lm10/n0$a;", "", "<init>", "()V", "Lm10/n0;", "a", "()Lm10/n0;", "", "PARK_RESERVATION_ACTION", "Ljava/lang/String;", "", "DEBOUNCE_THEMEABLE", "J", "FETCH_NOTIFICATION_DELAY", "EMPTY_STRING", "HOME_SCREEN_REPORTER_KEY", "ORIENTATION_HORIZONTAL", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final n0 a() {
            return new n0();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lm10/n0$b;", "", "<init>", "(Ljava/lang/String;I)V", "EXPANDED", "COLLAPSED", "IDLE", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public enum b {
        EXPANDED,
        COLLAPSED,
        IDLE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[p0.values().length];
            try {
                iArr[p0.COMPLETE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p0.INITIALIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$postDelayed$runnable$1\n+ 2 HomeFragment.kt\ncom/disney/wdpro/park/dashboard/HomeFragment\n*L\n1#1,415:1\n687#2,5:416\n*E\n"})
    public static final class d implements Runnable {
        final /* synthetic */ AccessibilityManager $this_apply$inlined;
        final /* synthetic */ View $this_with$inlined;

        public d(AccessibilityManager accessibilityManager, View view) {
            this.$this_apply$inlined = accessibilityManager;
            this.$this_with$inlined = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.$this_apply$inlined.interrupt();
            View viewFindFocus = this.$this_with$inlined.findFocus();
            if (viewFindFocus != null) {
                v80.b.b(viewFindFocus);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"m10/n0$e", "Landroidx/recyclerview/widget/RecyclerView$v;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "dx", "dy", "", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class e extends RecyclerView.v {
        e() {
        }

        public void onScrolled(RecyclerView recyclerView, int dx, int dy2) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            n0.this.P3();
            t80.e eVar = n0.this.adapterObserver;
            if (eVar != null) {
                eVar.b();
            }
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"m10/n0$f", "Landroid/view/View$AccessibilityDelegate;", "Landroid/view/ViewGroup;", "host", "Landroid/view/View;", "child", "Landroid/view/accessibility/AccessibilityEvent;", "event", "", "onRequestSendAccessibilityEvent", "(Landroid/view/ViewGroup;Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class f extends View.AccessibilityDelegate {
        f() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup host, View child, AccessibilityEvent event) {
            u10.k kVar;
            AppBarLayout appBarLayout;
            RecyclerView recyclerView;
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(child, "child");
            Intrinsics.checkNotNullParameter(event, "event");
            if (32768 == event.getEventType()) {
                u10.k kVar2 = n0.this.binding;
                RecyclerView.q layoutManager = (kVar2 == null || (recyclerView = kVar2.listvw) == null) ? null : recyclerView.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                if (((LinearLayoutManager) layoutManager).findFirstCompletelyVisibleItemPosition() == 0 && (kVar = n0.this.binding) != null && (appBarLayout = kVar.appBarLayout) != null) {
                    appBarLayout.setExpanded(true);
                }
            }
            return super.onRequestSendAccessibilityEvent(host, child, event);
        }
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    static final class g implements androidx.lifecycle.s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        g(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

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

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$postDelayed$runnable$1\n+ 2 HomeFragment.kt\ncom/disney/wdpro/park/dashboard/HomeFragment\n*L\n1#1,415:1\n821#2:416\n*E\n"})
    public static final class h implements Runnable {
        final /* synthetic */ AppBarLayout $this_run$inlined;

        public h(AppBarLayout appBarLayout) {
            this.$this_run$inlined = appBarLayout;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.$this_run$inlined.setExpanded(true, true);
        }
    }

    public n0() {
        setScreenKey("homeKey");
        setScreenNameAutoSent(false);
        this.mCurrentState = b.IDLE;
        this.offsetListener = new AppBarLayout.h() { // from class: m10.f0
            public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
                n0.t3(this.a, appBarLayout, i);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean A3(n0 n0Var, Map map) {
        Intrinsics.checkNotNullParameter(map, "isGranted");
        String[] strArrX = q80.z.x(map);
        int[] iArrY = q80.z.y(map);
        Context contextRequireContext = n0Var.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        q80.r rVarN3 = n0Var.n3(contextRequireContext);
        qm.j jVar = ((com.disney.wdpro.commons.f) n0Var).analyticsHelper;
        Intrinsics.checkNotNullExpressionValue(jVar, "analyticsHelper");
        q80.z.m(n0Var, strArrX, iArrY, rVarN3, jVar, (q80.s) null, 32, (Object) null);
        Map.Entry entry = (Map.Entry) CollectionsKt.firstOrNull(map.entrySet());
        if (entry == null || !((Boolean) entry.getValue()).booleanValue()) {
            return false;
        }
        com.disney.wdpro.park.analytics.f.B(n0Var.b3(), null, 1, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B3(n0 n0Var, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "activityResult");
        if (activityResult.b() != -1) {
            return false;
        }
        com.disney.wdpro.park.analytics.f.B(n0Var.b3(), null, 1, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean C3(n0 n0Var, Map map) {
        Intrinsics.checkNotNullParameter(map, "isGranted");
        String[] strArrX = q80.z.x(map);
        int[] iArrY = q80.z.y(map);
        Context contextRequireContext = n0Var.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        q80.r rVarN3 = n0Var.n3(contextRequireContext);
        qm.j jVar = ((com.disney.wdpro.commons.f) n0Var).analyticsHelper;
        Intrinsics.checkNotNullExpressionValue(jVar, "analyticsHelper");
        q80.z.m(n0Var, strArrX, iArrY, rVarN3, jVar, (q80.s) null, 32, (Object) null);
        Map.Entry entry = (Map.Entry) CollectionsKt.firstOrNull(map.entrySet());
        if (entry == null || !((Boolean) entry.getValue()).booleanValue()) {
            return false;
        }
        n0Var.o3().m();
        com.disney.wdpro.park.analytics.f.B(n0Var.b3(), null, 1, null);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean D3(n0 n0Var, boolean z) {
        wo.f fVar = wo.f.NOTIFICATIONS;
        String[] strArrX = q80.z.x(MapsKt.mapOf(TuplesKt.to(fVar.getPermissionName(), Boolean.valueOf(z))));
        int[] iArrY = q80.z.y(MapsKt.mapOf(TuplesKt.to(fVar.getPermissionName(), Boolean.valueOf(z))));
        Context contextRequireContext = n0Var.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        q80.r rVarN3 = n0Var.n3(contextRequireContext);
        qm.j jVar = ((com.disney.wdpro.commons.f) n0Var).analyticsHelper;
        Intrinsics.checkNotNullExpressionValue(jVar, "analyticsHelper");
        q80.z.m(n0Var, strArrX, iArrY, rVarN3, jVar, (q80.s) null, 32, (Object) null);
        if (!z) {
            return false;
        }
        com.disney.wdpro.park.analytics.f.B(n0Var.b3(), null, 1, null);
        return true;
    }

    private final void E3() {
        Window window;
        Window window2;
        androidx.fragment.app.r activity = getActivity();
        if (activity != null && (window2 = activity.getWindow()) != null) {
            window2.addFlags(Integer.MIN_VALUE);
        }
        androidx.fragment.app.r activity2 = getActivity();
        if (activity2 == null || (window = activity2.getWindow()) == null) {
            return;
        }
        window.setStatusBarColor(-16777216);
    }

    private final void F3() {
        bp.x.n(requireContext(), "onboarding.restart_session", true);
    }

    private final void L3(Context context, ThemeableHeaderDetails themableHeaderData) {
        Context context2;
        String gradientColorEnd;
        ColorUI gradientColors = themableHeaderData.getGradientColors();
        if ((gradientColors != null ? ColorUI.color$default(gradientColors, (String) null, 1, (Object) null) : null) != null) {
            context2 = context;
            f3().themeableHeaderContainer.setBackground(new GradientDrawable(Intrinsics.areEqual(themableHeaderData.getGradientDirection(), "horizontal") ? GradientDrawable.Orientation.LEFT_RIGHT : GradientDrawable.Orientation.TOP_BOTTOM, ColorUI.getColorArray$default(themableHeaderData.getGradientColors(), context2, 0, 2, (Object) null)));
            this.startStatusBarColor = themableHeaderData.getGradientColorStart();
        } else {
            context2 = context;
            String gradientColorStart = themableHeaderData.getGradientColorStart();
            if (gradientColorStart != null && gradientColorStart.length() != 0 && (gradientColorEnd = themableHeaderData.getGradientColorEnd()) != null && gradientColorEnd.length() != 0) {
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                v80.g gVar = v80.g.INSTANCE;
                f3().themeableHeaderContainer.setBackground(new GradientDrawable(orientation, new int[]{v80.g.d(gVar, themableHeaderData.getGradientColorStart(), 0, ((com.disney.wdpro.commons.f) this).crashHelper, 2, (Object) null), v80.g.d(gVar, themableHeaderData.getGradientColorEnd(), 0, ((com.disney.wdpro.commons.f) this).crashHelper, 2, (Object) null)}));
                this.startStatusBarColor = themableHeaderData.getGradientColorStart();
            }
        }
        ImageDefinition logoMedia = themableHeaderData.getLogoMedia();
        String imageRef = logoMedia != null ? logoMedia.getImageRef() : null;
        if (imageRef == null || imageRef.length() == 0) {
            f3().headerLogo.setImageResource(j6.ic_park_logo_white);
        } else {
            LottieAnimationView lottieAnimationView = f3().headerLogo;
            Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "headerLogo");
            v80.p.i(context2, lottieAnimationView, themableHeaderData.getLogoMedia(), Integer.valueOf(j6.ic_park_logo_white), (Drawable) null, (v80.n) null, false, 112, (Object) null);
            f3().headerLogo.setContentDescription(themableHeaderData.getLogoMedia().getAccessibilityText());
        }
        ImageDefinition centerImageMedia = themableHeaderData.getCenterImageMedia();
        String imageRef2 = centerImageMedia != null ? centerImageMedia.getImageRef() : null;
        if (imageRef2 == null || imageRef2.length() == 0) {
            f3().centerImageView.setVisibility(8);
        } else {
            LottieAnimationView lottieAnimationView2 = f3().centerImageView;
            Intrinsics.checkNotNullExpressionValue(lottieAnimationView2, "centerImageView");
            v80.p.i(context, lottieAnimationView2, themableHeaderData.getCenterImageMedia(), Integer.valueOf(j6.default_app_header_balloons), j.a.b(requireContext(), j6.default_app_header_balloons), (v80.n) null, false, 96, (Object) null);
        }
        ImageDefinition centerImageMedia2 = themableHeaderData.getCenterImageMedia();
        if ((centerImageMedia2 != null ? centerImageMedia2.getImageType() : null) == ImageType.ANIMATION) {
            f3().centerImageView.t();
        }
        String contextualMessage = themableHeaderData.getContextualMessage();
        if (contextualMessage == null) {
            contextualMessage = "";
        }
        TextView textView = f3().contextualMessage;
        Intrinsics.checkNotNullExpressionValue(textView, "contextualMessage");
        textView.setVisibility(StringsKt.isBlank(contextualMessage) ? 8 : 0);
        f3().contextualMessage.setText(contextualMessage);
        String contextMessageTextColor = themableHeaderData.getContextMessageTextColor();
        if (contextMessageTextColor != null && contextMessageTextColor.length() != 0) {
            f3().contextualMessage.setTextColor(v80.g.d(v80.g.INSTANCE, themableHeaderData.getContextMessageTextColor(), 0, ((com.disney.wdpro.commons.f) this).crashHelper, 2, (Object) null));
        }
        int dimensionPixelSize = contextualMessage.length() == 0 ? getResources().getDimensionPixelSize(i6.margin_xlarge) : 0;
        ConstraintLayout constraintLayout = f3().themeableHeaderContainer;
        constraintLayout.setPadding(constraintLayout.getPaddingLeft(), constraintLayout.getPaddingTop(), constraintLayout.getPaddingRight(), dimensionPixelSize);
        f3().salutationHeader.setText(themableHeaderData.getGreeting());
        Drawable background = f3().salutationBg.getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        String profileBackground = themableHeaderData.getProfileBackground();
        if (profileBackground != null && profileBackground.length() != 0 && gradientDrawable != null) {
            gradientDrawable.setColor(v80.g.d(v80.g.INSTANCE, themableHeaderData.getProfileBackground(), 0, ((com.disney.wdpro.commons.f) this).crashHelper, 2, (Object) null));
        }
        CTA avatarCTA = themableHeaderData.getAvatarCTA();
        if (avatarCTA != null) {
            ImageView imageView = f3().avatarImgvw;
            Intrinsics.checkNotNullExpressionValue(imageView, "avatarImgvw");
            v80.k.c(imageView, avatarCTA, this);
        }
        this.greetingText = themableHeaderData.getGreeting();
        LottieAnimationView lottieAnimationView3 = f3().centerImageView;
        ep.q qVarK3 = k3();
        int i = o6.cb_dashboardConfig_themeableHeaderCenterImageAccessibility;
        ImageDefinition centerImageMedia3 = themableHeaderData.getCenterImageMedia();
        v80.b.r(lottieAnimationView3, new String[]{qVarK3.b(i, centerImageMedia3 != null ? centerImageMedia3.getAccessibilityText() : null)});
    }

    private final void M2() {
        ((r) q2()).i0().observe(getViewLifecycleOwner(), new g(new Function1() { // from class: m10.l0
            public final Object invoke(Object obj) {
                return n0.N2(this.a, (com.disney.wdpro.park.dashboard.sources.u) obj);
            }
        }));
        ((r) q2()).v0().observe(getViewLifecycleOwner(), new g(new Function1() { // from class: m10.m0
            public final Object invoke(Object obj) {
                return n0.O2(this.a, (ThemeableHeaderProfileDetails) obj);
            }
        }));
        ((r) q2()).l0().observe(getViewLifecycleOwner(), new g(new Function1() { // from class: m10.y
            public final Object invoke(Object obj) {
                return n0.P2(this.a, (p0) obj);
            }
        }));
        ((r) q2()).g0().observe(getViewLifecycleOwner(), new g(new Function1() { // from class: m10.z
            public final Object invoke(Object obj) {
                return n0.Q2(this.a, (List) obj);
            }
        }));
        to.b<r.NavigateDeepLinkData> bVarN0 = ((r) q2()).n0();
        androidx.lifecycle.e0 viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        bVarN0.observe(viewLifecycleOwner, new g(new Function1() { // from class: m10.a0
            public final Object invoke(Object obj) {
                return n0.S2(this.a, (r.NavigateDeepLinkData) obj);
            }
        }));
        if (((r) q2()).isOnProperty()) {
            p3().r("guestIsOnPropertyChanged");
        }
        ((r) q2()).u0().observe(getViewLifecycleOwner(), new g(new Function1() { // from class: m10.b0
            public final Object invoke(Object obj) {
                return n0.T2(this.a, (Unit) obj);
            }
        }));
        g1 g1Var = this.mapPeekViewModel;
        if (g1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapPeekViewModel");
            g1Var = null;
        }
        g1Var.H().observe(getViewLifecycleOwner(), new g(new Function1() { // from class: m10.c0
            public final Object invoke(Object obj) {
                return n0.U2((List) obj);
            }
        }));
    }

    private final void M3(Context context, ThemeableHeaderProfileDetails profileDetails) {
        LottieAnimationView lottieAnimationView;
        f3().salutationName.setText(profileDetails.getDisplayedUserName());
        f3().badge1.setImageDrawable((Drawable) null);
        f3().badge2.setImageDrawable((Drawable) null);
        List<ImageDefinition> listC = profileDetails.c();
        if (listC != null) {
            int i = 0;
            for (Object obj : listC) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                ImageDefinition imageDefinition = (ImageDefinition) obj;
                if (i == 0) {
                    v80.b.r(f3().badge1, new String[]{k3().b(o6.cb_dashboardConfig_themeableHeaderBadgeImageAccessibility, k3().a(o6.cb_dashboardConfig_themeableHeaderDefaultBadgeAccessibility))});
                    lottieAnimationView = f3().badge1;
                } else {
                    v80.b.r(f3().badge2, new String[]{k3().b(o6.cb_dashboardConfig_themeableHeaderBadgeImageAccessibility, k3().a(o6.cb_dashboardConfig_themeableHeaderDefaultBadgeAccessibility))});
                    lottieAnimationView = f3().badge2;
                }
                LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                Intrinsics.checkNotNull(lottieAnimationView2);
                v80.p.i(context, lottieAnimationView2, imageDefinition, (Integer) null, (Drawable) null, (v80.n) null, false, 120, (Object) null);
                i = i2;
            }
        }
        ImageDefinition avatarImageDefinition = profileDetails.getAvatarImageDefinition();
        String imageRef = avatarImageDefinition != null ? avatarImageDefinition.getImageRef() : null;
        if (imageRef == null) {
            imageRef = "";
        }
        ImageView imageView = f3().avatarImgvw;
        Intrinsics.checkNotNullExpressionValue(imageView, "avatarImgvw");
        v80.p.j(context, imageRef, imageView, Integer.valueOf(j6.avatar_circle_default), (Drawable) null, false, (Bitmap) null, 112, (Object) null);
        v80.b.r(f3().avatarImgvw, new String[]{k3().b(o6.cb_dashboardConfig_themeableHeaderAvatarImageAccessibility, profileDetails.getAvatarAccessibility())});
        View view = f3().salutationAccessibility;
        String strA = this.greetingText;
        if (strA == null) {
            strA = k3().a(o6.cb_dashboardConfig_themeableHeaderSalutation);
        }
        v80.b.r(view, new String[]{strA, profileDetails.getDisplayedUserName()});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N2(n0 n0Var, com.disney.wdpro.park.dashboard.sources.u uVar) {
        AppBarLayout appBarLayout;
        AppBarLayout appBarLayout2;
        CollapsingToolbarLayout collapsingToolbarLayout;
        AppBarLayout appBarLayout3;
        if (uVar instanceof com.disney.wdpro.park.dashboard.sources.u.LegacyHeader) {
            n0Var.Q3(((com.disney.wdpro.park.dashboard.sources.u.LegacyHeader) uVar).getShouldShowMap());
            n0Var.N3(false);
            u10.k kVar = n0Var.binding;
            if (kVar != null && (appBarLayout3 = kVar.appBarLayout) != null) {
                appBarLayout3.A(n0Var.offsetListener);
            }
            n0Var.E3();
        } else {
            if ((uVar != null ? uVar.getDetailsData() : null) != null) {
                u10.k kVar2 = n0Var.binding;
                if (kVar2 != null && (collapsingToolbarLayout = kVar2.collapsingToolbar) != null) {
                    collapsingToolbarLayout.setLayoutTransition(n0Var.mCurrentState == b.EXPANDED ? new LayoutTransition() : null);
                }
                n0Var.Q3(false);
                n0Var.N3(true);
                Context context = n0Var.getContext();
                if (context != null) {
                    n0Var.L3(context, uVar.getDetailsData());
                }
                u10.k kVar3 = n0Var.binding;
                if (kVar3 != null && (appBarLayout2 = kVar3.appBarLayout) != null) {
                    b bVar = n0Var.mCurrentState;
                    b bVar2 = b.EXPANDED;
                    appBarLayout2.setExpanded(bVar == bVar2, bVar == bVar2);
                }
                n0Var.S3();
                u10.k kVar4 = n0Var.binding;
                if (kVar4 != null && (appBarLayout = kVar4.appBarLayout) != null) {
                    appBarLayout.e(n0Var.offsetListener);
                }
                n0Var.R3(0);
            }
        }
        return Unit.INSTANCE;
    }

    private final void N3(boolean showHeader) {
        AppBarLayout appBarLayout;
        if (!showHeader) {
            if (f3().themeableHeaderContainer.getVisibility() == 0) {
                f3().headerImgvw.setVisibility(0);
                f3().loading.setVisibility(0);
                f3().themeableHeaderContainer.setVisibility(8);
                E3();
                return;
            }
            return;
        }
        if (f3().themeableHeaderContainer.getVisibility() == 8) {
            f3().headerImgvw.setVisibility(8);
            f3().loading.setVisibility(8);
            f3().themeableHeaderContainer.setVisibility(0);
            u10.k kVar = this.binding;
            if (kVar == null || (appBarLayout = kVar.appBarLayout) == null) {
                return;
            }
            appBarLayout.postDelayed(new h(appBarLayout), 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O2(n0 n0Var, ThemeableHeaderProfileDetails themeableHeaderProfileDetails) {
        if (themeableHeaderProfileDetails.getShowProfileDetails()) {
            Context context = n0Var.getContext();
            if (context != null) {
                Intrinsics.checkNotNull(themeableHeaderProfileDetails);
                n0Var.M3(context, themeableHeaderProfileDetails);
            }
            n0Var.f3().salutationGroup.setVisibility(0);
        } else {
            n0Var.f3().salutationGroup.setVisibility(8);
        }
        n0Var.R3(0);
        return Unit.INSTANCE;
    }

    private final void O3() {
        Pair<Integer, Integer> pairT3 = T3();
        ((r) q2()).z0(((Number) pairT3.component1()).intValue(), ((Number) pairT3.component2()).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit P2(n0 n0Var, p0 p0Var) {
        int i = p0Var == null ? -1 : c.$EnumSwitchMapping$0[p0Var.ordinal()];
        if (i == 1) {
            n0Var.f3().loading.setVisibility(4);
        } else if (i == 2) {
            n0Var.f3().loading.setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P3() {
        Pair<Integer, Integer> pairT3 = T3();
        int iIntValue = ((Number) pairT3.component1()).intValue();
        int iIntValue2 = ((Number) pairT3.component2()).intValue();
        if (iIntValue == -1 || iIntValue2 == -1) {
            return;
        }
        ((r) q2()).w0(iIntValue, iIntValue2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Q2(final n0 n0Var, List list) {
        RecyclerView recyclerView;
        androidx.recyclerview.widget.r rVar = n0Var.cardAdapter;
        if (rVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardAdapter");
            rVar = null;
        }
        rVar.submitList(list);
        ep.v vVarM3 = n0Var.m3();
        Intrinsics.checkNotNull(list);
        vVarM3.v(list);
        if (!n0Var.isHidden() && n0Var.isFragmentVisible) {
            ((r) n0Var.q2()).s0(list);
            ((r) n0Var.q2()).x0(list);
        }
        u10.k kVar = n0Var.binding;
        if (kVar != null && (recyclerView = kVar.listvw) != null) {
            recyclerView.post(new Runnable() { // from class: m10.d0
                @Override // java.lang.Runnable
                public final void run() {
                    n0.R2(this.a);
                }
            });
        }
        return Unit.INSTANCE;
    }

    private final void Q3(boolean shouldShowMap) {
        com.disney.wdpro.facilityui.fragments.g0 g0Var;
        com.disney.wdpro.facilityui.fragments.g0 g0Var2;
        if (shouldShowMap) {
            if (getChildFragmentManager().n0(k6.mapContainer) == null && (g0Var2 = this.mapFragment) != null) {
                getChildFragmentManager().r().b(k6.mapContainer, g0Var2).k();
            }
            f3().mapWrapper.setVisibility(0);
            return;
        }
        f3().mapWrapper.setVisibility(8);
        if (getChildFragmentManager().n0(k6.mapContainer) == null || (g0Var = this.mapFragment) == null) {
            return;
        }
        getChildFragmentManager().r().u(g0Var).k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R2(n0 n0Var) {
        if (!n0Var.isAdded() || n0Var.getView() == null) {
            return;
        }
        n0Var.P3();
    }

    private final void R3(int verticalOffset) {
        AppBarLayout appBarLayout;
        Window window;
        u10.k kVar = this.binding;
        if ((kVar != null ? kVar.appBarLayout : null) == null || kVar == null || (appBarLayout = kVar.appBarLayout) == null) {
            return;
        }
        e20.c cVarC3 = c3();
        int totalScrollRange = appBarLayout.getTotalScrollRange();
        String str = this.startStatusBarColor;
        if (str == null) {
            str = "#000000";
        }
        StatusBarAnimationData statusBarAnimationDataB = cVarC3.b(totalScrollRange, verticalOffset, str, "#FFFFFF");
        androidx.fragment.app.r activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setStatusBarColor(Color.parseColor(statusBarAnimationDataB.getBackgroundColor()));
        }
        this.statusBarVisibility = Integer.valueOf(statusBarAnimationDataB.getStatusBarVisibility());
        S3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S2(n0 n0Var, r.NavigateDeepLinkData navigateDeepLinkData) {
        Intrinsics.checkNotNullParameter(navigateDeepLinkData, "it");
        n0Var.s3(navigateDeepLinkData);
        return Unit.INSTANCE;
    }

    private final void S3() {
        Window window;
        View decorView;
        Integer num = this.statusBarVisibility;
        if (num != null) {
            int iIntValue = num.intValue();
            androidx.fragment.app.r activity = getActivity();
            if (activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) {
                return;
            }
            decorView.setSystemUiVisibility(iIntValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T2(n0 n0Var, Unit unit) {
        ((r) n0Var.q2()).refresh();
        return Unit.INSTANCE;
    }

    private final Pair<Integer, Integer> T3() {
        RecyclerView recyclerView;
        u10.k kVar = this.binding;
        RecyclerView.q layoutManager = (kVar == null || (recyclerView = kVar.listvw) == null) ? null : recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        return linearLayoutManager == null ? TuplesKt.to(-1, -1) : TuplesKt.to(Integer.valueOf(linearLayoutManager.findFirstVisibleItemPosition()), Integer.valueOf(linearLayoutManager.findLastVisibleItemPosition()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U2(List list) {
        return Unit.INSTANCE;
    }

    private final void V2() {
        ((r) q2()).refresh();
    }

    private final void W2() {
        if (l3().d()) {
            ((z5) l3().c()).a();
        }
    }

    private final void X2() {
        Context context = getContext();
        AccessibilityManager accessibilityManager = null;
        Object systemService = context != null ? context.getSystemService("accessibility") : null;
        AccessibilityManager accessibilityManager2 = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        if (accessibilityManager2 != null) {
            if (accessibilityManager2.isEnabled() && AccessibilityManagerExtensionsKt.isScreenReaderOn(accessibilityManager2)) {
                accessibilityManager = accessibilityManager2;
            }
            if (accessibilityManager != null) {
                View viewRequireView = requireView();
                Intrinsics.checkNotNull(viewRequireView);
                viewRequireView.postDelayed(new d(accessibilityManager, viewRequireView), 500L);
            }
        }
    }

    private final void Y2() {
        e3().e(this);
    }

    private final void Z2() {
        Y2();
    }

    private final void a3() {
        h3().c(this);
    }

    private final u10.b f3() {
        u10.b bVar = this._dashboardHeaderBinding;
        Intrinsics.checkNotNull(bVar);
        return bVar;
    }

    private final q80.r n3(Context context) {
        q80.r rVar = new q80.r((Map) null, (Map) null, false, 7, (DefaultConstructorMarker) null);
        wo.f fVar = wo.f.LOCATION;
        rVar.b(fVar, new q80.p(k3().c(o6.cb_permissions_locationTitle), k3().c(o6.cb_permissions_locationMessage)));
        rVar.a(fVar, new q80.p((String) null, k3().c(o6.cb_permissions_locationMessageDeniedPermanently)));
        rVar.a(wo.f.BLUETOOTH_CONNECT, new q80.p((String) null, k3().c(o6.cb_permissions_bluetoothMessageDeniedPermanently)));
        rVar.a(wo.f.BLUETOOTH_SCAN, new q80.p((String) null, k3().c(o6.cb_permissions_bluetoothMessageDeniedPermanently)));
        rVar.a(wo.f.BLUETOOTH_ADVERTISE, new q80.p((String) null, k3().c(o6.cb_permissions_bluetoothMessageDeniedPermanently)));
        rVar.a(wo.f.NOTIFICATIONS, new q80.p((String) null, k3().c(o6.cb_permissions_notificationsMessageDeniedPermanently)));
        return rVar;
    }

    private final void s3(r.NavigateDeepLinkData navigateDeepLinkData) {
        if (navigateDeepLinkData != null) {
            if (StringsKt.contains$default(navigateDeepLinkData.getUrl(), "locationPermissions", false, 2, (Object) null)) {
                q80.c0.b(i3(), this, 3002, 2000, (q80.s) null, 8, (Object) null);
                return;
            }
            if (StringsKt.contains$default(navigateDeepLinkData.getUrl(), "bluetoothPermissions", false, 2, (Object) null)) {
                Z2();
                return;
            }
            if (StringsKt.contains$default(navigateDeepLinkData.getUrl(), "notificationsPermissions", false, 2, (Object) null)) {
                a3();
                return;
            }
            if (StringsKt.contains$default(navigateDeepLinkData.getUrl(), "cancelModule", false, 2, (Object) null)) {
                if (navigateDeepLinkData.b("moduleId") != null) {
                    V2();
                    return;
                }
                return;
            }
            if (StringsKt.contains$default(navigateDeepLinkData.getUrl(), "ParkReservationCleanCache", false, 2, (Object) null)) {
                W2();
                String content = navigateDeepLinkData.getContent();
                if (content != null) {
                    s3(new r.NavigateDeepLinkData(content, null, 2, null));
                    return;
                }
                return;
            }
            if (Patterns.WEB_URL.matcher(navigateDeepLinkData.getUrl()).matches()) {
                ((com.disney.wdpro.commons.f) this).childNavigator.t(Uri.parse(navigateDeepLinkData.getUrl())).l().navigate();
                return;
            }
            com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.f) this).childNavigator;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            DeepLinkNavigationEntry.b bVarT = cVar.t(com.disney.wdpro.commons.deeplink.g0.a(contextRequireContext, navigateDeepLinkData.getUrl()));
            String content2 = navigateDeepLinkData.getContent();
            if (content2 != null) {
                Bundle bundle = new Bundle();
                bundle.putString("actionContentKey", content2);
                bVarT.o(bundle);
            }
            bVarT.navigate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t3(n0 n0Var, AppBarLayout appBarLayout, int i) {
        if (i == 0) {
            n0Var.mCurrentState = b.EXPANDED;
        } else if (Math.abs(i) >= appBarLayout.getTotalScrollRange()) {
            n0Var.mCurrentState = b.COLLAPSED;
        } else {
            n0Var.mCurrentState = b.IDLE;
        }
        n0Var.R3(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void u3() throws NoWhenBranchMatchedException {
        t80.e eVar = this.adapterObserver;
        if (eVar != null) {
            eVar.b();
        }
        g1 g1Var = this.mapPeekViewModel;
        if (g1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapPeekViewModel");
            g1Var = null;
        }
        g1Var.m1();
        ((r) q2()).t0();
        R3(0);
    }

    private final void v3() {
        ((r) q2()).refresh();
        View view = getView();
        if (view != null) {
            view.postDelayed(new Runnable() { // from class: m10.x
                @Override // java.lang.Runnable
                public final void run() {
                    n0.w3(this.a);
                }
            }, 2000L);
        }
        E3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w3(n0 n0Var) {
        v20.e eVar = n0Var.moreViewModel;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreViewModel");
            eVar = null;
        }
        eVar.e0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x3(n0 n0Var, View view) {
        n0Var.startActivity(new Intent(n0Var.getContext(), (Class<?>) FinderActivity.class).putExtra("TAB_POSITION", 1).setFlags(603979776));
    }

    private final void y3() {
        g.e activityResultRegistry = requireActivity().getActivityResultRegistry();
        H3(g3().i(this, this, activityResultRegistry, new Function1() { // from class: m10.g0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(n0.z3(this.a, (ActivityResult) obj));
            }
        }));
        G3(g3().g(this, this, activityResultRegistry, new Function1() { // from class: m10.h0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(n0.A3(this.a, (Map) obj));
            }
        }));
        J3(g3().n(this, this, activityResultRegistry, new Function1() { // from class: m10.i0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(n0.B3(this.a, (ActivityResult) obj));
            }
        }));
        I3(g3().l(this, this, activityResultRegistry, new Function1() { // from class: m10.j0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(n0.C3(this.a, (Map) obj));
            }
        }));
        K3(g3().q(this, this, activityResultRegistry, new Function1() { // from class: m10.k0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(n0.D3(this.a, ((Boolean) obj).booleanValue()));
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z3(n0 n0Var, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "activityResult");
        if (activityResult.b() != -1) {
            return false;
        }
        com.disney.wdpro.park.analytics.f.B(n0Var.b3(), null, 1, null);
        return true;
    }

    public void G3(g.b<String[]> bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.bluetoothPermissionLauncher = bVar;
    }

    public void H3(g.b<Intent> bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.bluetoothServiceLauncher = bVar;
    }

    public void I3(g.b<String[]> bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.locationPermissionLauncher = bVar;
    }

    public void J3(g.b<IntentSenderRequest> bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.locationServiceLauncher = bVar;
    }

    public void K3(g.b<String> bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.notificationsPermissionLauncher = bVar;
    }

    public /* bridge */ Context asContext() {
        return super/*wo.h*/.asContext();
    }

    public g.b<String> b1() {
        g.b<String> bVar = this.notificationsPermissionLauncher;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("notificationsPermissionLauncher");
        return null;
    }

    public g.b<Intent> b2() {
        g.b<Intent> bVar = this.bluetoothServiceLauncher;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bluetoothServiceLauncher");
        return null;
    }

    public final com.disney.wdpro.park.analytics.f b3() {
        com.disney.wdpro.park.analytics.f fVar = this.analyticsUtil;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsUtil");
        return null;
    }

    public final e20.c c3() {
        e20.c cVar = this.appBarStatusAnimationHelper;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appBarStatusAnimationHelper");
        return null;
    }

    public final ep.d d3() {
        ep.d dVar = this.appLifeCycleState;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appLifeCycleState");
        return null;
    }

    public final q80.b e3() {
        q80.b bVar = this.bluetoothSettingsHelper;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bluetoothSettingsHelper");
        return null;
    }

    public final n70.g g3() {
        n70.g gVar = this.launcherRegistration;
        if (gVar != null) {
            return gVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("launcherRegistration");
        return null;
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public /* bridge */ List<View> getInsetMarginViews() {
        return super.getInsetMarginViews();
    }

    public List<RecyclerView> getInsetTargetViews() {
        u10.k kVar = this.binding;
        return CollectionsKt.listOfNotNull(kVar != null ? kVar.listvw : null);
    }

    public g.b<String[]> getLocationPermissionLauncher() {
        g.b<String[]> bVar = this.locationPermissionLauncher;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationPermissionLauncher");
        return null;
    }

    public g.b<IntentSenderRequest> getLocationServiceLauncher() {
        g.b<IntentSenderRequest> bVar = this.locationServiceLauncher;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationServiceLauncher");
        return null;
    }

    public final q80.n h3() {
        q80.n nVar = this.notificationsSettingsHelper;
        if (nVar != null) {
            return nVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("notificationsSettingsHelper");
        return null;
    }

    public void handleAction(Action action, Map<String, String> analytics) {
        Intrinsics.checkNotNullParameter(action, "action");
        l.s((l) q2(), action, analytics, null, 4, null);
    }

    public final q80.m i3() {
        q80.m mVar = this.onboardingLocationSettings;
        if (mVar != null) {
            return mVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("onboardingLocationSettings");
        return null;
    }

    /* JADX INFO: renamed from: j3, reason: merged with bridge method [inline-methods] */
    public r p2(u1.c factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (r) v1.d(requireActivity(), factory).a(r.class);
    }

    public final ep.q k3() {
        ep.q qVar = this.parkLibLocalizationUtils;
        if (qVar != null) {
            return qVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkLibLocalizationUtils");
        return null;
    }

    public final com.google.common.base.m<z5> l3() {
        com.google.common.base.m<z5> mVar = this.parkReservationApiClient;
        if (mVar != null) {
            return mVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkReservationApiClient");
        return null;
    }

    public final ep.v m3() {
        ep.v vVar = this.performanceTrackingUtil;
        if (vVar != null) {
            return vVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("performanceTrackingUtil");
        return null;
    }

    public g.b<String[]> o1() {
        g.b<String[]> bVar = this.bluetoothPermissionLauncher;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bluetoothPermissionLauncher");
        return null;
    }

    public final q80.a0 o3() {
        q80.a0 a0Var = this.permissionsUtil;
        if (a0Var != null) {
            return a0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("permissionsUtil");
        return null;
    }

    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.mapPeekViewModel = v1.d(requireActivity(), r3()).a(f2.class);
        this.moreViewModel = (v20.e) v1.d(requireActivity(), r3()).a(v20.e.class);
    }

    public void onCreate(Bundle savedInstanceState) {
        super/*com.disney.wdpro.commons.f*/.onCreate(savedInstanceState);
        m3().q();
    }

    @Subscribe
    public final void onCreateAccountDataEvent(ProfileManager.CreateAccountDataEvent createAccountDataEvent) {
        Intrinsics.checkNotNullParameter(createAccountDataEvent, "createAccountDataEvent");
        ((r) q2()).refresh();
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        u10.k kVarC = u10.k.c(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(kVarC, "inflate(...)");
        this.binding = kVarC;
        this._dashboardHeaderBinding = u10.b.a(kVarC.getRoot());
        return kVarC.getRoot();
    }

    public void onDestroyView() {
        super/*com.disney.wdpro.commons.f*/.onDestroyView();
        this.binding = null;
        this._dashboardHeaderBinding = null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onHiddenChanged(boolean hidden) throws NoWhenBranchMatchedException {
        super/*com.disney.wdpro.commons.f*/.onHiddenChanged(hidden);
        androidx.fragment.app.m0 m0VarR = getChildFragmentManager().r();
        Intrinsics.checkNotNullExpressionValue(m0VarR, "beginTransaction(...)");
        for (Fragment fragment : getChildFragmentManager().E0()) {
            if (hidden) {
                m0VarR.s(fragment);
            } else {
                m0VarR.B(fragment);
            }
        }
        m0VarR.m();
        if (hidden) {
            u3();
            O3();
        } else {
            g1 g1Var = this.mapPeekViewModel;
            if (g1Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapPeekViewModel");
                g1Var = null;
            }
            g1Var.s1();
            v3();
            P3();
        }
        R3(0);
        E3();
    }

    @Subscribe
    public final void onLoginDataEvent(ProfileManager.LoginDataEvent loginDataEvent) {
        Intrinsics.checkNotNullParameter(loginDataEvent, "loginDataEvent");
        p3().r("login");
        ((r) q2()).refresh();
    }

    @Subscribe
    public final void onLogoutEvent(ProfileManager.LogoutDataEvent logoutDataEvent) {
        Intrinsics.checkNotNullParameter(logoutDataEvent, "logoutDataEvent");
        p3().r("logout");
        ((r) q2()).r0();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onPause() throws NoWhenBranchMatchedException {
        p3().r("didDisappear");
        u3();
        if (!isHidden()) {
            O3();
        }
        this.isFragmentVisible = false;
        super/*com.disney.wdpro.commons.f*/.onPause();
    }

    public void onResume() {
        super/*com.disney.wdpro.commons.f*/.onResume();
        this.isFragmentVisible = true;
        if (!isHidden()) {
            X2();
            v3();
            if (!q3().b()) {
                g1 g1Var = this.mapPeekViewModel;
                if (g1Var == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mapPeekViewModel");
                    g1Var = null;
                }
                g1Var.s1();
            }
            t80.e eVar = this.adapterObserver;
            if (eVar != null) {
                eVar.b();
            }
        }
        d3().b();
        if (q3().b()) {
            p3().r("dashboardViewUnderTutorial");
        } else {
            p3().r("willEnterForeground");
        }
        R3(0);
    }

    public void onStart() {
        super/*com.disney.wdpro.commons.f*/.onStart();
        if (Build.VERSION.SDK_INT >= 33) {
            F3();
        }
        p3().r("didAppear");
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        CoordinatorLayout coordinatorLayout;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        RecyclerView.h hVar = null;
        this.cardAdapter = new CardAdapter(this, (com.squareup.picasso.j0) null, 2, (DefaultConstructorMarker) null);
        u10.k kVar = this.binding;
        if (kVar != null && (recyclerView = kVar.listvw) != null) {
            recyclerView.setHasFixedSize(true);
            recyclerView.setItemAnimator(new androidx.recyclerview.widget.g());
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            recyclerView.s(new a(contextRequireContext, 8.0f));
            recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
            RecyclerView.h hVar2 = this.cardAdapter;
            if (hVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cardAdapter");
                hVar2 = null;
            }
            recyclerView.setAdapter(hVar2);
            RecyclerView.q layoutManager = recyclerView.getLayoutManager();
            if (layoutManager != null) {
                t80.e eVar = new t80.e(layoutManager);
                RecyclerView.h hVar3 = this.cardAdapter;
                if (hVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cardAdapter");
                } else {
                    hVar = hVar3;
                }
                hVar.registerAdapterDataObserver(eVar);
                this.adapterObserver = eVar;
            }
            recyclerView.w(new e());
        }
        u10.k kVar2 = this.binding;
        if (kVar2 != null && (coordinatorLayout = kVar2.coordinator) != null) {
            coordinatorLayout.setAccessibilityDelegate(new f());
        }
        f3().mapClick.setOnClickListener(new View.OnClickListener() { // from class: m10.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                n0.x3(this.a, view2);
            }
        });
        if (this.mapFragment == null) {
            this.mapFragment = com.disney.wdpro.facilityui.fragments.g0.a.b(com.disney.wdpro.facilityui.fragments.g0.Companion, false, true, true, false, false, false, false, 1, (Object) null);
        }
        f3().headerImgvw.setContentDescription(k3().b(o6.cb_dashboardConfig_themeableHeaderAccessibilityHeader, k3().a(o6.cb_dashboardConfig_accessibilityAppName)));
        p3().r("willAppear");
        M2();
        y3();
    }

    public final q10.c p3() {
        q10.c cVar = this.themeableHeaderNewRelicHelper;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("themeableHeaderNewRelicHelper");
        return null;
    }

    public final a30.o q3() {
        a30.o oVar = this.tutorailUtils;
        if (oVar != null) {
            return oVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tutorailUtils");
        return null;
    }

    public final u1.c r3() {
        u1.c cVar = this.viewModelProviderFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelProviderFactory");
        return null;
    }

    public void handleAction(Action action, Map<String, String> analytics, Set<String> forceAnalyticsKeys) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(forceAnalyticsKeys, "forceAnalyticsKeys");
        ((r) q2()).handleAction(action, analytics, forceAnalyticsKeys);
    }
}
