package com.disney.wdpro.park.dashboard;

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
import com.disney.wdpro.facilityui.viewmodels.f2;
import com.disney.wdpro.facilityui.viewmodels.g1;
import com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider;
import com.disney.wdpro.ma.accessibility.AccessibilityManagerExtensionsKt;
import com.disney.wdpro.park.activities.FinderActivity;
import com.disney.wdpro.park.dashboard.sources.ThemeableHeaderDetails;
import com.disney.wdpro.park.dashboard.sources.ThemeableHeaderProfileDetails;
import com.disney.wdpro.park.helpers.StatusBarAnimationData;
import com.disney.wdpro.park.i6;
import com.disney.wdpro.park.t6;
import com.disney.wdpro.park.u6;
import com.disney.wdpro.park.v6;
import com.disney.wdpro.park.z6;
import com.disney.wdpro.photopass_plus.abtesting.ExperienceConstants;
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
import com.squareup.picasso.Transformation;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000®\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u009b\u00022\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t:\u0004\u009c\u0002\u009d\u0002B\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u000bJ\u000f\u0010\u001d\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u000bJ\u001b\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\fH\u0002¢\u0006\u0004\b\"\u0010\u000bJ\u000f\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010\u000bJ\u000f\u0010$\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010\u000bJ\u0017\u0010&\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u001fH\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\fH\u0002¢\u0006\u0004\b(\u0010\u000bJ\u0017\u0010*\u001a\u00020)2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\fH\u0002¢\u0006\u0004\b,\u0010\u000bJ\u000f\u0010-\u001a\u00020\fH\u0002¢\u0006\u0004\b-\u0010\u000bJ\u000f\u0010.\u001a\u00020\fH\u0002¢\u0006\u0004\b.\u0010\u000bJ\u0017\u00101\u001a\u00020\f2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\fH\u0002¢\u0006\u0004\b3\u0010\u000bJ\u000f\u00104\u001a\u00020\fH\u0002¢\u0006\u0004\b4\u0010\u000bJ\u000f\u00105\u001a\u00020\fH\u0002¢\u0006\u0004\b5\u0010\u000bJ\u000f\u00106\u001a\u00020\fH\u0002¢\u0006\u0004\b6\u0010\u000bJ\u0017\u00108\u001a\u00020\f2\u0006\u00107\u001a\u00020/H\u0002¢\u0006\u0004\b8\u00102J\u000f\u00109\u001a\u00020\fH\u0002¢\u0006\u0004\b9\u0010\u000bJ\u0015\u0010<\u001a\b\u0012\u0004\u0012\u00020;0:H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010@\u001a\u00020\u00022\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\bB\u0010CJ\u0019\u0010F\u001a\u00020\f2\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bF\u0010GJ-\u0010M\u001a\u0004\u0018\u00010L2\u0006\u0010I\u001a\u00020H2\b\u0010K\u001a\u0004\u0018\u00010J2\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\fH\u0016¢\u0006\u0004\bO\u0010\u000bJ!\u0010Q\u001a\u00020\f2\u0006\u0010P\u001a\u00020L2\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\fH\u0016¢\u0006\u0004\bS\u0010\u000bJ\u000f\u0010T\u001a\u00020\fH\u0016¢\u0006\u0004\bT\u0010\u000bJ\u000f\u0010U\u001a\u00020\fH\u0016¢\u0006\u0004\bU\u0010\u000bJ\u0017\u0010W\u001a\u00020\f2\u0006\u0010V\u001a\u00020/H\u0016¢\u0006\u0004\bW\u00102J-\u0010]\u001a\u00020\f2\u0006\u0010Y\u001a\u00020X2\u0014\u0010\\\u001a\u0010\u0012\u0004\u0012\u00020[\u0012\u0004\u0012\u00020[\u0018\u00010ZH\u0016¢\u0006\u0004\b]\u0010^J;\u0010]\u001a\u00020\f2\u0006\u0010Y\u001a\u00020X2\u0014\u0010\\\u001a\u0010\u0012\u0004\u0012\u00020[\u0012\u0004\u0012\u00020[\u0018\u00010Z2\f\u0010`\u001a\b\u0012\u0004\u0012\u00020[0_H\u0016¢\u0006\u0004\b]\u0010aJ\u000f\u0010b\u001a\u00020[H\u0016¢\u0006\u0004\bb\u0010cJ\u0017\u0010f\u001a\u00020\f2\u0006\u0010e\u001a\u00020dH\u0007¢\u0006\u0004\bf\u0010gJ\u0017\u0010j\u001a\u00020\f2\u0006\u0010i\u001a\u00020hH\u0007¢\u0006\u0004\bj\u0010kJ\u0017\u0010n\u001a\u00020\f2\u0006\u0010m\u001a\u00020lH\u0007¢\u0006\u0004\bn\u0010oR(\u0010r\u001a\b\u0012\u0004\u0012\u00020q0p8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR.\u0010y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020[0x0p8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\by\u0010s\u001a\u0004\bz\u0010u\"\u0004\b{\u0010wR(\u0010}\u001a\b\u0012\u0004\u0012\u00020|0p8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b}\u0010s\u001a\u0004\b~\u0010u\"\u0004\b\u007f\u0010wR2\u0010\u0080\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020[0x0p8\u0016@\u0016X\u0096.¢\u0006\u0015\n\u0005\b\u0080\u0001\u0010s\u001a\u0005\b\u0081\u0001\u0010u\"\u0005\b\u0082\u0001\u0010wR,\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020[0p8\u0016@\u0016X\u0096.¢\u0006\u0015\n\u0005\b\u0083\u0001\u0010s\u001a\u0005\b\u0084\u0001\u0010u\"\u0005\b\u0085\u0001\u0010wR\u0019\u0010\u0086\u0001\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001b\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001b\u0010\u008a\u0001\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001b\u0010\u008c\u0001\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008b\u0001R)\u0010\u008d\u0001\u001a\u00020>8\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R*\u0010\u0094\u0001\u001a\u00030\u0093\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001R*\u0010\u009b\u0001\u001a\u00030\u009a\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001\"\u0006\b\u009f\u0001\u0010 \u0001R*\u0010¢\u0001\u001a\u00030¡\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¢\u0001\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001R*\u0010©\u0001\u001a\u00030¨\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0006\b\u00ad\u0001\u0010®\u0001R*\u0010°\u0001\u001a\u00030¯\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b°\u0001\u0010±\u0001\u001a\u0006\b²\u0001\u0010³\u0001\"\u0006\b´\u0001\u0010µ\u0001R1\u0010¸\u0001\u001a\n\u0012\u0005\u0012\u00030·\u00010¶\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¸\u0001\u0010¹\u0001\u001a\u0006\bº\u0001\u0010»\u0001\"\u0006\b¼\u0001\u0010½\u0001R*\u0010¿\u0001\u001a\u00030¾\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¿\u0001\u0010À\u0001\u001a\u0006\bÁ\u0001\u0010Â\u0001\"\u0006\bÃ\u0001\u0010Ä\u0001R*\u0010Æ\u0001\u001a\u00030Å\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÆ\u0001\u0010Ç\u0001\u001a\u0006\bÈ\u0001\u0010É\u0001\"\u0006\bÊ\u0001\u0010Ë\u0001R*\u0010Í\u0001\u001a\u00030Ì\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÍ\u0001\u0010Î\u0001\u001a\u0006\bÏ\u0001\u0010Ð\u0001\"\u0006\bÑ\u0001\u0010Ò\u0001R*\u0010Ô\u0001\u001a\u00030Ó\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÔ\u0001\u0010Õ\u0001\u001a\u0006\bÖ\u0001\u0010×\u0001\"\u0006\bØ\u0001\u0010Ù\u0001R*\u0010Û\u0001\u001a\u00030Ú\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bÛ\u0001\u0010Ü\u0001\u001a\u0006\bÝ\u0001\u0010Þ\u0001\"\u0006\bß\u0001\u0010à\u0001R*\u0010â\u0001\u001a\u00030á\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bâ\u0001\u0010ã\u0001\u001a\u0006\bä\u0001\u0010å\u0001\"\u0006\bæ\u0001\u0010ç\u0001R*\u0010é\u0001\u001a\u00030è\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bé\u0001\u0010ê\u0001\u001a\u0006\bë\u0001\u0010ì\u0001\"\u0006\bí\u0001\u0010î\u0001R*\u0010ð\u0001\u001a\u00030ï\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bð\u0001\u0010ñ\u0001\u001a\u0006\bò\u0001\u0010ó\u0001\"\u0006\bô\u0001\u0010õ\u0001R*\u0010÷\u0001\u001a\u00030ö\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b÷\u0001\u0010ø\u0001\u001a\u0006\bù\u0001\u0010ú\u0001\"\u0006\bû\u0001\u0010ü\u0001R\u001c\u0010þ\u0001\u001a\u0005\u0018\u00010ý\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bþ\u0001\u0010ÿ\u0001R\u001c\u0010\u0081\u0002\u001a\u0005\u0018\u00010\u0080\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0002\u0010\u0082\u0002R\u001a\u0010\u0084\u0002\u001a\u00030\u0083\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0084\u0002\u0010\u0085\u0002R\u001c\u0010\u0087\u0002\u001a\u0005\u0018\u00010\u0086\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0002\u0010\u0088\u0002R\u001c\u0010\u008a\u0002\u001a\u0005\u0018\u00010\u0089\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0002\u0010\u008b\u0002R\u001a\u0010\u008d\u0002\u001a\u00030\u008c\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0002\u0010\u008e\u0002R\u0018\u0010\u0090\u0002\u001a\u00030\u008f\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0002\u0010\u0091\u0002R\u001a\u0010\u0093\u0002\u001a\u00030\u0092\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0093\u0002\u0010\u0094\u0002R\u001a\u0010\u0096\u0002\u001a\u00030\u0095\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0096\u0002\u0010\u0097\u0002R\u0018\u0010\u009a\u0002\u001a\u00030\u0089\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0098\u0002\u0010\u0099\u0002¨\u0006\u009e\u0002"}, d2 = {"Lcom/disney/wdpro/park/dashboard/n0;", "Lcom/disney/wdpro/commons/viewmodels/b;", "Lcom/disney/wdpro/park/dashboard/r;", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "Lcom/disney/wdpro/support/bottombar/b0;", "Lcom/disney/wdpro/support/permissions/a;", "Lcn/a;", "Lcom/disney/wdpro/support/permissions/l;", "Lcn/b;", "Lcn/c;", "<init>", "()V", "", "C0", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/park/dashboard/sources/m0;", "themableHeaderData", "J1", "(Landroid/content/Context;Lcom/disney/wdpro/park/dashboard/sources/m0;)V", "Lcom/disney/wdpro/park/dashboard/sources/n0;", "profileDetails", "L1", "(Landroid/content/Context;Lcom/disney/wdpro/park/dashboard/sources/n0;)V", "Lcom/disney/wdpro/park/dashboard/r$b;", "navigateDeepLinkData", "o1", "(Lcom/disney/wdpro/park/dashboard/r$b;)V", "Q0", "w1", "Lkotlin/Pair;", "", "T1", "()Lkotlin/Pair;", "O1", "N1", "R0", "verticalOffset", "R1", "(I)V", "C1", "Lcom/disney/wdpro/support/permissions/r;", "i1", "(Landroid/content/Context;)Lcom/disney/wdpro/support/permissions/r;", "T0", "S0", "U0", "", "showHeader", "M1", "(Z)V", "P0", "r1", "s1", "S1", "shouldShowMap", "P1", "D1", "", "Landroidx/recyclerview/widget/RecyclerView;", "getInsetTargetViews", "()Ljava/util/List;", "Landroidx/lifecycle/u1$c;", "factory", "d1", "(Landroidx/lifecycle/u1$c;)Lcom/disney/wdpro/park/dashboard/r;", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroyView", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "onResume", "onPause", "hidden", "onHiddenChanged", "Lcom/disney/wdpro/support/dashboard/Action;", "action", "", "", "analytics", "handleAction", "(Lcom/disney/wdpro/support/dashboard/Action;Ljava/util/Map;)V", "", "forceAnalyticsKeys", "(Lcom/disney/wdpro/support/dashboard/Action;Ljava/util/Map;Ljava/util/Set;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "loginDataEvent", "u1", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$CreateAccountDataEvent;", "createAccountDataEvent", "q1", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$CreateAccountDataEvent;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LogoutDataEvent;", "logoutDataEvent", "onLogoutEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LogoutDataEvent;)V", "Lg/c;", "Landroid/content/Intent;", "bluetoothServiceLauncher", "Lg/c;", "J0", "()Lg/c;", "F1", "(Lg/c;)V", "", "bluetoothPermissionLauncher", "i0", "E1", "Landroidx/activity/result/IntentSenderRequest;", "locationServiceLauncher", "getLocationServiceLauncher", "H1", "locationPermissionLauncher", "getLocationPermissionLauncher", "G1", "notificationsPermissionLauncher", "g0", "I1", "isFragmentVisible", "Z", "statusBarVisibility", "Ljava/lang/Integer;", "startStatusBarColor", "Ljava/lang/String;", "greetingText", "viewModelProviderFactory", "Landroidx/lifecycle/u1$c;", "n1", "()Landroidx/lifecycle/u1$c;", "setViewModelProviderFactory$park_lib_release", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/park/util/t;", "performanceTrackingUtil", "Lcom/disney/wdpro/park/util/t;", "g1", "()Lcom/disney/wdpro/park/util/t;", "setPerformanceTrackingUtil$park_lib_release", "(Lcom/disney/wdpro/park/util/t;)V", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;", "authenticationDataProvider", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;", "getAuthenticationDataProvider$park_lib_release", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;", "setAuthenticationDataProvider$park_lib_release", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;)V", "Lcom/disney/wdpro/park/util/d;", "appLifeCycleState", "Lcom/disney/wdpro/park/util/d;", "X0", "()Lcom/disney/wdpro/park/util/d;", "setAppLifeCycleState", "(Lcom/disney/wdpro/park/util/d;)V", "Lcom/disney/wdpro/park/tutorial/p;", "tutorailUtils", "Lcom/disney/wdpro/park/tutorial/p;", "m1", "()Lcom/disney/wdpro/park/tutorial/p;", "setTutorailUtils", "(Lcom/disney/wdpro/park/tutorial/p;)V", "Lcom/disney/wdpro/park/analytics/f;", "analyticsUtil", "Lcom/disney/wdpro/park/analytics/f;", "V0", "()Lcom/disney/wdpro/park/analytics/f;", "setAnalyticsUtil", "(Lcom/disney/wdpro/park/analytics/f;)V", "Lcom/google/common/base/p;", "Lcom/disney/wdpro/park/i6;", "parkReservationApiClient", "Lcom/google/common/base/p;", "f1", "()Lcom/google/common/base/p;", "setParkReservationApiClient", "(Lcom/google/common/base/p;)V", "Lcom/disney/wdpro/park/helpers/c;", "appBarStatusAnimationHelper", "Lcom/disney/wdpro/park/helpers/c;", "W0", "()Lcom/disney/wdpro/park/helpers/c;", "setAppBarStatusAnimationHelper", "(Lcom/disney/wdpro/park/helpers/c;)V", "Lcom/disney/wdpro/support/util/w;", "mediaTypeUtil", "Lcom/disney/wdpro/support/util/w;", "getMediaTypeUtil", "()Lcom/disney/wdpro/support/util/w;", "setMediaTypeUtil", "(Lcom/disney/wdpro/support/util/w;)V", "Lcom/disney/wdpro/park/dashboard/utils/c;", "themeableHeaderNewRelicHelper", "Lcom/disney/wdpro/park/dashboard/utils/c;", "l1", "()Lcom/disney/wdpro/park/dashboard/utils/c;", "setThemeableHeaderNewRelicHelper", "(Lcom/disney/wdpro/park/dashboard/utils/c;)V", "Lcom/disney/wdpro/park/util/o;", "parkLibLocalizationUtils", "Lcom/disney/wdpro/park/util/o;", "e1", "()Lcom/disney/wdpro/park/util/o;", "setParkLibLocalizationUtils", "(Lcom/disney/wdpro/park/util/o;)V", "Lk80/g;", "launcherRegistration", "Lk80/g;", "a1", "()Lk80/g;", "setLauncherRegistration$park_lib_release", "(Lk80/g;)V", "Lcom/disney/wdpro/support/permissions/m;", "onboardingLocationSettings", "Lcom/disney/wdpro/support/permissions/m;", "c1", "()Lcom/disney/wdpro/support/permissions/m;", "setOnboardingLocationSettings$park_lib_release", "(Lcom/disney/wdpro/support/permissions/m;)V", "Lcom/disney/wdpro/support/permissions/b;", "bluetoothSettingsHelper", "Lcom/disney/wdpro/support/permissions/b;", "Y0", "()Lcom/disney/wdpro/support/permissions/b;", "setBluetoothSettingsHelper", "(Lcom/disney/wdpro/support/permissions/b;)V", "Lcom/disney/wdpro/support/permissions/n;", "notificationsSettingsHelper", "Lcom/disney/wdpro/support/permissions/n;", "b1", "()Lcom/disney/wdpro/support/permissions/n;", "setNotificationsSettingsHelper", "(Lcom/disney/wdpro/support/permissions/n;)V", "Lcom/disney/wdpro/support/permissions/a0;", "permissionsUtil", "Lcom/disney/wdpro/support/permissions/a0;", "j1", "()Lcom/disney/wdpro/support/permissions/a0;", "setPermissionsUtil", "(Lcom/disney/wdpro/support/permissions/a0;)V", "Lcom/disney/wdpro/facilityui/fragments/g0;", "mapFragment", "Lcom/disney/wdpro/facilityui/fragments/g0;", "Lcom/disney/wdpro/support/recyclerview/i;", "adapterObserver", "Lcom/disney/wdpro/support/recyclerview/i;", "Lcom/disney/wdpro/support/dashboard/CardAdapter;", "cardAdapter", "Lcom/disney/wdpro/support/dashboard/CardAdapter;", "Lg40/k;", "binding", "Lg40/k;", "Lg40/b;", "_dashboardHeaderBinding", "Lg40/b;", "Lcom/disney/wdpro/park/dashboard/n0$b;", "mCurrentState", "Lcom/disney/wdpro/park/dashboard/n0$b;", "Lcom/google/android/material/appbar/AppBarLayout$h;", "offsetListener", "Lcom/google/android/material/appbar/AppBarLayout$h;", "Lcom/disney/wdpro/facilityui/viewmodels/f2;", "mapPeekViewModel", "Lcom/disney/wdpro/facilityui/viewmodels/f2;", "Lcom/disney/wdpro/park/morescreen/viewmodels/e;", "moreViewModel", "Lcom/disney/wdpro/park/morescreen/viewmodels/e;", "Z0", "()Lg40/b;", "dashboardHeaderBinding", "Companion", "a", "b", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHomeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeFragment.kt\ncom/disney/wdpro/park/dashboard/HomeFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,886:1\n257#2,2:887\n192#2,3:893\n192#2,3:896\n1878#3,3:889\n1#4:892\n*S KotlinDebug\n*F\n+ 1 HomeFragment.kt\ncom/disney/wdpro/park/dashboard/HomeFragment\n*L\n368#1:887,2\n686#1:893,3\n821#1:896,3\n400#1:889,3\n*E\n"})
public final class n0 extends com.disney.wdpro.commons.viewmodels.b<r> implements ActionHandler, com.disney.wdpro.support.bottombar.b0, com.disney.wdpro.support.permissions.a, cn.a, com.disney.wdpro.support.permissions.l, cn.b, cn.c {
    public static final long DEBOUNCE_THEMEABLE = 500;

    @NotNull
    public static final String EMPTY_STRING = "";
    public static final long FETCH_NOTIFICATION_DELAY = 2000;

    @NotNull
    public static final String HOME_SCREEN_REPORTER_KEY = "homeKey";

    @NotNull
    public static final String ORIENTATION_HORIZONTAL = "horizontal";

    @NotNull
    public static final String PARK_RESERVATION_ACTION = "ParkReservationCleanCache";

    @Nullable
    private g40.b _dashboardHeaderBinding;

    @Nullable
    private com.disney.wdpro.support.recyclerview.i adapterObserver;

    @Inject
    public com.disney.wdpro.park.analytics.f analyticsUtil;

    @Inject
    public com.disney.wdpro.park.helpers.c appBarStatusAnimationHelper;

    @Inject
    public com.disney.wdpro.dash.couchbase.d appLifeCycleState;

    @Inject
    public AuthenticationDataProvider authenticationDataProvider;

    @Nullable
    private g40.k binding;
    public g.c<String[]> bluetoothPermissionLauncher;
    public g.c<Intent> bluetoothServiceLauncher;

    @Inject
    public com.disney.wdpro.support.permissions.b bluetoothSettingsHelper;
    private CardAdapter cardAdapter;

    @Nullable
    private String greetingText;
    private boolean isFragmentVisible;

    @Inject
    @Named("")
    public k80.g launcherRegistration;
    public g.c<String[]> locationPermissionLauncher;
    public g.c<IntentSenderRequest> locationServiceLauncher;

    @NotNull
    private b mCurrentState;

    @Nullable
    private com.disney.wdpro.facilityui.fragments.g0 mapFragment;
    private f2 mapPeekViewModel;

    @Inject
    public com.disney.wdpro.support.util.w mediaTypeUtil;
    private com.disney.wdpro.park.morescreen.viewmodels.e moreViewModel;
    public g.c<String> notificationsPermissionLauncher;

    @Inject
    public com.disney.wdpro.support.permissions.n notificationsSettingsHelper;

    @NotNull
    private final AppBarLayout.h offsetListener;

    @Inject
    @Named("locationSettingsOnboarding")
    public com.disney.wdpro.support.permissions.m onboardingLocationSettings;

    @Inject
    public com.disney.wdpro.dash.couchbase.o parkLibLocalizationUtils;

    @Inject
    public com.google.common.base.p<i6> parkReservationApiClient;

    @Inject
    public com.disney.wdpro.dash.couchbase.t performanceTrackingUtil;

    @Inject
    public com.disney.wdpro.support.permissions.a0 permissionsUtil;

    @Nullable
    private String startStatusBarColor;

    @Nullable
    private Integer statusBarVisibility;

    @Inject
    public com.disney.wdpro.park.dashboard.utils.c themeableHeaderNewRelicHelper;

    @Inject
    public com.disney.wdpro.park.tutorial.p tutorailUtils;

    @Inject
    public u1.c viewModelProviderFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.park.dashboard.n0$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\tR\u0014\u0010\u000f\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\tR\u0014\u0010\u0010\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/park/dashboard/n0$a;", "", "<init>", "()V", "Lcom/disney/wdpro/park/dashboard/n0;", "a", "()Lcom/disney/wdpro/park/dashboard/n0;", "", "PARK_RESERVATION_ACTION", "Ljava/lang/String;", "", "DEBOUNCE_THEMEABLE", "J", "FETCH_NOTIFICATION_DELAY", "EMPTY_STRING", "HOME_SCREEN_REPORTER_KEY", "ORIENTATION_HORIZONTAL", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final n0 a() {
            return new n0();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/park/dashboard/n0$b;", "", "<init>", "(Ljava/lang/String;I)V", "EXPANDED", "COLLAPSED", "IDLE", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum b {
        EXPANDED,
        COLLAPSED,
        IDLE;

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

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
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
                com.disney.wdpro.support.util.b.d(viewFindFocus);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/disney/wdpro/park/dashboard/n0$e", "Landroidx/recyclerview/widget/RecyclerView$v;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "dx", "dy", "", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e extends RecyclerView.v {
        e() {
        }

        public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            n0.this.O1();
            com.disney.wdpro.support.recyclerview.i iVar = n0.this.adapterObserver;
            if (iVar != null) {
                iVar.b();
            }
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/disney/wdpro/park/dashboard/n0$f", "Landroid/view/View$AccessibilityDelegate;", "Landroid/view/ViewGroup;", ExperienceConstants.HOST, "Landroid/view/View;", "child", "Landroid/view/accessibility/AccessibilityEvent;", "event", "", "onRequestSendAccessibilityEvent", "(Landroid/view/ViewGroup;Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class f extends View.AccessibilityDelegate {
        f() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup host, View child, AccessibilityEvent event) {
            g40.k kVar;
            AppBarLayout appBarLayout;
            RecyclerView recyclerView;
            Intrinsics.checkNotNullParameter(host, ExperienceConstants.HOST);
            Intrinsics.checkNotNullParameter(child, "child");
            Intrinsics.checkNotNullParameter(event, "event");
            if (32768 == event.getEventType()) {
                g40.k kVar2 = n0.this.binding;
                RecyclerView.q layoutManager = (kVar2 == null || (recyclerView = kVar2.listvw) == null) ? null : recyclerView.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                if (((LinearLayoutManager) layoutManager).findFirstCompletelyVisibleItemPosition() == 0 && (kVar = n0.this.binding) != null && (appBarLayout = kVar.appBarLayout) != null) {
                    appBarLayout.setExpanded(true);
                }
            }
            return super.onRequestSendAccessibilityEvent(host, child, event);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class g implements androidx.lifecycle.s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        g(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof androidx.lifecycle.s0) && (obj instanceof FunctionAdapter)) {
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

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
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
        setScreenKey(HOME_SCREEN_REPORTER_KEY);
        setScreenNameAutoSent(false);
        this.mCurrentState = b.IDLE;
        this.offsetListener = new AppBarLayout.h() { // from class: com.disney.wdpro.park.dashboard.f0
            public final void a(AppBarLayout appBarLayout, int i) {
                n0.p1(this.a, appBarLayout, i);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean A1(n0 n0Var, Map map) {
        Intrinsics.checkNotNullParameter(map, "isGranted");
        String[] strArrY = com.disney.wdpro.support.permissions.z.y(map);
        int[] iArrZ = com.disney.wdpro.support.permissions.z.z(map);
        Context contextRequireContext = n0Var.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        com.disney.wdpro.support.permissions.r rVarI1 = n0Var.i1(contextRequireContext);
        com.disney.wdpro.analytics.k kVar = ((com.disney.wdpro.commons.f) n0Var).analyticsHelper;
        Intrinsics.checkNotNullExpressionValue(kVar, "analyticsHelper");
        com.disney.wdpro.support.permissions.z.n(n0Var, strArrY, iArrZ, rVarI1, kVar, (com.disney.wdpro.support.permissions.s) null, 32, (Object) null);
        Map.Entry entry = (Map.Entry) CollectionsKt.firstOrNull(map.entrySet());
        if (entry == null || !((Boolean) entry.getValue()).booleanValue()) {
            return false;
        }
        n0Var.j1().m();
        com.disney.wdpro.park.analytics.f.z(n0Var.V0(), null, 1, null);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B1(n0 n0Var, boolean z) {
        cn.f fVar = cn.f.NOTIFICATIONS;
        String[] strArrY = com.disney.wdpro.support.permissions.z.y(MapsKt.mapOf(TuplesKt.to(fVar.getPermissionName(), Boolean.valueOf(z))));
        int[] iArrZ = com.disney.wdpro.support.permissions.z.z(MapsKt.mapOf(TuplesKt.to(fVar.getPermissionName(), Boolean.valueOf(z))));
        Context contextRequireContext = n0Var.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        com.disney.wdpro.support.permissions.r rVarI1 = n0Var.i1(contextRequireContext);
        com.disney.wdpro.analytics.k kVar = ((com.disney.wdpro.commons.f) n0Var).analyticsHelper;
        Intrinsics.checkNotNullExpressionValue(kVar, "analyticsHelper");
        com.disney.wdpro.support.permissions.z.n(n0Var, strArrY, iArrZ, rVarI1, kVar, (com.disney.wdpro.support.permissions.s) null, 32, (Object) null);
        if (!z) {
            return false;
        }
        com.disney.wdpro.park.analytics.f.z(n0Var.V0(), null, 1, null);
        return true;
    }

    private final void C0() {
        ((r) getViewModel()).V().observe(getViewLifecycleOwner(), new g(new Function1() { // from class: com.disney.wdpro.park.dashboard.l0
            public final Object invoke(Object obj) {
                return n0.D0(this.a, (com.disney.wdpro.park.dashboard.sources.u) obj);
            }
        }));
        ((r) getViewModel()).i0().observe(getViewLifecycleOwner(), new g(new Function1() { // from class: com.disney.wdpro.park.dashboard.m0
            public final Object invoke(Object obj) {
                return n0.E0(this.a, (ThemeableHeaderProfileDetails) obj);
            }
        }));
        ((r) getViewModel()).Y().observe(getViewLifecycleOwner(), new g(new Function1() { // from class: com.disney.wdpro.park.dashboard.y
            public final Object invoke(Object obj) {
                return n0.F0(this.a, (p0) obj);
            }
        }));
        ((r) getViewModel()).T().observe(getViewLifecycleOwner(), new g(new Function1() { // from class: com.disney.wdpro.park.dashboard.z
            public final Object invoke(Object obj) {
                return n0.G0(this.a, (List) obj);
            }
        }));
        com.disney.wdpro.commons.livedata.b<r.NavigateDeepLinkData> bVarB0 = ((r) getViewModel()).b0();
        androidx.lifecycle.e0 viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        bVarB0.observe(viewLifecycleOwner, new g(new Function1() { // from class: com.disney.wdpro.park.dashboard.a0
            public final Object invoke(Object obj) {
                return n0.L0(this.a, (r.NavigateDeepLinkData) obj);
            }
        }));
        if (((r) getViewModel()).isOnProperty()) {
            l1().r(com.disney.wdpro.park.dashboard.utils.c.GUEST_IS_ON_PROPERTY_CHANGED);
        }
        ((r) getViewModel()).h0().observe(getViewLifecycleOwner(), new g(new Function1() { // from class: com.disney.wdpro.park.dashboard.b0
            public final Object invoke(Object obj) {
                return n0.M0(this.a, (Unit) obj);
            }
        }));
        g1 g1Var = this.mapPeekViewModel;
        if (g1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapPeekViewModel");
            g1Var = null;
        }
        g1Var.u().observe(getViewLifecycleOwner(), new g(new Function1() { // from class: com.disney.wdpro.park.dashboard.c0
            public final Object invoke(Object obj) {
                return n0.O0((List) obj);
            }
        }));
    }

    private final void C1() {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D0(n0 n0Var, com.disney.wdpro.park.dashboard.sources.u uVar) {
        AppBarLayout appBarLayout;
        AppBarLayout appBarLayout2;
        CollapsingToolbarLayout collapsingToolbarLayout;
        AppBarLayout appBarLayout3;
        if (uVar instanceof com.disney.wdpro.park.dashboard.sources.u.LegacyHeader) {
            n0Var.P1(((com.disney.wdpro.park.dashboard.sources.u.LegacyHeader) uVar).getShouldShowMap());
            n0Var.M1(false);
            g40.k kVar = n0Var.binding;
            if (kVar != null && (appBarLayout3 = kVar.appBarLayout) != null) {
                appBarLayout3.removeOnOffsetChangedListener(n0Var.offsetListener);
            }
            n0Var.C1();
        } else {
            if ((uVar != null ? uVar.getDetailsData() : null) != null) {
                g40.k kVar2 = n0Var.binding;
                if (kVar2 != null && (collapsingToolbarLayout = kVar2.collapsingToolbar) != null) {
                    collapsingToolbarLayout.setLayoutTransition(n0Var.mCurrentState == b.EXPANDED ? new LayoutTransition() : null);
                }
                n0Var.P1(false);
                n0Var.M1(true);
                Context context = n0Var.getContext();
                if (context != null) {
                    n0Var.J1(context, uVar.getDetailsData());
                }
                g40.k kVar3 = n0Var.binding;
                if (kVar3 != null && (appBarLayout2 = kVar3.appBarLayout) != null) {
                    b bVar = n0Var.mCurrentState;
                    b bVar2 = b.EXPANDED;
                    appBarLayout2.setExpanded(bVar == bVar2, bVar == bVar2);
                }
                n0Var.S1();
                g40.k kVar4 = n0Var.binding;
                if (kVar4 != null && (appBarLayout = kVar4.appBarLayout) != null) {
                    appBarLayout.addOnOffsetChangedListener(n0Var.offsetListener);
                }
                n0Var.R1(0);
            }
        }
        return Unit.INSTANCE;
    }

    private final void D1() {
        com.disney.wdpro.commons.utils.x.n(requireContext(), com.disney.wdpro.park.dashboard.module.onboarding.j.PREF_ONBOARDING_RESTART, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E0(n0 n0Var, ThemeableHeaderProfileDetails themeableHeaderProfileDetails) {
        if (themeableHeaderProfileDetails.getShowProfileDetails()) {
            Context context = n0Var.getContext();
            if (context != null) {
                Intrinsics.checkNotNull(themeableHeaderProfileDetails);
                n0Var.L1(context, themeableHeaderProfileDetails);
            }
            n0Var.Z0().salutationGroup.setVisibility(0);
        } else {
            n0Var.Z0().salutationGroup.setVisibility(8);
        }
        n0Var.R1(0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F0(n0 n0Var, p0 p0Var) {
        int i = p0Var == null ? -1 : c.$EnumSwitchMapping$0[p0Var.ordinal()];
        if (i == 1) {
            n0Var.Z0().loading.setVisibility(4);
        } else if (i == 2) {
            n0Var.Z0().loading.setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G0(final n0 n0Var, List list) {
        RecyclerView recyclerView;
        androidx.recyclerview.widget.r rVar = n0Var.cardAdapter;
        if (rVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardAdapter");
            rVar = null;
        }
        rVar.submitList(list);
        com.disney.wdpro.dash.couchbase.t tVarG1 = n0Var.g1();
        Intrinsics.checkNotNull(list);
        tVarG1.v(list);
        if (!n0Var.isHidden() && n0Var.isFragmentVisible) {
            ((r) n0Var.getViewModel()).g0(list);
            ((r) n0Var.getViewModel()).k0(list);
        }
        g40.k kVar = n0Var.binding;
        if (kVar != null && (recyclerView = kVar.listvw) != null) {
            recyclerView.post(new Runnable() { // from class: com.disney.wdpro.park.dashboard.d0
                @Override // java.lang.Runnable
                public final void run() {
                    n0.K0(this.a);
                }
            });
        }
        return Unit.INSTANCE;
    }

    private final void J1(Context context, ThemeableHeaderDetails themableHeaderData) {
        Context context2;
        String gradientColorEnd;
        ColorUI gradientColors = themableHeaderData.getGradientColors();
        if ((gradientColors != null ? ColorUI.color$default(gradientColors, (String) null, 1, (Object) null) : null) != null) {
            context2 = context;
            Z0().themeableHeaderContainer.setBackground(new GradientDrawable(Intrinsics.areEqual(themableHeaderData.getGradientDirection(), ORIENTATION_HORIZONTAL) ? GradientDrawable.Orientation.LEFT_RIGHT : GradientDrawable.Orientation.TOP_BOTTOM, ColorUI.getColorArray$default(themableHeaderData.getGradientColors(), context2, 0, 2, (Object) null)));
            this.startStatusBarColor = themableHeaderData.getGradientColorStart();
        } else {
            context2 = context;
            String gradientColorStart = themableHeaderData.getGradientColorStart();
            if (gradientColorStart != null && gradientColorStart.length() != 0 && (gradientColorEnd = themableHeaderData.getGradientColorEnd()) != null && gradientColorEnd.length() != 0) {
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                com.disney.wdpro.support.util.i iVar = com.disney.wdpro.support.util.i.INSTANCE;
                Z0().themeableHeaderContainer.setBackground(new GradientDrawable(orientation, new int[]{com.disney.wdpro.support.util.i.d(iVar, themableHeaderData.getGradientColorStart(), 0, ((com.disney.wdpro.commons.f) this).crashHelper, 2, (Object) null), com.disney.wdpro.support.util.i.d(iVar, themableHeaderData.getGradientColorEnd(), 0, ((com.disney.wdpro.commons.f) this).crashHelper, 2, (Object) null)}));
                this.startStatusBarColor = themableHeaderData.getGradientColorStart();
            }
        }
        ImageDefinition logoMedia = themableHeaderData.getLogoMedia();
        String imageRef = logoMedia != null ? logoMedia.getImageRef() : null;
        if (imageRef == null || imageRef.length() == 0) {
            Z0().headerLogo.setImageResource(u6.ic_park_logo_white);
        } else {
            LottieAnimationView lottieAnimationView = Z0().headerLogo;
            Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "headerLogo");
            com.disney.wdpro.support.util.s.j(context2, lottieAnimationView, themableHeaderData.getLogoMedia(), Integer.valueOf(u6.ic_park_logo_white), (Drawable) null, (com.disney.wdpro.support.util.q) null, false, 112, (Object) null);
            Z0().headerLogo.setContentDescription(themableHeaderData.getLogoMedia().getAccessibilityText());
        }
        ImageDefinition centerImageMedia = themableHeaderData.getCenterImageMedia();
        String imageRef2 = centerImageMedia != null ? centerImageMedia.getImageRef() : null;
        if (imageRef2 == null || imageRef2.length() == 0) {
            Z0().centerImageView.setVisibility(8);
        } else {
            LottieAnimationView lottieAnimationView2 = Z0().centerImageView;
            Intrinsics.checkNotNullExpressionValue(lottieAnimationView2, "centerImageView");
            com.disney.wdpro.support.util.s.j(context, lottieAnimationView2, themableHeaderData.getCenterImageMedia(), Integer.valueOf(u6.default_app_header_balloons), j.a.b(requireContext(), u6.default_app_header_balloons), (com.disney.wdpro.support.util.q) null, false, 96, (Object) null);
        }
        ImageDefinition centerImageMedia2 = themableHeaderData.getCenterImageMedia();
        if ((centerImageMedia2 != null ? centerImageMedia2.getImageType() : null) == ImageType.ANIMATION) {
            Z0().centerImageView.u();
        }
        String contextualMessage = themableHeaderData.getContextualMessage();
        if (contextualMessage == null) {
            contextualMessage = "";
        }
        TextView textView = Z0().contextualMessage;
        Intrinsics.checkNotNullExpressionValue(textView, "contextualMessage");
        textView.setVisibility(StringsKt.isBlank(contextualMessage) ? 8 : 0);
        Z0().contextualMessage.setText(contextualMessage);
        String contextMessageTextColor = themableHeaderData.getContextMessageTextColor();
        if (contextMessageTextColor != null && contextMessageTextColor.length() != 0) {
            Z0().contextualMessage.setTextColor(com.disney.wdpro.support.util.i.d(com.disney.wdpro.support.util.i.INSTANCE, themableHeaderData.getContextMessageTextColor(), 0, ((com.disney.wdpro.commons.f) this).crashHelper, 2, (Object) null));
        }
        int dimensionPixelSize = contextualMessage.length() == 0 ? getResources().getDimensionPixelSize(t6.margin_xlarge) : 0;
        ConstraintLayout constraintLayout = Z0().themeableHeaderContainer;
        constraintLayout.setPadding(constraintLayout.getPaddingLeft(), constraintLayout.getPaddingTop(), constraintLayout.getPaddingRight(), dimensionPixelSize);
        Z0().salutationHeader.setText(themableHeaderData.getGreeting());
        Drawable background = Z0().salutationBg.getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        String profileBackground = themableHeaderData.getProfileBackground();
        if (profileBackground != null && profileBackground.length() != 0 && gradientDrawable != null) {
            gradientDrawable.setColor(com.disney.wdpro.support.util.i.d(com.disney.wdpro.support.util.i.INSTANCE, themableHeaderData.getProfileBackground(), 0, ((com.disney.wdpro.commons.f) this).crashHelper, 2, (Object) null));
        }
        CTA avatarCTA = themableHeaderData.getAvatarCTA();
        if (avatarCTA != null) {
            ImageView imageView = Z0().avatarImgvw;
            Intrinsics.checkNotNullExpressionValue(imageView, "avatarImgvw");
            com.disney.wdpro.support.util.n.a(imageView, avatarCTA, this);
        }
        this.greetingText = themableHeaderData.getGreeting();
        LottieAnimationView lottieAnimationView3 = Z0().centerImageView;
        com.disney.wdpro.dash.couchbase.o oVarE1 = e1();
        int i = z6.cb_dashboardConfig_themeableHeaderCenterImageAccessibility;
        ImageDefinition centerImageMedia3 = themableHeaderData.getCenterImageMedia();
        com.disney.wdpro.support.util.b.C(lottieAnimationView3, new String[]{oVarE1.b(i, centerImageMedia3 != null ? centerImageMedia3.getAccessibilityText() : null)});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K0(n0 n0Var) {
        if (!n0Var.isAdded() || n0Var.getView() == null) {
            return;
        }
        n0Var.O1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit L0(n0 n0Var, r.NavigateDeepLinkData navigateDeepLinkData) {
        Intrinsics.checkNotNullParameter(navigateDeepLinkData, "it");
        n0Var.o1(navigateDeepLinkData);
        return Unit.INSTANCE;
    }

    private final void L1(Context context, ThemeableHeaderProfileDetails profileDetails) {
        LottieAnimationView lottieAnimationView;
        Z0().salutationName.setText(profileDetails.getDisplayedUserName());
        Z0().badge1.setImageDrawable((Drawable) null);
        Z0().badge2.setImageDrawable((Drawable) null);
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
                    com.disney.wdpro.support.util.b.C(Z0().badge1, new String[]{e1().b(z6.cb_dashboardConfig_themeableHeaderBadgeImageAccessibility, e1().a(z6.cb_dashboardConfig_themeableHeaderDefaultBadgeAccessibility))});
                    lottieAnimationView = Z0().badge1;
                } else {
                    com.disney.wdpro.support.util.b.C(Z0().badge2, new String[]{e1().b(z6.cb_dashboardConfig_themeableHeaderBadgeImageAccessibility, e1().a(z6.cb_dashboardConfig_themeableHeaderDefaultBadgeAccessibility))});
                    lottieAnimationView = Z0().badge2;
                }
                LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                Intrinsics.checkNotNull(lottieAnimationView2);
                com.disney.wdpro.support.util.s.j(context, lottieAnimationView2, imageDefinition, (Integer) null, (Drawable) null, (com.disney.wdpro.support.util.q) null, false, 120, (Object) null);
                i = i2;
            }
        }
        ImageDefinition avatarImageDefinition = profileDetails.getAvatarImageDefinition();
        String imageRef = avatarImageDefinition != null ? avatarImageDefinition.getImageRef() : null;
        if (imageRef == null) {
            imageRef = "";
        }
        ImageView imageView = Z0().avatarImgvw;
        Intrinsics.checkNotNullExpressionValue(imageView, "avatarImgvw");
        com.disney.wdpro.support.util.s.k(context, imageRef, imageView, Integer.valueOf(u6.avatar_circle_default), (Drawable) null, false, (Bitmap) null, 112, (Object) null);
        com.disney.wdpro.support.util.b.C(Z0().avatarImgvw, new String[]{e1().b(z6.cb_dashboardConfig_themeableHeaderAvatarImageAccessibility, profileDetails.getAvatarAccessibility())});
        View view = Z0().salutationAccessibility;
        String strA = this.greetingText;
        if (strA == null) {
            strA = e1().a(z6.cb_dashboardConfig_themeableHeaderSalutation);
        }
        com.disney.wdpro.support.util.b.C(view, new String[]{strA, profileDetails.getDisplayedUserName()});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M0(n0 n0Var, Unit unit) {
        ((r) n0Var.getViewModel()).refresh();
        return Unit.INSTANCE;
    }

    private final void M1(boolean showHeader) {
        AppBarLayout appBarLayout;
        if (!showHeader) {
            if (Z0().themeableHeaderContainer.getVisibility() == 0) {
                Z0().headerImgvw.setVisibility(0);
                Z0().loading.setVisibility(0);
                Z0().themeableHeaderContainer.setVisibility(8);
                C1();
                return;
            }
            return;
        }
        if (Z0().themeableHeaderContainer.getVisibility() == 8) {
            Z0().headerImgvw.setVisibility(8);
            Z0().loading.setVisibility(8);
            Z0().themeableHeaderContainer.setVisibility(0);
            g40.k kVar = this.binding;
            if (kVar == null || (appBarLayout = kVar.appBarLayout) == null) {
                return;
            }
            appBarLayout.postDelayed(new h(appBarLayout), 500L);
        }
    }

    private final void N1() {
        Pair<Integer, Integer> pairT1 = T1();
        ((r) getViewModel()).m0(((Number) pairT1.component1()).intValue(), ((Number) pairT1.component2()).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O0(List list) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O1() {
        Pair<Integer, Integer> pairT1 = T1();
        int iIntValue = ((Number) pairT1.component1()).intValue();
        int iIntValue2 = ((Number) pairT1.component2()).intValue();
        if (iIntValue == -1 || iIntValue2 == -1) {
            return;
        }
        ((r) getViewModel()).j0(iIntValue, iIntValue2);
    }

    private final void P0() {
        ((r) getViewModel()).refresh();
    }

    private final void P1(boolean shouldShowMap) {
        com.disney.wdpro.facilityui.fragments.g0 g0Var;
        com.disney.wdpro.facilityui.fragments.g0 g0Var2;
        if (shouldShowMap) {
            if (getChildFragmentManager().o0(v6.mapContainer) == null && (g0Var2 = this.mapFragment) != null) {
                getChildFragmentManager().r().b(v6.mapContainer, g0Var2).k();
            }
            Z0().mapWrapper.setVisibility(0);
            return;
        }
        Z0().mapWrapper.setVisibility(8);
        if (getChildFragmentManager().o0(v6.mapContainer) == null || (g0Var = this.mapFragment) == null) {
            return;
        }
        getChildFragmentManager().r().u(g0Var).k();
    }

    private final void Q0() {
        if (f1().d()) {
            ((i6) f1().c()).clearCache();
        }
    }

    private final void R0() {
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

    private final void R1(int verticalOffset) {
        AppBarLayout appBarLayout;
        Window window;
        g40.k kVar = this.binding;
        if ((kVar != null ? kVar.appBarLayout : null) == null || kVar == null || (appBarLayout = kVar.appBarLayout) == null) {
            return;
        }
        com.disney.wdpro.park.helpers.c cVarW0 = W0();
        int totalScrollRange = appBarLayout.getTotalScrollRange();
        String str = this.startStatusBarColor;
        if (str == null) {
            str = "#000000";
        }
        StatusBarAnimationData statusBarAnimationDataB = cVarW0.b(totalScrollRange, verticalOffset, str, "#FFFFFF");
        androidx.fragment.app.r activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setStatusBarColor(Color.parseColor(statusBarAnimationDataB.getBackgroundColor()));
        }
        this.statusBarVisibility = Integer.valueOf(statusBarAnimationDataB.getStatusBarVisibility());
        S1();
    }

    private final void S0() {
        Y0().e(this);
    }

    private final void S1() {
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

    private final void T0() {
        S0();
    }

    private final Pair<Integer, Integer> T1() {
        RecyclerView recyclerView;
        g40.k kVar = this.binding;
        RecyclerView.q layoutManager = (kVar == null || (recyclerView = kVar.listvw) == null) ? null : recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        return linearLayoutManager == null ? TuplesKt.to(-1, -1) : TuplesKt.to(Integer.valueOf(linearLayoutManager.findFirstVisibleItemPosition()), Integer.valueOf(linearLayoutManager.findLastVisibleItemPosition()));
    }

    private final void U0() {
        b1().c(this);
    }

    private final g40.b Z0() {
        g40.b bVar = this._dashboardHeaderBinding;
        Intrinsics.checkNotNull(bVar);
        return bVar;
    }

    private final com.disney.wdpro.support.permissions.r i1(Context context) {
        com.disney.wdpro.support.permissions.r rVar = new com.disney.wdpro.support.permissions.r((Map) null, (Map) null, false, 7, (DefaultConstructorMarker) null);
        cn.f fVar = cn.f.LOCATION;
        rVar.b(fVar, new com.disney.wdpro.support.permissions.p(e1().c(z6.cb_permissions_locationTitle), e1().c(z6.cb_permissions_locationMessage)));
        rVar.a(fVar, new com.disney.wdpro.support.permissions.p((String) null, e1().c(z6.cb_permissions_locationMessageDeniedPermanently)));
        rVar.a(cn.f.BLUETOOTH_CONNECT, new com.disney.wdpro.support.permissions.p((String) null, e1().c(z6.cb_permissions_bluetoothMessageDeniedPermanently)));
        rVar.a(cn.f.BLUETOOTH_SCAN, new com.disney.wdpro.support.permissions.p((String) null, e1().c(z6.cb_permissions_bluetoothMessageDeniedPermanently)));
        rVar.a(cn.f.BLUETOOTH_ADVERTISE, new com.disney.wdpro.support.permissions.p((String) null, e1().c(z6.cb_permissions_bluetoothMessageDeniedPermanently)));
        rVar.a(cn.f.NOTIFICATIONS, new com.disney.wdpro.support.permissions.p((String) null, e1().c(z6.cb_permissions_notificationsMessageDeniedPermanently)));
        return rVar;
    }

    private final void o1(r.NavigateDeepLinkData navigateDeepLinkData) {
        if (navigateDeepLinkData != null) {
            if (StringsKt.contains$default(navigateDeepLinkData.getUrl(), "locationPermissions", false, 2, (Object) null)) {
                com.disney.wdpro.support.permissions.c0.a(c1(), this, 3002, 2000, (com.disney.wdpro.support.permissions.s) null, 8, (Object) null);
                return;
            }
            if (StringsKt.contains$default(navigateDeepLinkData.getUrl(), "bluetoothPermissions", false, 2, (Object) null)) {
                T0();
                return;
            }
            if (StringsKt.contains$default(navigateDeepLinkData.getUrl(), "notificationsPermissions", false, 2, (Object) null)) {
                U0();
                return;
            }
            if (StringsKt.contains$default(navigateDeepLinkData.getUrl(), "cancelModule", false, 2, (Object) null)) {
                if (navigateDeepLinkData.b("moduleId") != null) {
                    P0();
                    return;
                }
                return;
            }
            if (StringsKt.contains$default(navigateDeepLinkData.getUrl(), PARK_RESERVATION_ACTION, false, 2, (Object) null)) {
                Q0();
                String content = navigateDeepLinkData.getContent();
                if (content != null) {
                    o1(new r.NavigateDeepLinkData(content, null, 2, null));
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
            DeepLinkNavigationEntry.b bVarT = cVar.t(com.disney.wdpro.commons.deeplink.q0.a(contextRequireContext, navigateDeepLinkData.getUrl()));
            String content2 = navigateDeepLinkData.getContent();
            if (content2 != null) {
                Bundle bundle = new Bundle();
                bundle.putString(com.disney.wdpro.park.deeplink.s.ACTION_CONTENT_KEY, content2);
                bVarT.o(bundle);
            }
            bVarT.navigate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p1(n0 n0Var, AppBarLayout appBarLayout, int i) {
        if (i == 0) {
            n0Var.mCurrentState = b.EXPANDED;
        } else if (Math.abs(i) >= appBarLayout.getTotalScrollRange()) {
            n0Var.mCurrentState = b.COLLAPSED;
        } else {
            n0Var.mCurrentState = b.IDLE;
        }
        n0Var.R1(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void r1() throws NoWhenBranchMatchedException {
        com.disney.wdpro.support.recyclerview.i iVar = this.adapterObserver;
        if (iVar != null) {
            iVar.b();
        }
        g1 g1Var = this.mapPeekViewModel;
        if (g1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapPeekViewModel");
            g1Var = null;
        }
        g1Var.pause();
        ((r) getViewModel()).pause();
        R1(0);
    }

    private final void s1() {
        ((r) getViewModel()).refresh();
        View view = getView();
        if (view != null) {
            view.postDelayed(new Runnable() { // from class: com.disney.wdpro.park.dashboard.x
                @Override // java.lang.Runnable
                public final void run() {
                    n0.t1(this.a);
                }
            }, FETCH_NOTIFICATION_DELAY);
        }
        C1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t1(n0 n0Var) {
        com.disney.wdpro.park.morescreen.viewmodels.e eVar = n0Var.moreViewModel;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreViewModel");
            eVar = null;
        }
        eVar.R();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v1(n0 n0Var, View view) {
        n0Var.startActivity(new Intent(n0Var.getContext(), (Class<?>) FinderActivity.class).putExtra("TAB_POSITION", 1).setFlags(603979776));
    }

    private final void w1() {
        g.f activityResultRegistry = requireActivity().getActivityResultRegistry();
        F1(a1().i(this, this, activityResultRegistry, new Function1() { // from class: com.disney.wdpro.park.dashboard.g0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(n0.x1(this.a, (ActivityResult) obj));
            }
        }));
        E1(a1().g(this, this, activityResultRegistry, new Function1() { // from class: com.disney.wdpro.park.dashboard.h0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(n0.y1(this.a, (Map) obj));
            }
        }));
        H1(a1().n(this, this, activityResultRegistry, new Function1() { // from class: com.disney.wdpro.park.dashboard.i0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(n0.z1(this.a, (ActivityResult) obj));
            }
        }));
        G1(a1().l(this, this, activityResultRegistry, new Function1() { // from class: com.disney.wdpro.park.dashboard.j0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(n0.A1(this.a, (Map) obj));
            }
        }));
        I1(a1().q(this, this, activityResultRegistry, new Function1() { // from class: com.disney.wdpro.park.dashboard.k0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(n0.B1(this.a, ((Boolean) obj).booleanValue()));
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean x1(n0 n0Var, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "activityResult");
        if (activityResult.b() != -1) {
            return false;
        }
        com.disney.wdpro.park.analytics.f.z(n0Var.V0(), null, 1, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean y1(n0 n0Var, Map map) {
        Intrinsics.checkNotNullParameter(map, "isGranted");
        String[] strArrY = com.disney.wdpro.support.permissions.z.y(map);
        int[] iArrZ = com.disney.wdpro.support.permissions.z.z(map);
        Context contextRequireContext = n0Var.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        com.disney.wdpro.support.permissions.r rVarI1 = n0Var.i1(contextRequireContext);
        com.disney.wdpro.analytics.k kVar = ((com.disney.wdpro.commons.f) n0Var).analyticsHelper;
        Intrinsics.checkNotNullExpressionValue(kVar, "analyticsHelper");
        com.disney.wdpro.support.permissions.z.n(n0Var, strArrY, iArrZ, rVarI1, kVar, (com.disney.wdpro.support.permissions.s) null, 32, (Object) null);
        Map.Entry entry = (Map.Entry) CollectionsKt.firstOrNull(map.entrySet());
        if (entry == null || !((Boolean) entry.getValue()).booleanValue()) {
            return false;
        }
        com.disney.wdpro.park.analytics.f.z(n0Var.V0(), null, 1, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z1(n0 n0Var, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "activityResult");
        if (activityResult.b() != -1) {
            return false;
        }
        com.disney.wdpro.park.analytics.f.z(n0Var.V0(), null, 1, null);
        return true;
    }

    public void E1(@NotNull g.c<String[]> cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.bluetoothPermissionLauncher = cVar;
    }

    public void F1(@NotNull g.c<Intent> cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.bluetoothServiceLauncher = cVar;
    }

    public void G1(@NotNull g.c<String[]> cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.locationPermissionLauncher = cVar;
    }

    public void H1(@NotNull g.c<IntentSenderRequest> cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.locationServiceLauncher = cVar;
    }

    public void I1(@NotNull g.c<String> cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.notificationsPermissionLauncher = cVar;
    }

    @NotNull
    public g.c<Intent> J0() {
        g.c<Intent> cVar = this.bluetoothServiceLauncher;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bluetoothServiceLauncher");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.park.analytics.f V0() {
        com.disney.wdpro.park.analytics.f fVar = this.analyticsUtil;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsUtil");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.park.helpers.c W0() {
        com.disney.wdpro.park.helpers.c cVar = this.appBarStatusAnimationHelper;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appBarStatusAnimationHelper");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.dash.couchbase.d X0() {
        com.disney.wdpro.dash.couchbase.d dVar = this.appLifeCycleState;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appLifeCycleState");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.support.permissions.b Y0() {
        com.disney.wdpro.support.permissions.b bVar = this.bluetoothSettingsHelper;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bluetoothSettingsHelper");
        return null;
    }

    @NotNull
    public final k80.g a1() {
        k80.g gVar = this.launcherRegistration;
        if (gVar != null) {
            return gVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("launcherRegistration");
        return null;
    }

    @NotNull
    public /* bridge */ Context asContext() {
        return super/*cn.h*/.asContext();
    }

    @NotNull
    public final com.disney.wdpro.support.permissions.n b1() {
        com.disney.wdpro.support.permissions.n nVar = this.notificationsSettingsHelper;
        if (nVar != null) {
            return nVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("notificationsSettingsHelper");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.support.permissions.m c1() {
        com.disney.wdpro.support.permissions.m mVar = this.onboardingLocationSettings;
        if (mVar != null) {
            return mVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("onboardingLocationSettings");
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: d1, reason: merged with bridge method [inline-methods] */
    public r getOrCreateViewModel(@NotNull u1.c factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (r) v1.f(requireActivity(), factory).a(r.class);
    }

    @NotNull
    public final com.disney.wdpro.dash.couchbase.o e1() {
        com.disney.wdpro.dash.couchbase.o oVar = this.parkLibLocalizationUtils;
        if (oVar != null) {
            return oVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkLibLocalizationUtils");
        return null;
    }

    @NotNull
    public final com.google.common.base.p<i6> f1() {
        com.google.common.base.p<i6> pVar = this.parkReservationApiClient;
        if (pVar != null) {
            return pVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkReservationApiClient");
        return null;
    }

    @NotNull
    public g.c<String> g0() {
        g.c<String> cVar = this.notificationsPermissionLauncher;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("notificationsPermissionLauncher");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.dash.couchbase.t g1() {
        com.disney.wdpro.dash.couchbase.t tVar = this.performanceTrackingUtil;
        if (tVar != null) {
            return tVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("performanceTrackingUtil");
        return null;
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public /* bridge */ List<View> getInsetMarginViews() {
        return super.getInsetMarginViews();
    }

    @NotNull
    public List<RecyclerView> getInsetTargetViews() {
        g40.k kVar = this.binding;
        return CollectionsKt.listOfNotNull(kVar != null ? kVar.listvw : null);
    }

    @NotNull
    public g.c<String[]> getLocationPermissionLauncher() {
        g.c<String[]> cVar = this.locationPermissionLauncher;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationPermissionLauncher");
        return null;
    }

    @NotNull
    public g.c<IntentSenderRequest> getLocationServiceLauncher() {
        g.c<IntentSenderRequest> cVar = this.locationServiceLauncher;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationServiceLauncher");
        return null;
    }

    public void handleAction(@NotNull Action action, @Nullable Map<String, String> analytics) {
        Intrinsics.checkNotNullParameter(action, "action");
        l.c((l) getViewModel(), action, analytics, null, 4, null);
    }

    @NotNull
    public g.c<String[]> i0() {
        g.c<String[]> cVar = this.bluetoothPermissionLauncher;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bluetoothPermissionLauncher");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.support.permissions.a0 j1() {
        com.disney.wdpro.support.permissions.a0 a0Var = this.permissionsUtil;
        if (a0Var != null) {
            return a0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("permissionsUtil");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.park.dashboard.utils.c l1() {
        com.disney.wdpro.park.dashboard.utils.c cVar = this.themeableHeaderNewRelicHelper;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("themeableHeaderNewRelicHelper");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.park.tutorial.p m1() {
        com.disney.wdpro.park.tutorial.p pVar = this.tutorailUtils;
        if (pVar != null) {
            return pVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tutorailUtils");
        return null;
    }

    @NotNull
    public final u1.c n1() {
        u1.c cVar = this.viewModelProviderFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelProviderFactory");
        return null;
    }

    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.mapPeekViewModel = v1.f(requireActivity(), n1()).a(f2.class);
        this.moreViewModel = (com.disney.wdpro.park.morescreen.viewmodels.e) v1.f(requireActivity(), n1()).a(com.disney.wdpro.park.morescreen.viewmodels.e.class);
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super/*com.disney.wdpro.commons.f*/.onCreate(savedInstanceState);
        g1().q();
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        g40.k kVarC = g40.k.c(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(kVarC, "inflate(...)");
        this.binding = kVarC;
        this._dashboardHeaderBinding = g40.b.a(kVarC.getRoot());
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
        androidx.fragment.app.n0 n0VarR = getChildFragmentManager().r();
        Intrinsics.checkNotNullExpressionValue(n0VarR, "beginTransaction(...)");
        for (Fragment fragment : getChildFragmentManager().F0()) {
            if (hidden) {
                n0VarR.s(fragment);
            } else {
                n0VarR.C(fragment);
            }
        }
        n0VarR.m();
        if (hidden) {
            r1();
            N1();
        } else {
            g1 g1Var = this.mapPeekViewModel;
            if (g1Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapPeekViewModel");
                g1Var = null;
            }
            g1Var.resume();
            s1();
            O1();
        }
        R1(0);
        C1();
    }

    @Subscribe
    public final void onLogoutEvent(@NotNull ProfileManager.LogoutDataEvent logoutDataEvent) {
        Intrinsics.checkNotNullParameter(logoutDataEvent, "logoutDataEvent");
        l1().r(com.disney.wdpro.park.dashboard.utils.c.LOGOUT);
        ((r) getViewModel()).f0();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onPause() throws NoWhenBranchMatchedException {
        l1().r(com.disney.wdpro.park.dashboard.utils.c.DID_DISAPPEAR);
        r1();
        if (!isHidden()) {
            N1();
        }
        this.isFragmentVisible = false;
        super/*com.disney.wdpro.commons.f*/.onPause();
    }

    public void onResume() {
        super/*com.disney.wdpro.commons.f*/.onResume();
        this.isFragmentVisible = true;
        if (!isHidden()) {
            R0();
            s1();
            if (!m1().b()) {
                g1 g1Var = this.mapPeekViewModel;
                if (g1Var == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mapPeekViewModel");
                    g1Var = null;
                }
                g1Var.resume();
            }
            com.disney.wdpro.support.recyclerview.i iVar = this.adapterObserver;
            if (iVar != null) {
                iVar.b();
            }
        }
        X0().b();
        if (m1().b()) {
            l1().r(com.disney.wdpro.park.dashboard.utils.c.DASHBOARD_VIEW_UNDER_TUTORIAL);
        } else {
            l1().r(com.disney.wdpro.park.dashboard.utils.c.WILL_ENTER_FOREGROUND);
        }
        R1(0);
    }

    public void onStart() {
        super/*com.disney.wdpro.commons.f*/.onStart();
        if (Build.VERSION.SDK_INT >= 33) {
            D1();
        }
        l1().r(com.disney.wdpro.park.dashboard.utils.c.DID_APPEAR);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        CoordinatorLayout coordinatorLayout;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        RecyclerView.h hVar = null;
        this.cardAdapter = new CardAdapter(this, (Transformation) null, 2, (DefaultConstructorMarker) null);
        g40.k kVar = this.binding;
        if (kVar != null && (recyclerView = kVar.listvw) != null) {
            recyclerView.setHasFixedSize(true);
            recyclerView.setItemAnimator(new androidx.recyclerview.widget.g());
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            recyclerView.addItemDecoration(new a(contextRequireContext, 8.0f));
            recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
            RecyclerView.h hVar2 = this.cardAdapter;
            if (hVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cardAdapter");
                hVar2 = null;
            }
            recyclerView.setAdapter(hVar2);
            RecyclerView.q layoutManager = recyclerView.getLayoutManager();
            if (layoutManager != null) {
                com.disney.wdpro.support.recyclerview.i iVar = new com.disney.wdpro.support.recyclerview.i(layoutManager);
                RecyclerView.h hVar3 = this.cardAdapter;
                if (hVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cardAdapter");
                } else {
                    hVar = hVar3;
                }
                hVar.registerAdapterDataObserver(iVar);
                this.adapterObserver = iVar;
            }
            recyclerView.addOnScrollListener(new e());
        }
        g40.k kVar2 = this.binding;
        if (kVar2 != null && (coordinatorLayout = kVar2.coordinator) != null) {
            coordinatorLayout.setAccessibilityDelegate(new f());
        }
        Z0().mapClick.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.dashboard.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                n0.v1(this.a, view2);
            }
        });
        if (this.mapFragment == null) {
            this.mapFragment = com.disney.wdpro.facilityui.fragments.g0.a.b(com.disney.wdpro.facilityui.fragments.g0.Companion, false, true, true, false, false, false, false, 1, (Object) null);
        }
        Z0().headerImgvw.setContentDescription(e1().b(z6.cb_dashboardConfig_themeableHeaderAccessibilityHeader, e1().a(z6.cb_dashboardConfig_accessibilityAppName)));
        l1().r(com.disney.wdpro.park.dashboard.utils.c.WILL_APPEAR);
        C0();
        w1();
    }

    @Subscribe
    public final void q1(@NotNull ProfileManager.CreateAccountDataEvent createAccountDataEvent) {
        Intrinsics.checkNotNullParameter(createAccountDataEvent, "createAccountDataEvent");
        ((r) getViewModel()).refresh();
    }

    @Subscribe
    public final void u1(@NotNull ProfileManager.LoginDataEvent loginDataEvent) {
        Intrinsics.checkNotNullParameter(loginDataEvent, "loginDataEvent");
        l1().r(com.disney.wdpro.park.dashboard.utils.c.LOGIN);
        ((r) getViewModel()).refresh();
    }

    public void handleAction(@NotNull Action action, @Nullable Map<String, String> analytics, @NotNull Set<String> forceAnalyticsKeys) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(forceAnalyticsKeys, "forceAnalyticsKeys");
        ((r) getViewModel()).handleAction(action, analytics, forceAnalyticsKeys);
    }
}
