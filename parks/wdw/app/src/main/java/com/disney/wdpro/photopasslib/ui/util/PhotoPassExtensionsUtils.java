package com.disney.wdpro.photopasslib.ui.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import androidx.compose.ui.graphics.c0;
import androidx.compose.ui.graphics.i1;
import androidx.compose.ui.graphics.k0;
import androidx.core.view.d0;
import androidx.core.view.f1;
import androidx.core.view.l1;
import androidx.core.view.n1;
import androidx.core.view.r0;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.commons.settings.f;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.photopass.services.configuration.PhotoPassFilterOptions;
import com.disney.wdpro.photopass.services.configuration.PhotoPassPark;
import com.disney.wdpro.photopass.services.model.filter.PhotoPassFilterLocation;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.analytics.AnalyticsTrackActions;
import com.disney.wdpro.photopasslib.config.PhotoPassSecretConfig;
import com.disney.wdpro.photopasslib.domain.EntitlementUI;
import com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailViewActivity;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaType;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaWorker;
import com.disney.wdpro.photopasslib.vpw.AttractionPreviewWall;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.support.dashboard.PillButton;
import com.disney.wdpro.support.ftue.FtueActivity;
import com.disney.wdpro.support.permissions.p;
import com.disney.wdpro.support.permissions.r;
import com.snap.camerakit.lenses.LensesComponent;
import com.squareup.picasso.Picasso;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import n3.e0;
import n3.l;
import n3.m;
import n3.n;
import n3.t;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import x3.h;

/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000Ð\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b7\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a%\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\u000f\u001a\u00020\u000e*\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0019\u0010\u0014\u001a\u00020\u000b*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0011\u0010\u0018\u001a\u00020\u0017*\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0011\u0010\u001a\u001a\u00020\u0017*\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u0019\u001a\u0011\u0010\u001c\u001a\u00020\u0000*\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001d\u001a#\u0010\"\u001a\u00020\u000e*\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#\u001a#\u0010$\u001a\u00020\u000e*\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010!\u001a\u00020 ¢\u0006\u0004\b$\u0010#\u001a)\u0010$\u001a\u00020\u000e*\u00020\u001e2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u000b¢\u0006\u0004\b$\u0010)\u001a-\u0010,\u001a\u00020\u000e*\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00002\b\b\u0003\u0010*\u001a\u00020\u000b2\b\b\u0003\u0010+\u001a\u00020\u000b¢\u0006\u0004\b,\u0010-\u001a\u001b\u00101\u001a\u000200*\u00020.2\b\b\u0001\u0010/\u001a\u00020\u000b¢\u0006\u0004\b1\u00102\u001a\u0019\u00106\u001a\u00020\u000e*\u0002032\u0006\u00105\u001a\u000204¢\u0006\u0004\b6\u00107\u001a\u0019\u0010<\u001a\u00020;*\u0002082\u0006\u0010:\u001a\u000209¢\u0006\u0004\b<\u0010=\u001a!\u0010@\u001a\u00020;*\u0002082\u0006\u0010:\u001a\u0002092\u0006\u0010?\u001a\u00020>¢\u0006\u0004\b@\u0010A\u001a!\u0010B\u001a\u00020;*\u0002082\u0006\u0010:\u001a\u0002092\u0006\u0010?\u001a\u00020>¢\u0006\u0004\bB\u0010A\u001a!\u0010C\u001a\u00020;*\u0002082\u0006\u0010:\u001a\u0002092\u0006\u0010?\u001a\u00020>¢\u0006\u0004\bC\u0010A\u001a\u0011\u0010D\u001a\u00020;*\u000208¢\u0006\u0004\bD\u0010E\u001a!\u0010I\u001a\b\u0012\u0004\u0012\u00020G0F2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020G0F¢\u0006\u0004\bI\u0010J\u001a\u0015\u0010L\u001a\u00020;2\u0006\u0010K\u001a\u00020\u0000¢\u0006\u0004\bL\u0010M\u001a3\u0010T\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020S0R2\u0006\u0010O\u001a\u00020N2\u0006\u0010P\u001a\u00020\u00002\b\b\u0002\u0010Q\u001a\u00020\u0000¢\u0006\u0004\bT\u0010U\u001a'\u0010[\u001a\u00020Z2\u0006\u0010W\u001a\u00020V2\u0006\u0010X\u001a\u00020\u00002\b\b\u0002\u0010Y\u001a\u00020\u0000¢\u0006\u0004\b[\u0010\\\u001a%\u0010_\u001a\u00020Z*\u00020.2\u0006\u0010]\u001a\u00020\u00002\n\b\u0002\u0010^\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b_\u0010`\u001a\u0011\u0010b\u001a\u00020\u0000*\u00020a¢\u0006\u0004\bb\u0010c\u001a\r\u0010d\u001a\u00020;¢\u0006\u0004\bd\u0010e\u001a\r\u0010f\u001a\u00020;¢\u0006\u0004\bf\u0010e\u001a\r\u0010g\u001a\u00020;¢\u0006\u0004\bg\u0010e\u001a\u0011\u0010i\u001a\u00020\u000e*\u00020h¢\u0006\u0004\bi\u0010j\u001a\u0019\u0010m\u001a\u00020\u000e*\u00020k2\u0006\u0010l\u001a\u00020\u0000¢\u0006\u0004\bm\u0010n\u001a\u0011\u0010p\u001a\u00020o*\u00020\u0016¢\u0006\u0004\bp\u0010q\u001a\u0019\u0010t\u001a\u00020\u000e*\u00020r2\u0006\u0010s\u001a\u00020\u0000¢\u0006\u0004\bt\u0010u\u001a\u0011\u0010w\u001a\u00020v*\u00020h¢\u0006\u0004\bw\u0010x\u001a\u0011\u0010y\u001a\u00020\u000b*\u00020\u000b¢\u0006\u0004\by\u0010z\u001a-\u0010~\u001a\u00020\u000e*\u00020h2\b\b\u0002\u0010{\u001a\u0002002\u0010\b\u0002\u0010}\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010|¢\u0006\u0004\b~\u0010\u007f\u001a/\u0010\u0080\u0001\u001a\u00020\u000e*\u00020h2\b\b\u0002\u0010{\u001a\u0002002\u0010\b\u0002\u0010}\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010|¢\u0006\u0005\b\u0080\u0001\u0010\u007f\u001a\u001d\u0010\u0082\u0001\u001a\u00020;*\u00020\u00002\u0007\u0010\u0081\u0001\u001a\u00020\u0000¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0013\u0010\u0084\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0005\b\u0084\u0001\u0010\u0002\u001a1\u0010\u0088\u0001\u001a\u0004\u0018\u00018\u0000\"\f\b\u0000\u0010\u0086\u0001\u0018\u0001*\u00030\u0085\u0001*\u00030\u0087\u00012\u0007\u0010\u0081\u0001\u001a\u00020\u0000H\u0086\b¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a0\u0010\u0088\u0001\u001a\u0004\u0018\u00018\u0000\"\f\b\u0000\u0010\u0086\u0001\u0018\u0001*\u00030\u0085\u0001*\u00020Z2\u0007\u0010\u0081\u0001\u001a\u00020\u0000H\u0086\b¢\u0006\u0006\b\u0088\u0001\u0010\u008a\u0001\u001a1\u0010\u008c\u0001\u001a\u0004\u0018\u00018\u0000\"\f\b\u0000\u0010\u0086\u0001\u0018\u0001*\u00030\u008b\u0001*\u00030\u0087\u00012\u0007\u0010\u0081\u0001\u001a\u00020\u0000H\u0086\b¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a0\u0010\u008c\u0001\u001a\u0004\u0018\u00018\u0000\"\f\b\u0000\u0010\u0086\u0001\u0018\u0001*\u00030\u008b\u0001*\u00020Z2\u0007\u0010\u0081\u0001\u001a\u00020\u0000H\u0086\b¢\u0006\u0006\b\u008c\u0001\u0010\u008e\u0001\u001a\u0014\u0010\u008f\u0001\u001a\u00020\u000e*\u00020\u0012¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u001e\u0010\u0093\u0001\u001a\u00020\u0000*\u00030\u0091\u00012\u0007\u0010\u0092\u0001\u001a\u00020\u0000¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0017\u0010\u0096\u0001\u001a\u00030\u0095\u0001*\u00020\u0000H\u0007¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0017\u0010\u0099\u0001\u001a\u00030\u0098\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0017\u0010\u009c\u0001\u001a\u00030\u009b\u0001*\u00020\u001eH\u0000¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001\u001aj\u0010©\u0001\u001a\u00030\u009e\u0001*\u00030\u009e\u00012\n\b\u0002\u0010\u009f\u0001\u001a\u00030\u0095\u00012\n\b\u0002\u0010¡\u0001\u001a\u00030 \u00012\n\b\u0002\u0010¢\u0001\u001a\u00030 \u00012\n\b\u0002\u0010£\u0001\u001a\u00030 \u00012\n\b\u0002\u0010¤\u0001\u001a\u00030 \u00012\n\b\u0002\u0010¥\u0001\u001a\u00030 \u00012\n\b\u0002\u0010¦\u0001\u001a\u00030\u009e\u0001¢\u0006\u0006\b§\u0001\u0010¨\u0001\u001a\u001f\u0010ª\u0001\u001a\u00020\u000e*\u0002032\t\b\u0002\u0010\u009f\u0001\u001a\u00020\u000b¢\u0006\u0006\bª\u0001\u0010«\u0001\u001a*\u0010¯\u0001\u001a\u00020;2\n\u0010\u00ad\u0001\u001a\u0005\u0018\u00010¬\u00012\n\u0010®\u0001\u001a\u0005\u0018\u00010¬\u0001H\u0000¢\u0006\u0006\b¯\u0001\u0010°\u0001\u001a\u0014\u0010±\u0001\u001a\u00020\u000e*\u000203¢\u0006\u0006\b±\u0001\u0010²\u0001\"\u0017\u0010³\u0001\u001a\u00020\u00008\u0006X\u0086T¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001\"\u0017\u0010µ\u0001\u001a\u00020\u00008\u0006X\u0086T¢\u0006\b\n\u0006\bµ\u0001\u0010´\u0001\"\u0017\u0010¶\u0001\u001a\u00020\u00008\u0006X\u0086T¢\u0006\b\n\u0006\b¶\u0001\u0010´\u0001\"\u0017\u0010·\u0001\u001a\u00020\u00008\u0006X\u0086T¢\u0006\b\n\u0006\b·\u0001\u0010´\u0001\"\u0017\u0010¸\u0001\u001a\u00020\u00008\u0006X\u0086T¢\u0006\b\n\u0006\b¸\u0001\u0010´\u0001\"\u0017\u0010¹\u0001\u001a\u00020\u00008\u0006X\u0086T¢\u0006\b\n\u0006\b¹\u0001\u0010´\u0001\"\u0017\u0010º\u0001\u001a\u00020\u00008\u0006X\u0086T¢\u0006\b\n\u0006\bº\u0001\u0010´\u0001\"\u0017\u0010»\u0001\u001a\u00020\u00008\u0006X\u0086T¢\u0006\b\n\u0006\b»\u0001\u0010´\u0001\"\u0017\u0010¼\u0001\u001a\u00020\u00008\u0006X\u0086T¢\u0006\b\n\u0006\b¼\u0001\u0010´\u0001\"\u0017\u0010½\u0001\u001a\u00020\u00008\u0006X\u0086T¢\u0006\b\n\u0006\b½\u0001\u0010´\u0001\"\u0017\u0010¾\u0001\u001a\u00020\u00008\u0006X\u0086T¢\u0006\b\n\u0006\b¾\u0001\u0010´\u0001\"\u0017\u0010¿\u0001\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001\"\u0017\u0010Á\u0001\u001a\u00020\u00008\u0006X\u0086T¢\u0006\b\n\u0006\bÁ\u0001\u0010´\u0001\"\u0017\u0010Â\u0001\u001a\u00020\u00008\u0006X\u0086T¢\u0006\b\n\u0006\bÂ\u0001\u0010´\u0001\"\u0017\u0010Ã\u0001\u001a\u00020\u00008\u0006X\u0086T¢\u0006\b\n\u0006\bÃ\u0001\u0010´\u0001\"\u0017\u0010Ä\u0001\u001a\u00020\u00008\u0006X\u0086T¢\u0006\b\n\u0006\bÄ\u0001\u0010´\u0001\"\u0017\u0010Å\u0001\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\b\n\u0006\bÅ\u0001\u0010À\u0001\"\u0017\u0010Æ\u0001\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\b\n\u0006\bÆ\u0001\u0010À\u0001\"\u0017\u0010Ç\u0001\u001a\u00020\u00008\u0002X\u0082T¢\u0006\b\n\u0006\bÇ\u0001\u0010´\u0001\"\u0017\u0010È\u0001\u001a\u00020\u00008\u0002X\u0082T¢\u0006\b\n\u0006\bÈ\u0001\u0010´\u0001\"\u0017\u0010É\u0001\u001a\u0002008\u0006X\u0086T¢\u0006\b\n\u0006\bÉ\u0001\u0010Ê\u0001\"\u0017\u0010Ë\u0001\u001a\u00020\u00008\u0006X\u0086T¢\u0006\b\n\u0006\bË\u0001\u0010´\u0001\"\u0017\u0010Ì\u0001\u001a\u00020\u00008\u0006X\u0086T¢\u0006\b\n\u0006\bÌ\u0001\u0010´\u0001\"\u0017\u0010Í\u0001\u001a\u00020\u00008\u0006X\u0086T¢\u0006\b\n\u0006\bÍ\u0001\u0010´\u0001\"\u0017\u0010Î\u0001\u001a\u00020\u00008\u0006X\u0086T¢\u0006\b\n\u0006\bÎ\u0001\u0010´\u0001\"\u0017\u0010Ï\u0001\u001a\u00020\u00008\u0006X\u0086T¢\u0006\b\n\u0006\bÏ\u0001\u0010´\u0001\"\u0017\u0010Ð\u0001\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\b\n\u0006\bÐ\u0001\u0010À\u0001\"\u0017\u0010Ñ\u0001\u001a\u00020\u00008\u0006X\u0086T¢\u0006\b\n\u0006\bÑ\u0001\u0010´\u0001\"\u0017\u0010Ò\u0001\u001a\u00020\u00008\u0006X\u0086T¢\u0006\b\n\u0006\bÒ\u0001\u0010´\u0001\"\u0017\u0010Ó\u0001\u001a\u00020\u00008\u0006X\u0086T¢\u0006\b\n\u0006\bÓ\u0001\u0010´\u0001\"\u0017\u0010Ô\u0001\u001a\u00020\u00008\u0006X\u0086T¢\u0006\b\n\u0006\bÔ\u0001\u0010´\u0001\"\u0017\u0010Õ\u0001\u001a\u00020\u00008\u0006X\u0086T¢\u0006\b\n\u0006\bÕ\u0001\u0010´\u0001\"\u0017\u0010Ö\u0001\u001a\u00020\u00008\u0006X\u0086T¢\u0006\b\n\u0006\bÖ\u0001\u0010´\u0001\"\u0017\u0010×\u0001\u001a\u0002008\u0006X\u0086T¢\u0006\b\n\u0006\b×\u0001\u0010Ê\u0001\"\u0017\u0010Ø\u0001\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\b\n\u0006\bØ\u0001\u0010À\u0001\"\u0017\u0010Ù\u0001\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\b\n\u0006\bÙ\u0001\u0010À\u0001\"\u0017\u0010Ú\u0001\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\b\n\u0006\bÚ\u0001\u0010À\u0001\"\u0017\u0010Û\u0001\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\b\n\u0006\bÛ\u0001\u0010À\u0001\"\u0017\u0010Ü\u0001\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\b\n\u0006\bÜ\u0001\u0010À\u0001\"\u0017\u0010Ý\u0001\u001a\u00020\u00008\u0006X\u0086T¢\u0006\b\n\u0006\bÝ\u0001\u0010´\u0001\"\u0017\u0010Þ\u0001\u001a\u00020\u00008\u0006X\u0086T¢\u0006\b\n\u0006\bÞ\u0001\u0010´\u0001\"\u0017\u0010ß\u0001\u001a\u00020\u00008\u0006X\u0086T¢\u0006\b\n\u0006\bß\u0001\u0010´\u0001\"\u0017\u0010à\u0001\u001a\u00020\u00008\u0006X\u0086T¢\u0006\b\n\u0006\bà\u0001\u0010´\u0001\"\u0017\u0010á\u0001\u001a\u00020\u00008\u0006X\u0086T¢\u0006\b\n\u0006\bá\u0001\u0010´\u0001\"\u0017\u0010â\u0001\u001a\u00020\u00008\u0006X\u0086T¢\u0006\b\n\u0006\bâ\u0001\u0010´\u0001\"\u0017\u0010ã\u0001\u001a\u00020\u00008\u0006X\u0086T¢\u0006\b\n\u0006\bã\u0001\u0010´\u0001\"\u001d\u0010å\u0001\u001a\u00030ä\u00018\u0006¢\u0006\u0010\n\u0006\bå\u0001\u0010æ\u0001\u001a\u0006\bç\u0001\u0010è\u0001¨\u0006é\u0001"}, d2 = {"", "removeSpaceAndPrependPaddingIfNeeded", "(Ljava/lang/String;)Ljava/lang/String;", "title", "message", "Lcn/f;", "permissionType", "Lcom/disney/wdpro/support/permissions/r;", "buildPermissionsDialogInfo", "(Ljava/lang/String;Ljava/lang/String;Lcn/f;)Lcom/disney/wdpro/support/permissions/r;", "Lcom/disney/wdpro/support/dashboard/PillButton;", "", "mainColor", "animationColor", "", "applyStyle", "(Lcom/disney/wdpro/support/dashboard/PillButton;II)V", "Landroidx/recyclerview/widget/z;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "getSnapPosition", "(Landroidx/recyclerview/widget/z;Landroidx/recyclerview/widget/RecyclerView;)I", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassPark;", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassFilterOptions;", "defaultFilterOptions", "(Lcom/disney/wdpro/photopass/services/configuration/PhotoPassPark;)Lcom/disney/wdpro/photopass/services/configuration/PhotoPassFilterOptions;", "dashboardFilterOptions", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;", "attractionNameFormatted", "(Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;)Ljava/lang/String;", "Landroid/widget/ImageView;", "url", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaType;", "type", "loadImageMedia", "(Landroid/widget/ImageView;Ljava/lang/String;Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaType;)V", "loadImageMediaWithGlide", "Landroid/graphics/Bitmap;", "bitmap", "width", "height", "(Landroid/widget/ImageView;Landroid/graphics/Bitmap;II)V", "placeHolder", "errorImage", "loadImageMediaExtended", "(Landroid/widget/ImageView;Ljava/lang/String;II)V", "Landroid/content/Context;", "value", "", "intResToLong", "(Landroid/content/Context;I)J", "Landroid/app/Activity;", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBrightnessTypes;", "brightness", "changeBrightness", "(Landroid/app/Activity;Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBrightnessTypes;)V", "Lcom/disney/wdpro/photopasslib/config/PhotoPassSecretConfig;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "", "isVPWEnabled", "(Lcom/disney/wdpro/photopasslib/config/PhotoPassSecretConfig;Lcom/disney/wdpro/commons/config/RemoteConfiguration;)Z", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "isARPlusEnabled", "(Lcom/disney/wdpro/photopasslib/config/PhotoPassSecretConfig;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;)Z", "isARPlusExploreEnabled", "isARPlusUnlockEnabled", "isSecureDetailViewEnabled", "(Lcom/disney/wdpro/photopasslib/config/PhotoPassSecretConfig;)Z", "", "Lcom/disney/wdpro/photopasslib/domain/EntitlementUI;", PhotoPassDetailViewActivity.KEY_ENTITLEMENTS, "getValidEntitlements", "(Ljava/util/List;)Ljava/util/List;", "scanResultString", "isAulaniCode", "(Ljava/lang/String;)Z", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaWorker;", "downloadRequest", "downloadStatus", "swid", "", "", "buildMapRequest", "(Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaWorker;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "Landroid/net/Uri;", "contentUri", PhotoPassNewRelic.DownloadMetrics.MIME_TYPE, "captionText", "Landroid/content/Intent;", "getIntentShareMedia", "(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "text", "prioritizePackage", "getIntentShareText", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "getVisitorSwid", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)Ljava/lang/String;", "isSDK26OrAbove", "()Z", "isSDK29OrAbove", "isSDK33OrAbove", "Landroid/view/View;", "invisibleView", "(Landroid/view/View;)V", "Lcom/disney/wdpro/aligator/c;", "deepLink", "navigateToDeepLink", "(Lcom/disney/wdpro/aligator/c;Ljava/lang/String;)V", "Lyk/b;", "toPhotoPassARPark", "(Lcom/disney/wdpro/photopass/services/configuration/PhotoPassPark;)Lyk/b;", "Landroidx/fragment/app/r;", "permissionsId", "checkPermissions", "(Landroidx/fragment/app/r;Ljava/lang/String;)V", "Landroid/util/DisplayMetrics;", "getScreenMetrics", "(Landroid/view/View;)Landroid/util/DisplayMetrics;", "toPx", "(I)I", "duration", "Lkotlin/Function0;", "onFinishListener", "slideUp", "(Landroid/view/View;JLkotlin/jvm/functions/Function0;)V", "slideDown", "key", "hasJson", "(Ljava/lang/String;Ljava/lang/String;)Z", "getClearColorHex", "Ljava/io/Serializable;", "T", "Landroid/os/Bundle;", "serializable", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/io/Serializable;", "(Landroid/content/Intent;Ljava/lang/String;)Ljava/io/Serializable;", "Landroid/os/Parcelable;", "parcelable", "(Landroid/os/Bundle;Ljava/lang/String;)Landroid/os/Parcelable;", "(Landroid/content/Intent;Ljava/lang/String;)Landroid/os/Parcelable;", "removeItemDecorations", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Ljava/util/Date;", "dateFormat", "format", "(Ljava/util/Date;Ljava/lang/String;)Ljava/lang/String;", "Landroidx/compose/ui/graphics/i0;", "toComposeColor", "(Ljava/lang/String;)J", "Ln3/e0;", "toComposeFontWeight", "(Ljava/lang/String;)Ln3/e0;", "Landroid/graphics/RectF;", "getDisplayRectF", "(Landroid/widget/ImageView;)Landroid/graphics/RectF;", "Landroidx/compose/ui/e;", "color", "Lx3/h;", "borderRadius", "blurRadius", "offsetY", "offsetX", "spread", "modifier", "shadow-sBh4DkE", "(Landroidx/compose/ui/e;JFFFFFLandroidx/compose/ui/e;)Landroidx/compose/ui/e;", "shadow", "fixEdgeToEdgeFlicker", "(Landroid/app/Activity;I)V", "Lzk/a;", "a", "b", "isSameLens", "(Lzk/a;Lzk/a;)Z", "enableFullscreenOnLandscape", "(Landroid/app/Activity;)V", PhotoPassExtensionsUtils.PHOTO_PASS_FLOW, "Ljava/lang/String;", "PHOTO_PUSH_NOTIFICATION", "PAYWALL_SHOW_LINK_SUCCESSFUL", "KEY_ATTRACTION_PREVIEW_WALL_MEDIA_ITEMS", "KEY_ATTRACTION_PREVIEW_WALL_DATA", "KEY_REVIEWED_ATTRACTION_PREVIEW_WALL", "USER_PHOTO_PASS_ID", "AULANI_CODE", "GUEST_FILTER_OPTIONS", "FILTER_ITEM_FRIENDS_FAMILY_ID", "FILTER_ITEM_OWN_ID", "PURCHASE_REQUEST_CODE", "I", "EXTENSION_SUCCESS_MESSAGE", "ARPLUS_TUTORIAL_SEEN", "ARPLUS_CONSENT_APPROVED", "ARPLUS_ENTITLEMENT_CACHE", "PHOTO_PASS_CODE_MAX_LENGTH", "RIDE_ID_MAX_LENGTH", "PADDING_CHAR", "RIDE_ID_PREPEND_STRING", "LINKING_DELAY", "J", "MIME_TYPE_IMAGE_JPEG", "MIME_TYPE_TEXT_PLAIN", "MIME_TYPE_VIDEO_MP4", "MEDIA_EXTENSION_VIDEO", "MEDIA_EXTENSION_PHOTO", "PERMISSIONS_REQUEST", "SHOWN_TOOLTIP_BUBBLE", "AR_PLUS_UNLOCKED_LENSES", "FIRST_TIME_ON_EXPLORE_FLOW", "GUEST_LEFT_LEGACY", "GUEST_HAS_ACTIVE_LEGACY", "TARGET_URL", "LAST_MODAL_DELAY", "MODAL_BOTTOM_POSITION", "MODAL_TOP_POSITION", "MODAL_MEDIUM_POSITION", "QR_DEFAULT_BACKGROUND_COLOR", "QR_DEFAULT_FILLED_COLOR", "SNAPCHAT_PACKAGE", "COMING_FROM_DELETED_LEGACY", "LAL_PERMISSION_DEFAULT_ID", "LINK_PHOTOS", "VISIT_MISSING_PHOTOS_SUPPORT", "DAGGER_PHOTOPASS_DOC_ID", "PHOTOPASS_GLUE_TEXT_DB_NAME", "Ln3/m;", "inspireFontFamily", "Ln3/m;", "getInspireFontFamily", "()Ln3/m;", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "PhotoPassExtensionsUtils")
@SourceDebugExtension({"SMAP\nPhotoPassExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassExtensions.kt\ncom/disney/wdpro/photopasslib/ui/util/PhotoPassExtensionsUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 7 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 8 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 9 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,830:1\n1#2:831\n774#3:832\n865#3,2:833\n295#3,2:835\n37#4,2:837\n113#5:839\n113#5:840\n113#5:841\n113#5:842\n123#5:843\n113#5:851\n233#6:844\n57#7:845\n61#7:848\n60#8:846\n70#8:849\n22#9:847\n22#9:850\n*S KotlinDebug\n*F\n+ 1 PhotoPassExtensions.kt\ncom/disney/wdpro/photopasslib/ui/util/PhotoPassExtensionsUtils\n*L\n426#1:832\n426#1:833,2\n487#1:835,2\n499#1:837,2\n745#1:839\n746#1:840\n747#1:841\n748#1:842\n749#1:843\n762#1:851\n753#1:844\n759#1:845\n760#1:848\n759#1:846\n760#1:849\n759#1:847\n760#1:850\n*E\n"})
public final class PhotoPassExtensionsUtils {

    @NotNull
    public static final String ARPLUS_CONSENT_APPROVED = "arplus_consent_approved";

    @NotNull
    public static final String ARPLUS_ENTITLEMENT_CACHE = "arplus_entitlement_cache";

    @NotNull
    public static final String ARPLUS_TUTORIAL_SEEN = "arplus_tutorial_seen";

    @NotNull
    public static final String AR_PLUS_UNLOCKED_LENSES = "arplus_unlocked_lenses";

    @NotNull
    public static final String AULANI_CODE = "AULP";

    @NotNull
    public static final String COMING_FROM_DELETED_LEGACY = "deleted_legacy";

    @NotNull
    public static final String DAGGER_PHOTOPASS_DOC_ID = "PHOTOPASS_DOC_ID";

    @NotNull
    public static final String EXTENSION_SUCCESS_MESSAGE = "extension_success_message";

    @NotNull
    public static final String FILTER_ITEM_FRIENDS_FAMILY_ID = "";

    @NotNull
    public static final String FILTER_ITEM_OWN_ID = "own";

    @NotNull
    public static final String FIRST_TIME_ON_EXPLORE_FLOW = "firstTimeGoingToExploreFlow";

    @NotNull
    public static final String GUEST_FILTER_OPTIONS = "guestFilterOptions";

    @NotNull
    public static final String GUEST_HAS_ACTIVE_LEGACY = "guestHasActiveLegacy";

    @NotNull
    public static final String GUEST_LEFT_LEGACY = "guestLeftLegacy";

    @NotNull
    public static final String KEY_ATTRACTION_PREVIEW_WALL_DATA = "attraction_preview_wall";

    @NotNull
    public static final String KEY_ATTRACTION_PREVIEW_WALL_MEDIA_ITEMS = "attraction_preview_wall_items";

    @NotNull
    public static final String KEY_REVIEWED_ATTRACTION_PREVIEW_WALL = "clicked_attraction_preview_wall";

    @NotNull
    public static final String LAL_PERMISSION_DEFAULT_ID = "ARLegacy";
    public static final long LAST_MODAL_DELAY = 10000;
    public static final long LINKING_DELAY = 4500;

    @NotNull
    public static final String LINK_PHOTOS = "link_photos";

    @NotNull
    public static final String MEDIA_EXTENSION_PHOTO = "jpeg";

    @NotNull
    public static final String MEDIA_EXTENSION_VIDEO = "mp4";

    @NotNull
    public static final String MIME_TYPE_IMAGE_JPEG = "image/jpeg";

    @NotNull
    public static final String MIME_TYPE_TEXT_PLAIN = "text/plain";

    @NotNull
    public static final String MIME_TYPE_VIDEO_MP4 = "video/mp4";
    public static final int MODAL_BOTTOM_POSITION = 500;
    public static final int MODAL_MEDIUM_POSITION = 0;
    public static final int MODAL_TOP_POSITION = -600;

    @NotNull
    private static final String PADDING_CHAR = "0";

    @NotNull
    public static final String PAYWALL_SHOW_LINK_SUCCESSFUL = "SHOW_LINK_SUCCESSFUL";
    public static final int PERMISSIONS_REQUEST = 1324;

    @NotNull
    public static final String PHOTOPASS_GLUE_TEXT_DB_NAME = "photopassGlueTextDB";
    private static final int PHOTO_PASS_CODE_MAX_LENGTH = 16;

    @NotNull
    public static final String PHOTO_PASS_FLOW = "PHOTO_PASS_FLOW";

    @NotNull
    public static final String PHOTO_PUSH_NOTIFICATION = "PushNotification";
    public static final int PURCHASE_REQUEST_CODE = 1010;
    public static final int QR_DEFAULT_BACKGROUND_COLOR = -1;
    public static final int QR_DEFAULT_FILLED_COLOR = -16777216;
    private static final int RIDE_ID_MAX_LENGTH = 8;

    @NotNull
    private static final String RIDE_ID_PREPEND_STRING = "RIDEPICS";

    @NotNull
    public static final String SHOWN_TOOLTIP_BUBBLE = "bubbleAlreadyShowed";

    @NotNull
    public static final String SNAPCHAT_PACKAGE = "com.snapchat";

    @NotNull
    public static final String TARGET_URL = "target_url";

    @NotNull
    public static final String USER_PHOTO_PASS_ID = "User_Photo_Pass_Id";

    @NotNull
    public static final String VISIT_MISSING_PHOTOS_SUPPORT = "missing_photos";

    @NotNull
    private static final m inspireFontFamily;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[PhotoPassBrightnessTypes.values().length];
            try {
                iArr[PhotoPassBrightnessTypes.INCREASE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhotoPassBrightnessTypes.RESTORE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[f.b.values().length];
            try {
                iArr2[f.b.ENABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[f.b.DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[f.b.REMOTE_CONFIG.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[PhotoPassPark.values().length];
            try {
                iArr3[PhotoPassPark.WDW.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[PhotoPassPark.DLR.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    static {
        int i = R.font.inspire_light;
        e0.a aVar = e0.b;
        l lVarB = t.b(i, aVar.d(), 0, 0, 12, (Object) null);
        int i2 = R.font.inspire_light_italic;
        e0 e0VarD = aVar.d();
        z.a aVar2 = z.b;
        inspireFontFamily = n.c(new l[]{lVarB, t.b(i2, e0VarD, aVar2.a(), 0, 8, (Object) null), t.b(R.font.inspire_roman, aVar.f(), 0, 0, 12, (Object) null), t.b(R.font.inspire_italic, aVar.f(), aVar2.a(), 0, 8, (Object) null), t.b(R.font.inspire_medium, aVar.e(), 0, 0, 12, (Object) null), t.b(R.font.inspire_medium_italic, aVar.e(), aVar2.a(), 0, 8, (Object) null), t.b(R.font.inspire_heavy, aVar.b(), 0, 0, 12, (Object) null), t.b(R.font.inspire_heavy_italic, aVar.b(), aVar2.a(), 0, 8, (Object) null), t.b(R.font.inspire_black, aVar.a(), 0, 0, 12, (Object) null), t.b(R.font.inspire_black_italic, aVar.a(), aVar2.a(), 0, 8, (Object) null)});
    }

    public static final void applyStyle(@NotNull PillButton pillButton, int i, int i2) {
        Intrinsics.checkNotNullParameter(pillButton, "<this>");
        pillButton.setDefaultColor(-1);
        pillButton.setBorderColor(androidx.core.content.a.getColor(pillButton.getContext(), i));
        pillButton.setFillColor(androidx.core.content.a.getColor(pillButton.getContext(), i2));
        pillButton.setBorderFillStyle();
    }

    public static /* synthetic */ void applyStyle$default(PillButton pillButton, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = R.color.primary_button_default_bkg;
        }
        if ((i3 & 2) != 0) {
            i2 = R.color.primary_focused_bkg;
        }
        applyStyle(pillButton, i, i2);
    }

    @NotNull
    public static final String attractionNameFormatted(@NotNull AttractionPreviewWall attractionPreviewWall) {
        Intrinsics.checkNotNullParameter(attractionPreviewWall, "<this>");
        return new Regex("\\s").replace(new Regex("[^A-Za-z ]").replace(attractionPreviewWall.getAttraction(), ""), "");
    }

    @NotNull
    public static final Map<String, Object> buildMapRequest(@NotNull MediaWorker mediaWorker, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(mediaWorker, "downloadRequest");
        Intrinsics.checkNotNullParameter(str, "downloadStatus");
        Intrinsics.checkNotNullParameter(str2, "swid");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(PhotoPassNewRelic.DownloadMetrics.DOWNLOAD_URL, mediaWorker.getMediaToDownload());
        linkedHashMap.put(PhotoPassNewRelic.DownloadMetrics.MEDIA_ID, mediaWorker.getMediaId());
        linkedHashMap.put(PhotoPassNewRelic.DownloadMetrics.GUEST_MEDIA_ID, mediaWorker.getGuestMediaId());
        linkedHashMap.put("status", str);
        linkedHashMap.put(PhotoPassNewRelic.DownloadMetrics.MEDIA_TYPE, mediaWorker.getMediaType().name());
        linkedHashMap.put(PhotoPassNewRelic.DownloadMetrics.MIME_TYPE, mediaWorker.getMimeType());
        linkedHashMap.put(PhotoPassNewRelic.DownloadMetrics.RESOLUTION, mediaWorker.getMediaResolution());
        linkedHashMap.put(PhotoPassNewRelic.DownloadMetrics.DOWNLOAD_NOTIF_URL, mediaWorker.getNotificationUrl());
        linkedHashMap.put("swid", str2);
        return linkedHashMap;
    }

    public static /* synthetic */ Map buildMapRequest$default(MediaWorker mediaWorker, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "";
        }
        return buildMapRequest(mediaWorker, str, str2);
    }

    @NotNull
    public static final r buildPermissionsDialogInfo(@NotNull String str, @NotNull String str2, @NotNull cn.f fVar) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "message");
        Intrinsics.checkNotNullParameter(fVar, "permissionType");
        r rVar = new r((Map) null, (Map) null, false, 7, (DefaultConstructorMarker) null);
        rVar.a(fVar, new p(str, str2));
        return rVar;
    }

    public static final void changeBrightness(@NotNull Activity activity, @NotNull PhotoPassBrightnessTypes photoPassBrightnessTypes) {
        float f;
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(photoPassBrightnessTypes, "brightness");
        Window window = activity.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        int i = WhenMappings.$EnumSwitchMapping$0[photoPassBrightnessTypes.ordinal()];
        if (i == 1) {
            f = 1.0f;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            f = -1.0f;
        }
        attributes.screenBrightness = f;
        window.setAttributes(attributes);
    }

    public static final void checkPermissions(@NotNull androidx.fragment.app.r rVar, @NotNull String str) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "permissionsId");
        Intent intent = new Intent((Context) rVar, (Class<?>) FtueActivity.class);
        intent.setAction("ftue_start_lob");
        intent.putExtra(AnalyticsTrackActions.FEATURE, str);
        rVar.startActivityForResult(intent, PERMISSIONS_REQUEST);
    }

    @NotNull
    public static final PhotoPassFilterOptions dashboardFilterOptions(@NotNull PhotoPassPark photoPassPark) {
        Intrinsics.checkNotNullParameter(photoPassPark, "<this>");
        return new PhotoPassFilterOptions(Boolean.TRUE, "", CollectionsKt.listOf(PhotoPassFilterLocation.Companion.getDEFAULT_FILTER_LOCATION()), true);
    }

    @NotNull
    public static final PhotoPassFilterOptions defaultFilterOptions(@NotNull PhotoPassPark photoPassPark) {
        Intrinsics.checkNotNullParameter(photoPassPark, "<this>");
        return new PhotoPassFilterOptions((Boolean) null, photoPassPark == PhotoPassPark.DLR ? FILTER_ITEM_OWN_ID : "", (List) null, false, 8, (DefaultConstructorMarker) null);
    }

    public static final void enableFullscreenOnLandscape(@NotNull final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        r0.A0(activity.getWindow().getDecorView(), new d0() { // from class: com.disney.wdpro.photopasslib.ui.util.d
            public final l1 a(View view, l1 l1Var) {
                return PhotoPassExtensionsUtils.enableFullscreenOnLandscape$lambda$0(activity, view, l1Var);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l1 enableFullscreenOnLandscape$lambda$0(Activity activity, View view, l1 l1Var) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(l1Var, "insets");
        if (activity.getWindow().getDecorView().getResources().getConfiguration().orientation == 2) {
            n1 n1VarB = f1.b(activity.getWindow(), activity.getWindow().getDecorView());
            Intrinsics.checkNotNullExpressionValue(n1VarB, "getInsetsController(...)");
            n1VarB.a(l1.r.i());
            n1VarB.e(2);
        }
        return l1Var;
    }

    public static final void fixEdgeToEdgeFlicker(@NotNull final Activity activity, final int i) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        final View decorView = activity.getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        decorView.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils.fixEdgeToEdgeFlicker.1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                View viewFindViewById = activity.findViewById(android.R.id.content);
                xm.a background = decorView.getBackground();
                xm.a aVar = background instanceof xm.a ? background : null;
                if (viewFindViewById == null || aVar == null) {
                    return true;
                }
                decorView.setBackground(new ColorDrawable(i));
                viewFindViewById.setBackground(aVar);
                decorView.getViewTreeObserver().removeOnPreDrawListener(this);
                return true;
            }
        });
    }

    public static /* synthetic */ void fixEdgeToEdgeFlicker$default(Activity activity, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -1;
        }
        fixEdgeToEdgeFlicker(activity, i);
    }

    @NotNull
    public static final String format(@NotNull Date date, @NotNull String str) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        Intrinsics.checkNotNullParameter(str, "dateFormat");
        String str2 = new SimpleDateFormat(str, Locale.getDefault()).format(date);
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    @NotNull
    public static final String getClearColorHex(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt.drop(str, 1);
    }

    @NotNull
    public static final RectF getDisplayRectF(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        float intrinsicWidth = imageView.getDrawable().getIntrinsicWidth();
        float intrinsicHeight = imageView.getDrawable().getIntrinsicHeight();
        float[] fArr = new float[9];
        imageView.getImageMatrix().getValues(fArr);
        float f = fArr[0];
        float f2 = fArr[4];
        float f3 = fArr[2];
        float f4 = fArr[5];
        return new RectF(f3, f4, (intrinsicWidth * f) + f3, (intrinsicHeight * f2) + f4);
    }

    @NotNull
    public static final m getInspireFontFamily() {
        return inspireFontFamily;
    }

    @NotNull
    public static final Intent getIntentShareMedia(@NotNull Uri uri, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(uri, "contentUri");
        Intrinsics.checkNotNullParameter(str, PhotoPassNewRelic.DownloadMetrics.MIME_TYPE);
        Intrinsics.checkNotNullParameter(str2, "captionText");
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType(str);
        intent.putExtra("android.intent.extra.STREAM", uri);
        if (str2.length() > 0) {
            intent.putExtra("android.intent.extra.TEXT", str2);
        }
        intent.addFlags(3);
        return intent;
    }

    public static /* synthetic */ Intent getIntentShareMedia$default(Uri uri, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "";
        }
        return getIntentShareMedia(uri, str, str2);
    }

    @NotNull
    public static final Intent getIntentShareText(@NotNull Context context, @NotNull String str, @Nullable String str2) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(str, "text");
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType(MIME_TYPE_TEXT_PLAIN);
        intent.putExtra("android.intent.extra.TEXT", str);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (str2 != null) {
            List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 65536);
            Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
            if (!listQueryIntentActivities.isEmpty()) {
                Iterator<T> it = listQueryIntentActivities.iterator();
                while (true) {
                    obj = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    String str3 = ((ResolveInfo) next).activityInfo.packageName;
                    Intrinsics.checkNotNullExpressionValue(str3, "packageName");
                    if (StringsKt.contains$default(str3, str2, false, 2, (Object) null)) {
                        obj = next;
                        break;
                    }
                }
                ResolveInfo resolveInfo = (ResolveInfo) obj;
                if (resolveInfo != null) {
                    Object objClone = intent.clone();
                    Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type android.content.Intent");
                    Intent intent2 = (Intent) objClone;
                    intent2.setPackage(resolveInfo.activityInfo.packageName);
                    objectRef.element = intent2;
                }
            }
        }
        Intent intentCreateChooser = Intent.createChooser(intent, "");
        Intent intent3 = (Intent) objectRef.element;
        if (intent3 != null) {
            intentCreateChooser.putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) CollectionsKt.mutableListOf(new Intent[]{intent3}).toArray(new Parcelable[0]));
        }
        Intrinsics.checkNotNullExpressionValue(intentCreateChooser, "apply(...)");
        return intentCreateChooser;
    }

    public static /* synthetic */ Intent getIntentShareText$default(Context context, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return getIntentShareText(context, str, str2);
    }

    @NotNull
    public static final DisplayMetrics getScreenMetrics(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Context context = view.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics;
    }

    public static final int getSnapPosition(@NotNull androidx.recyclerview.widget.z zVar, @NotNull RecyclerView recyclerView) {
        View viewFindSnapView;
        Intrinsics.checkNotNullParameter(zVar, "<this>");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.q layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || (viewFindSnapView = zVar.findSnapView(layoutManager)) == null) {
            return -1;
        }
        return layoutManager.getPosition(viewFindSnapView);
    }

    @NotNull
    public static final List<EntitlementUI> getValidEntitlements(@NotNull List<EntitlementUI> list) {
        Intrinsics.checkNotNullParameter(list, PhotoPassDetailViewActivity.KEY_ENTITLEMENTS);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            EntitlementUI entitlementUI = (EntitlementUI) obj;
            if (entitlementUI.getStatus().unRedeemedEntitlements() && entitlementUI.getEntitlementType().isSupported()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    public static final String getVisitorSwid(@NotNull AuthenticationManager authenticationManager) {
        String userSwid;
        Intrinsics.checkNotNullParameter(authenticationManager, "<this>");
        return (!authenticationManager.isUserAuthenticated() || (userSwid = authenticationManager.getUserSwid()) == null) ? "" : userSwid;
    }

    public static final boolean hasJson(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str2, "key");
        return !new JSONObject(str).isNull(str2);
    }

    public static final long intResToLong(@NotNull Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return context.getResources().getInteger(i);
    }

    public static final void invisibleView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(4);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final boolean isARPlusEnabled(@NotNull PhotoPassSecretConfig photoPassSecretConfig, @NotNull RemoteConfiguration remoteConfiguration, @NotNull com.disney.wdpro.commons.utils.a aVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(photoPassSecretConfig, "<this>");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        int i = WhenMappings.$EnumSwitchMapping$1[photoPassSecretConfig.getArPlusState().ordinal()];
        if (i == 1) {
            return true;
        }
        if (i == 2) {
            return false;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        String asString = RemoteConfigurationKt.getAsString(remoteConfiguration, "minAppVersionForPhotoPassARAndroid");
        if (asString != null) {
            return aVar.b(asString, false);
        }
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final boolean isARPlusExploreEnabled(@NotNull PhotoPassSecretConfig photoPassSecretConfig, @NotNull RemoteConfiguration remoteConfiguration, @NotNull com.disney.wdpro.commons.utils.a aVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(photoPassSecretConfig, "<this>");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        int i = WhenMappings.$EnumSwitchMapping$1[photoPassSecretConfig.getArPlusExploreState().ordinal()];
        if (i == 1) {
            return true;
        }
        if (i == 2) {
            return false;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        String asString = RemoteConfigurationKt.getAsString(remoteConfiguration, "minAppVersionForDPLExploreAndroid");
        if (asString != null) {
            return aVar.b(asString, false);
        }
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final boolean isARPlusUnlockEnabled(@NotNull PhotoPassSecretConfig photoPassSecretConfig, @NotNull RemoteConfiguration remoteConfiguration, @NotNull com.disney.wdpro.commons.utils.a aVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(photoPassSecretConfig, "<this>");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        int i = WhenMappings.$EnumSwitchMapping$1[photoPassSecretConfig.getArPlusUnlockState().ordinal()];
        if (i == 1) {
            return true;
        }
        if (i == 2) {
            return false;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        String asString = RemoteConfigurationKt.getAsString(remoteConfiguration, "minAppVersionDPLUnlockAndroid");
        if (asString != null) {
            return aVar.b(asString, false);
        }
        return false;
    }

    public static final boolean isAulaniCode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "scanResultString");
        return StringsKt.startsWith$default(str, AULANI_CODE, false, 2, (Object) null);
    }

    public static final boolean isSDK26OrAbove() {
        return true;
    }

    public static final boolean isSDK29OrAbove() {
        return true;
    }

    public static final boolean isSDK33OrAbove() {
        return Build.VERSION.SDK_INT >= 33;
    }

    public static final boolean isSameLens(@Nullable zk.a aVar, @Nullable zk.a aVar2) {
        if (aVar != null && aVar2 != null) {
            if (!aVar.a() && !aVar2.a()) {
                LensesComponent.Lens lensC = aVar.c();
                String id = lensC != null ? lensC.getId() : null;
                LensesComponent.Lens lensC2 = aVar2.c();
                return Intrinsics.areEqual(id, lensC2 != null ? lensC2.getId() : null);
            }
            if (aVar.a() && aVar2.a()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final boolean isSecureDetailViewEnabled(@NotNull PhotoPassSecretConfig photoPassSecretConfig) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(photoPassSecretConfig, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$1[photoPassSecretConfig.getDetailViewSecureState().ordinal()];
        if (i != 1) {
            if (i == 2) {
                return false;
            }
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final boolean isVPWEnabled(@NotNull PhotoPassSecretConfig photoPassSecretConfig, @NotNull RemoteConfiguration remoteConfiguration) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(photoPassSecretConfig, "<this>");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        int i = WhenMappings.$EnumSwitchMapping$1[photoPassSecretConfig.getVpwFeatureState().ordinal()];
        if (i == 1) {
            return true;
        }
        if (i == 2) {
            return false;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        Boolean asBoolean = RemoteConfigurationKt.getAsBoolean(remoteConfiguration, "enablePhotoPassVPWAndroid");
        if (asBoolean != null) {
            return asBoolean.booleanValue();
        }
        return false;
    }

    public static final void loadImageMedia(@NotNull ImageView imageView, @NotNull String str, @NotNull MediaType mediaType) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(mediaType, "type");
        Picasso.get().load(str).placeholder(R.drawable.loading_image_square).error(mediaType == MediaType.VIDEO ? R.drawable.video_gallery : R.drawable.no_image).resize(imageView.getContext().getResources().getDisplayMetrics().widthPixels, 0).onlyScaleDown().into(imageView);
    }

    public static /* synthetic */ void loadImageMedia$default(ImageView imageView, String str, MediaType mediaType, int i, Object obj) {
        if ((i & 2) != 0) {
            mediaType = MediaType.PICTURE;
        }
        loadImageMedia(imageView, str, mediaType);
    }

    public static final void loadImageMediaExtended(@NotNull ImageView imageView, @NotNull String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(str, "url");
        Picasso.get().load(str).placeholder(i).error(i2).fit().into(imageView);
    }

    public static /* synthetic */ void loadImageMediaExtended$default(ImageView imageView, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = R.drawable.loading_image_square;
        }
        if ((i3 & 4) != 0) {
            i2 = R.drawable.no_image;
        }
        loadImageMediaExtended(imageView, str, i, i2);
    }

    public static final void loadImageMediaWithGlide(@NotNull ImageView imageView, @NotNull String str, @NotNull MediaType mediaType) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(mediaType, "type");
        com.bumptech.glide.b.u(imageView).l(str).j().Y(R.drawable.loading_placeholder).i(mediaType == MediaType.VIDEO ? R.drawable.video_gallery : R.drawable.no_image).z0(imageView);
    }

    public static /* synthetic */ void loadImageMediaWithGlide$default(ImageView imageView, String str, MediaType mediaType, int i, Object obj) {
        if ((i & 2) != 0) {
            mediaType = MediaType.PICTURE;
        }
        loadImageMediaWithGlide(imageView, str, mediaType);
    }

    public static final void navigateToDeepLink(@NotNull com.disney.wdpro.aligator.c cVar, @NotNull String str) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "deepLink");
        cVar.o(new IntentNavigationEntry.b(new Intent("android.intent.action.VIEW", Uri.parse(str))).m());
    }

    public static final /* synthetic */ <T extends Parcelable> T parcelable(Bundle bundle, String str) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        if (Build.VERSION.SDK_INT >= 33) {
            Intrinsics.reifiedOperationMarker(4, "T");
            return (T) bundle.getParcelable(str, Parcelable.class);
        }
        T t = (T) bundle.getParcelable(str);
        Intrinsics.reifiedOperationMarker(2, "T");
        return t;
    }

    public static final void removeItemDecorations(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        while (recyclerView.getItemDecorationCount() > 0) {
            recyclerView.removeItemDecorationAt(0);
        }
    }

    @NotNull
    public static final String removeSpaceAndPrependPaddingIfNeeded(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String strReplace = new Regex(Constants.WHITE_SPACE_STRING).replace(str, "");
        StringBuilder sb = new StringBuilder();
        int i = 8;
        if (strReplace.length() <= 8) {
            sb.append(RIDE_ID_PREPEND_STRING);
        } else {
            int length = strReplace.length();
            i = PHOTO_PASS_CODE_MAX_LENGTH;
            if (length > PHOTO_PASS_CODE_MAX_LENGTH) {
                strReplace = strReplace.substring(0, strReplace.length() - (strReplace.length() - PHOTO_PASS_CODE_MAX_LENGTH));
                Intrinsics.checkNotNullExpressionValue(strReplace, "substring(...)");
            }
        }
        int length2 = i - strReplace.length();
        for (int i2 = 0; i2 < length2; i2++) {
            sb.append("0");
        }
        sb.append(strReplace);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final /* synthetic */ <T extends Serializable> T serializable(Bundle bundle, String str) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        if (Build.VERSION.SDK_INT >= 33) {
            Intrinsics.reifiedOperationMarker(4, "T");
            return (T) bundle.getSerializable(str, Serializable.class);
        }
        T t = (T) bundle.getSerializable(str);
        Intrinsics.reifiedOperationMarker(2, "T");
        return t;
    }

    @NotNull
    /* JADX INFO: renamed from: shadow-sBh4DkE, reason: not valid java name */
    public static final androidx.compose.ui.e m475shadowsBh4DkE(@NotNull androidx.compose.ui.e eVar, final long j, final float f, final float f2, final float f3, final float f4, final float f5, @NotNull androidx.compose.ui.e eVar2) {
        Intrinsics.checkNotNullParameter(eVar, "$this$shadow");
        Intrinsics.checkNotNullParameter(eVar2, "modifier");
        return eVar.then(androidx.compose.ui.draw.b.b(eVar2, new Function1() { // from class: com.disney.wdpro.photopasslib.ui.util.e
            public final Object invoke(Object obj) {
                return PhotoPassExtensionsUtils.shadow_sBh4DkE$lambda$0(f5, f4, f3, f2, j, f, (j2.f) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit shadow_sBh4DkE$lambda$0(float f, float f2, float f3, float f4, long j, float f5, j2.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "$this$drawBehind");
        c0 c0VarD = fVar.D0().d();
        i1 i1VarA = androidx.compose.ui.graphics.m.a();
        Paint paintO = i1VarA.o();
        float fT1 = fVar.T1(f);
        float f6 = 0.0f - fT1;
        float fT2 = fVar.T1(f2) + f6;
        float fT3 = fVar.T1(f3) + f6;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.b() >> 32)) + fT1;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (fVar.b() & 4294967295L)) + fT1;
        if (!h.j(f4, h.h(0))) {
            paintO.setMaskFilter(new BlurMaskFilter(fVar.T1(f4), BlurMaskFilter.Blur.NORMAL));
        }
        paintO.setColor(k0.j(j));
        c0VarD.y(fT2, fT3, fIntBitsToFloat, fIntBitsToFloat2, fVar.T1(f5), fVar.T1(f5), i1VarA);
        return Unit.INSTANCE;
    }

    public static final void slideDown(@NotNull View view, long j, @Nullable final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        final TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, view.getHeight());
        translateAnimation.setDuration(j);
        translateAnimation.setFillAfter(true);
        translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils.slideDown.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                translateAnimation.setAnimationListener(null);
                Function0<Unit> function1 = function0;
                if (function1 != null) {
                    function1.invoke();
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        });
        view.startAnimation(translateAnimation);
    }

    public static /* synthetic */ void slideDown$default(View view, long j, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 300;
        }
        if ((i & 2) != 0) {
            function0 = null;
        }
        slideDown(view, j, function0);
    }

    public static final void slideUp(@NotNull View view, long j, @Nullable final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        final TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, view.getHeight(), 0.0f);
        translateAnimation.setDuration(j);
        translateAnimation.setFillAfter(true);
        translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils.slideUp.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                translateAnimation.setAnimationListener(null);
                Function0<Unit> function1 = function0;
                if (function1 != null) {
                    function1.invoke();
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        });
        view.startAnimation(translateAnimation);
    }

    public static /* synthetic */ void slideUp$default(View view, long j, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 300;
        }
        if ((i & 2) != 0) {
            function0 = null;
        }
        slideUp(view, j, function0);
    }

    @Deprecated(message = "Use the safe nullable overload in ui.extentions.StringExtensions instead. It accepts a fallback default and handles null/malformed hex values without throwing.", replaceWith = @ReplaceWith(expression = "this.toComposeColor(default)", imports = {"com.disney.wdpro.photopasslib.ui.extentions.toComposeColor"}))
    public static final long toComposeColor(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String strRemovePrefix = StringsKt.removePrefix(str, "#");
        if (strRemovePrefix.length() == 6) {
            strRemovePrefix = "FF" + strRemovePrefix;
        }
        return k0.d(Long.parseLong(strRemovePrefix, CharsKt.checkRadix(PHOTO_PASS_CODE_MAX_LENGTH)));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @NotNull
    public static final e0 toComposeFontWeight(@Nullable String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1078030475:
                    if (str.equals("medium")) {
                        return e0.b.e();
                    }
                    break;
                case -1039745817:
                    if (str.equals("normal")) {
                        return e0.b.f();
                    }
                    break;
                case 3029637:
                    if (str.equals("bold")) {
                        return e0.b.b();
                    }
                    break;
                case 93818879:
                    if (str.equals("black")) {
                        return e0.b.a();
                    }
                    break;
                case 99152071:
                    if (str.equals("heavy")) {
                        return e0.b.b();
                    }
                    break;
            }
        }
        return e0.b.f();
    }

    @NotNull
    public static final yk.b toPhotoPassARPark(@NotNull PhotoPassPark photoPassPark) {
        Intrinsics.checkNotNullParameter(photoPassPark, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$2[photoPassPark.ordinal()];
        if (i != 1) {
            return i != 2 ? yk.b.UNSUPPORTED : yk.b.DLR;
        }
        return yk.b.WDW;
    }

    public static final int toPx(int i) {
        return (int) (i * Resources.getSystem().getDisplayMetrics().density);
    }

    public static final /* synthetic */ <T extends Parcelable> T parcelable(Intent intent, String str) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        if (Build.VERSION.SDK_INT >= 33) {
            Intrinsics.reifiedOperationMarker(4, "T");
            return (T) intent.getParcelableExtra(str, Parcelable.class);
        }
        T t = (T) intent.getParcelableExtra(str);
        Intrinsics.reifiedOperationMarker(2, "T");
        return t;
    }

    public static final /* synthetic */ <T extends Serializable> T serializable(Intent intent, String str) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        if (Build.VERSION.SDK_INT >= 33) {
            Intrinsics.reifiedOperationMarker(4, "T");
            return (T) intent.getSerializableExtra(str, Serializable.class);
        }
        T t = (T) intent.getSerializableExtra(str);
        Intrinsics.reifiedOperationMarker(2, "T");
        return t;
    }

    public static final void loadImageMediaWithGlide(@NotNull ImageView imageView, @NotNull Bitmap bitmap, int i, int i2) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        com.bumptech.glide.b.u(imageView).j(bitmap).X(i, i2).z0(imageView);
    }
}
