package com.braze;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.braze.Braze;
import com.braze.configuration.BrazeConfig;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.configuration.RuntimeAppConfigurationProvider;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.enums.BrazePushEventType;
import com.braze.enums.DataStoreKey;
import com.braze.events.BrazePushEvent;
import com.braze.events.BrazeUserChangeEvent;
import com.braze.events.ContentCardsUpdatedEvent;
import com.braze.events.IEventSubscriber;
import com.braze.events.IValueCallback;
import com.braze.events.InAppMessageEvent;
import com.braze.events.e;
import com.braze.images.DefaultBrazeImageLoader;
import com.braze.images.IBrazeImageLoader;
import com.braze.location.IBrazeGeofenceApi;
import com.braze.managers.a;
import com.braze.managers.d1;
import com.braze.managers.e1;
import com.braze.managers.t0;
import com.braze.managers.u0;
import com.braze.managers.w;
import com.braze.models.FeatureFlag;
import com.braze.models.cards.Card;
import com.braze.models.k;
import com.braze.models.outgoing.BrazeProperties;
import com.braze.models.push.BrazeNotificationPayload;
import com.braze.storage.GeofenceDataStoreProvider;
import com.braze.storage.j1;
import com.braze.storage.q0;
import com.braze.storage.s0;
import com.braze.storage.u1;
import com.braze.support.BrazeLogger;
import com.braze.support.PermissionUtils;
import com.braze.support.StringUtils;
import com.braze.support.ValidationUtils;
import com.braze.triggers.events.f;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000¤\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 þ\u00012\u00020\u0001:\u0002þ\u0001B\u0011\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b \u0010\u001fJ#\u0010$\u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u00182\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%J?\u0010,\u001a\u00020\u000b2\b\u0010&\u001a\u0004\u0018\u00010\u00182\b\u0010'\u001a\u0004\u0018\u00010\u00182\b\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010+\u001a\u00020*2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b,\u0010-J\u0019\u00100\u001a\u00020\u000b2\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b0\u00101J-\u00105\u001a\u00020\u000b2\b\u00102\u001a\u0004\u0018\u00010\u00182\b\u00103\u001a\u0004\u0018\u00010\u00182\b\u00104\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b5\u00106J#\u00108\u001a\u00020\u000b2\b\u00102\u001a\u0004\u0018\u00010\u00182\b\u00107\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u000bH\u0016¢\u0006\u0004\b:\u0010\u0013J\u000f\u0010;\u001a\u00020\u000bH\u0016¢\u0006\u0004\b;\u0010\u0013J\u000f\u0010<\u001a\u00020\u000bH\u0016¢\u0006\u0004\b<\u0010\u0013J\u0019\u0010?\u001a\u0004\u0018\u00010>2\u0006\u0010=\u001a\u00020\u0018H\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020\t2\u0006\u0010A\u001a\u00020\u0018H\u0016¢\u0006\u0004\bB\u0010\u001bJ\u000f\u0010C\u001a\u00020\u000bH\u0016¢\u0006\u0004\bC\u0010\u0013J\u001d\u0010G\u001a\u00020\u000b2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020E0DH\u0016¢\u0006\u0004\bG\u0010HJ\u001d\u0010J\u001a\u00020\u000b2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020I0DH\u0016¢\u0006\u0004\bJ\u0010HJ\u001d\u0010L\u001a\u00020\u000b2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020K0DH\u0016¢\u0006\u0004\bL\u0010HJ1\u0010P\u001a\u00020\u000b\"\u0004\b\u0000\u0010M2\f\u0010F\u001a\b\u0012\u0004\u0012\u00028\u00000D2\f\u0010O\u001a\b\u0012\u0004\u0012\u00028\u00000NH\u0016¢\u0006\u0004\bP\u0010QJ3\u0010R\u001a\u00020\u000b\"\u0004\b\u0000\u0010M2\u000e\u0010F\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010D2\f\u0010O\u001a\b\u0012\u0004\u0012\u00028\u00000NH\u0016¢\u0006\u0004\bR\u0010QJ\u0019\u0010T\u001a\u00020\u000b2\b\u0010S\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\bT\u0010UJ#\u0010T\u001a\u00020\u000b2\b\u0010S\u001a\u0004\u0018\u00010\u00182\b\u0010V\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\bT\u00109J\u001d\u0010Z\u001a\u00020\u000b2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020X0WH\u0016¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020*H\u0016¢\u0006\u0004\b\\\u0010]J\u0017\u0010`\u001a\n\u0012\u0004\u0012\u00020_\u0018\u00010^H\u0016¢\u0006\u0004\b`\u0010aJ\u001b\u0010c\u001a\u0004\u0018\u00010_2\b\u0010b\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\bc\u0010dJ\u001b\u0010c\u001a\u0004\u0018\u00010_2\b\u0010f\u001a\u0004\u0018\u00010eH\u0016¢\u0006\u0004\bc\u0010gJ\u000f\u0010h\u001a\u00020\u000bH\u0016¢\u0006\u0004\bh\u0010\u0013J\u0017\u0010k\u001a\u00020\u000b2\u0006\u0010i\u001a\u00020\tH\u0000¢\u0006\u0004\bj\u0010\rJ!\u0010n\u001a\u00020\u000b2\u0006\u0010l\u001a\u00020\u00182\b\u0010S\u001a\u0004\u0018\u00010\u0018H\u0000¢\u0006\u0004\bm\u00109J\u000f\u0010p\u001a\u00020\u000bH\u0000¢\u0006\u0004\bo\u0010\u0013J\u000f\u0010r\u001a\u00020\u000bH\u0000¢\u0006\u0004\bq\u0010\u0013J\u0017\u0010t\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020.H\u0000¢\u0006\u0004\bs\u00101J\u000f\u0010v\u001a\u00020\u000bH\u0000¢\u0006\u0004\bu\u0010\u0013J\u000f\u0010x\u001a\u00020\u000bH\u0000¢\u0006\u0004\bw\u0010\u0013J\u000f\u0010z\u001a\u00020\u000bH\u0000¢\u0006\u0004\by\u0010\u0013J\u0017\u0010~\u001a\u00020\u000b2\u0006\u0010{\u001a\u00020EH\u0000¢\u0006\u0004\b|\u0010}J\u0018\u0010\u0080\u0001\u001a\u00020\u000b2\u0006\u0010{\u001a\u00020EH\u0000¢\u0006\u0004\b\u007f\u0010}J&\u0010\u0087\u0001\u001a\u00020\u000b2\b\u0010\u0082\u0001\u001a\u00030\u0081\u00012\b\u0010\u0084\u0001\u001a\u00030\u0083\u0001H\u0000¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J$\u0010\u008c\u0001\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u00182\b\u0010\u0089\u0001\u001a\u00030\u0088\u0001H\u0000¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u001c\u0010\u008f\u0001\u001a\u00020\u000b2\b\u0010\u0089\u0001\u001a\u00030\u0088\u0001H\u0000¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u0011\u0010\u0091\u0001\u001a\u00020\u000bH\u0000¢\u0006\u0005\b\u0090\u0001\u0010\u0013J\u001a\u0010\u0094\u0001\u001a\u00020\u000b2\u0007\u0010\u0092\u0001\u001a\u00020\u0018H\u0000¢\u0006\u0005\b\u0093\u0001\u0010UJ\u001a\u0010\u0097\u0001\u001a\u00020\t2\u0007\u0010\u0095\u0001\u001a\u00020\u0018H\u0000¢\u0006\u0005\b\u0096\u0001\u0010\u001bJ\u0081\u0001\u0010¦\u0001\u001a\u00028\u0000\"\u0004\b\u0000\u0010M2\u0007\u0010\u0098\u0001\u001a\u00028\u00002\u000e\u0010\u009a\u0001\u001a\t\u0012\u0004\u0012\u00020\u00180\u0099\u00012\t\b\u0002\u0010\u009b\u0001\u001a\u00020\t2\t\b\u0002\u0010\u009c\u0001\u001a\u00020\t2\t\b\u0002\u0010\u009d\u0001\u001a\u00020\t2-\u0010£\u0001\u001a(\b\u0001\u0012\u0005\u0012\u00030\u009f\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00028\u00000 \u0001\u0012\u0007\u0012\u0005\u0018\u00010¡\u00010\u009e\u0001¢\u0006\u0003\b¢\u0001H\u0001¢\u0006\u0006\b¤\u0001\u0010¥\u0001JS\u0010©\u0001\u001a\u00020\u000b2\u000e\u0010\u009a\u0001\u001a\t\u0012\u0004\u0012\u00020\u00180\u0099\u00012\t\b\u0002\u0010\u009b\u0001\u001a\u00020\t2\t\b\u0002\u0010\u009c\u0001\u001a\u00020\t2\t\b\u0002\u0010\u009d\u0001\u001a\u00020\t2\u000e\u0010£\u0001\u001a\t\u0012\u0004\u0012\u00020\u000b0\u0099\u0001H\u0001¢\u0006\u0006\b§\u0001\u0010¨\u0001J\u001b\u0010\u00ad\u0001\u001a\u00030ª\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0006\b«\u0001\u0010¬\u0001R4\u0010°\u0001\u001a\u00030®\u00012\b\u0010¯\u0001\u001a\u00030®\u00018\u0016@VX\u0096\u000e¢\u0006\u0018\n\u0006\b°\u0001\u0010±\u0001\u001a\u0006\b²\u0001\u0010³\u0001\"\u0006\b´\u0001\u0010µ\u0001R\u0019\u0010¶\u0001\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u001a\u0010¹\u0001\u001a\u00030¸\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¹\u0001\u0010º\u0001R\u0019\u0010»\u0001\u001a\u00020X8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b»\u0001\u0010¼\u0001R2\u0010½\u0001\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0081\u000e¢\u0006\u001f\n\u0006\b½\u0001\u0010¾\u0001\u0012\u0005\bÃ\u0001\u0010\u0013\u001a\u0006\b¿\u0001\u0010À\u0001\"\u0006\bÁ\u0001\u0010Â\u0001R\u0019\u0010Ä\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010Å\u0001R1\u0010Ç\u0001\u001a\u00030Æ\u00018\u0000@\u0000X\u0081.¢\u0006\u001f\n\u0006\bÇ\u0001\u0010È\u0001\u0012\u0005\bÍ\u0001\u0010\u0013\u001a\u0006\bÉ\u0001\u0010Ê\u0001\"\u0006\bË\u0001\u0010Ì\u0001R1\u0010Ï\u0001\u001a\u00030Î\u00018\u0000@\u0000X\u0081\u000e¢\u0006\u001f\n\u0006\bÏ\u0001\u0010Ð\u0001\u0012\u0005\bÕ\u0001\u0010\u0013\u001a\u0006\bÑ\u0001\u0010Ò\u0001\"\u0006\bÓ\u0001\u0010Ô\u0001R1\u0010×\u0001\u001a\u00030Ö\u00018\u0000@\u0000X\u0081.¢\u0006\u001f\n\u0006\b×\u0001\u0010Ø\u0001\u0012\u0005\bÝ\u0001\u0010\u0013\u001a\u0006\bÙ\u0001\u0010Ú\u0001\"\u0006\bÛ\u0001\u0010Ü\u0001R1\u0010Þ\u0001\u001a\u00030ª\u00018\u0000@\u0000X\u0081.¢\u0006\u001f\n\u0006\bÞ\u0001\u0010ß\u0001\u0012\u0005\bä\u0001\u0010\u0013\u001a\u0006\bà\u0001\u0010á\u0001\"\u0006\bâ\u0001\u0010ã\u0001R1\u0010æ\u0001\u001a\u00030å\u00018\u0000@\u0000X\u0081.¢\u0006\u001f\n\u0006\bæ\u0001\u0010ç\u0001\u0012\u0005\bì\u0001\u0010\u0013\u001a\u0006\bè\u0001\u0010é\u0001\"\u0006\bê\u0001\u0010ë\u0001R1\u0010î\u0001\u001a\u00030í\u00018\u0000@\u0000X\u0081.¢\u0006\u001f\n\u0006\bî\u0001\u0010ï\u0001\u0012\u0005\bô\u0001\u0010\u0013\u001a\u0006\bð\u0001\u0010ñ\u0001\"\u0006\bò\u0001\u0010ó\u0001R\u0019\u0010÷\u0001\u001a\u0004\u0018\u00010I8BX\u0082\u0004¢\u0006\b\u001a\u0006\bõ\u0001\u0010ö\u0001R\u0018\u0010ù\u0001\u001a\u0004\u0018\u00010X8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bZ\u0010ø\u0001R-\u0010ý\u0001\u001a\u0004\u0018\u00010\u00182\t\u0010¯\u0001\u001a\u0004\u0018\u00010\u00188V@VX\u0096\u000e¢\u0006\u000f\u001a\u0006\bú\u0001\u0010û\u0001\"\u0005\bü\u0001\u0010U¨\u0006ÿ\u0001"}, d2 = {"Lcom/braze/Braze;", "Lcom/braze/IBraze;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/braze/managers/i0;", "getDeviceDataProvider", "()Lcom/braze/managers/i0;", "", "isOffline", "", "setSyncPolicyOfflineStatus", "(Z)V", "", "throwable", "publishError", "(Ljava/lang/Throwable;)V", "verifyProperSdkSetup", "()V", "Lcom/braze/managers/e1;", "dependencyProvider", "setUserSpecificMemberVariablesAndStartDispatch", "(Lcom/braze/managers/e1;)V", "", "key", "isEphemeralEventKey", "(Ljava/lang/String;)Z", "Landroid/app/Activity;", "activity", "openSession", "(Landroid/app/Activity;)V", "closeSession", "eventName", "Lcom/braze/models/outgoing/BrazeProperties;", "properties", "logCustomEvent", "(Ljava/lang/String;Lcom/braze/models/outgoing/BrazeProperties;)V", "productId", "currencyCode", "Ljava/math/BigDecimal;", "price", "", "quantity", "logPurchase", "(Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;ILcom/braze/models/outgoing/BrazeProperties;)V", "Landroid/content/Intent;", "intent", "logPushNotificationOpened", "(Landroid/content/Intent;)V", "campaignId", "actionId", "actionType", "logPushNotificationActionClicked", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "pageId", "logPushStoryPageClicked", "(Ljava/lang/String;Ljava/lang/String;)V", "requestContentCardsRefresh", "requestContentCardsRefreshFromCache", "refreshFeatureFlags", "id", "Lcom/braze/models/FeatureFlag;", "getFeatureFlag", "(Ljava/lang/String;)Lcom/braze/models/FeatureFlag;", "placementId", "logBannerImpression", "requestImmediateDataFlush", "Lcom/braze/events/IEventSubscriber;", "Lcom/braze/events/InAppMessageEvent;", "subscriber", "subscribeToNewInAppMessages", "(Lcom/braze/events/IEventSubscriber;)V", "Lcom/braze/events/ContentCardsUpdatedEvent;", "subscribeToContentCardsUpdates", "Lcom/braze/events/BrazeUserChangeEvent;", "subscribeToChangeUserEvents", "T", "Ljava/lang/Class;", "eventClass", "addSingleSynchronousSubscription", "(Lcom/braze/events/IEventSubscriber;Ljava/lang/Class;)V", "removeSingleSubscription", "userId", "changeUser", "(Ljava/lang/String;)V", "sdkAuthSignature", "Lcom/braze/events/IValueCallback;", "Lcom/braze/BrazeUser;", "completionCallback", "getCurrentUser", "(Lcom/braze/events/IValueCallback;)V", "getContentCardUnviewedCount", "()I", "", "Lcom/braze/models/cards/Card;", "getCachedContentCards", "()Ljava/util/List;", "contentCardString", "deserializeContentCard", "(Ljava/lang/String;)Lcom/braze/models/cards/Card;", "Lorg/json/JSONObject;", "contentCardJson", "(Lorg/json/JSONObject;)Lcom/braze/models/cards/Card;", "requestLocationInitialization", "ignoreRateLimit", "requestGeofenceRefresh$android_sdk_base_release", "requestGeofenceRefresh", "serializedCardJson", "addSerializedCardJsonToStorage$android_sdk_base_release", "addSerializedCardJsonToStorage", "requestGeofencesInitialization$android_sdk_base_release", "requestGeofencesInitialization", "requestSingleLocationUpdate$android_sdk_base_release", "requestSingleLocationUpdate", "handleInAppMessageTestPush$android_sdk_base_release", "handleInAppMessageTestPush", "handleInternalBannerRefresh$android_sdk_base_release", "handleInternalBannerRefresh", "deleteRegisteredGeofenceCache$android_sdk_base_release", "deleteRegisteredGeofenceCache", "applyPendingRuntimeConfiguration$android_sdk_base_release", "applyPendingRuntimeConfiguration", "event", "retryInAppMessage$android_sdk_base_release", "(Lcom/braze/events/InAppMessageEvent;)V", "retryInAppMessage", "reenqueueInAppMessage$android_sdk_base_release", "reenqueueInAppMessage", "Lcom/braze/enums/BrazePushEventType;", "pushActionType", "Lcom/braze/models/push/BrazeNotificationPayload;", "payload", "publishBrazePushAction$android_sdk_base_release", "(Lcom/braze/enums/BrazePushEventType;Lcom/braze/models/push/BrazeNotificationPayload;)V", "publishBrazePushAction", "", "timeInMs", "logPushDelivery$android_sdk_base_release", "(Ljava/lang/String;J)V", "logPushDelivery", "schedulePushDelivery$android_sdk_base_release", "(J)V", "schedulePushDelivery", "performPushDeliveryFlush$android_sdk_base_release", "performPushDeliveryFlush", "campaign", "logPushMaxCampaign$android_sdk_base_release", "logPushMaxCampaign", "pushId", "validateAndStorePushId$android_sdk_base_release", "validateAndStorePushId", "defaultValueOnException", "Lkotlin/Function0;", "errorLog", "earlyReturnIfDisabled", "earlyReturnIfDelayedInitEnabled", "earlyReturnIfUdmUninitialized", "Lkotlin/Function2;", "Lkotlinx/coroutines/p0;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "runForResult$android_sdk_base_release", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;ZZZLkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "runForResult", "run$android_sdk_base_release", "(Lkotlin/jvm/functions/Function0;ZZZLkotlin/jvm/functions/Function0;)V", "run", "Lcom/braze/configuration/BrazeConfigurationProvider;", "getConfigurationProviderSafe$android_sdk_base_release", "(Landroid/content/Context;)Lcom/braze/configuration/BrazeConfigurationProvider;", "getConfigurationProviderSafe", "Lcom/braze/images/IBrazeImageLoader;", "value", "imageLoader", "Lcom/braze/images/IBrazeImageLoader;", "getImageLoader", "()Lcom/braze/images/IBrazeImageLoader;", "setImageLoader", "(Lcom/braze/images/IBrazeImageLoader;)V", "applicationContext", "Landroid/content/Context;", "Lcom/braze/configuration/e;", "offlineUserStorageProvider", "Lcom/braze/configuration/e;", "brazeUser", "Lcom/braze/BrazeUser;", "isApiKeyPresent", "Ljava/lang/Boolean;", "isApiKeyPresent$android_sdk_base_release", "()Ljava/lang/Boolean;", "setApiKeyPresent$android_sdk_base_release", "(Ljava/lang/Boolean;)V", "isApiKeyPresent$android_sdk_base_release$annotations", "isInstanceStopped", "Z", "Lcom/braze/managers/j0;", "deviceIdProvider", "Lcom/braze/managers/j0;", "getDeviceIdProvider$android_sdk_base_release", "()Lcom/braze/managers/j0;", "setDeviceIdProvider$android_sdk_base_release", "(Lcom/braze/managers/j0;)V", "getDeviceIdProvider$android_sdk_base_release$annotations", "Lcom/braze/events/e;", "externalIEventMessenger", "Lcom/braze/events/e;", "getExternalIEventMessenger$android_sdk_base_release", "()Lcom/braze/events/e;", "setExternalIEventMessenger$android_sdk_base_release", "(Lcom/braze/events/e;)V", "getExternalIEventMessenger$android_sdk_base_release$annotations", "Lcom/braze/managers/l0;", "registrationDataProvider", "Lcom/braze/managers/l0;", "getRegistrationDataProvider$android_sdk_base_release", "()Lcom/braze/managers/l0;", "setRegistrationDataProvider$android_sdk_base_release", "(Lcom/braze/managers/l0;)V", "getRegistrationDataProvider$android_sdk_base_release$annotations", "configurationProvider", "Lcom/braze/configuration/BrazeConfigurationProvider;", "getConfigurationProvider$android_sdk_base_release", "()Lcom/braze/configuration/BrazeConfigurationProvider;", "setConfigurationProvider$android_sdk_base_release", "(Lcom/braze/configuration/BrazeConfigurationProvider;)V", "getConfigurationProvider$android_sdk_base_release$annotations", "Lcom/braze/managers/q0;", "pushDeliveryManager", "Lcom/braze/managers/q0;", "getPushDeliveryManager$android_sdk_base_release", "()Lcom/braze/managers/q0;", "setPushDeliveryManager$android_sdk_base_release", "(Lcom/braze/managers/q0;)V", "getPushDeliveryManager$android_sdk_base_release$annotations", "Lcom/braze/managers/m0;", "udm", "Lcom/braze/managers/m0;", "getUdm$android_sdk_base_release", "()Lcom/braze/managers/m0;", "setUdm$android_sdk_base_release", "(Lcom/braze/managers/m0;)V", "getUdm$android_sdk_base_release$annotations", "getCachedContentCardsUpdatedEvent", "()Lcom/braze/events/ContentCardsUpdatedEvent;", "cachedContentCardsUpdatedEvent", "()Lcom/braze/BrazeUser;", "currentUser", "getRegisteredPushToken", "()Ljava/lang/String;", "setRegisteredPushToken", "registeredPushToken", "Companion", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Braze implements IBraze {
    private static boolean areOutboundNetworkRequestsOffline;
    private static IBrazeNotificationFactory customBrazeNotificationFactory;
    private static q0 delayedInitializationProvider;
    private static com.braze.managers.i0 deviceDataProvider;
    private static IBrazeEndpointProvider endpointProvider;
    private static volatile Braze instance;
    private static j1 sdkEnablementProvider;
    private static boolean shouldMockNetworkRequestsAndDropEvents;
    private static e staticExternalIEventMessenger;
    private Context applicationContext;
    private BrazeUser brazeUser;
    public BrazeConfigurationProvider configurationProvider;
    public com.braze.managers.j0 deviceIdProvider;
    private e externalIEventMessenger;
    private IBrazeImageLoader imageLoader;
    private Boolean isApiKeyPresent;
    private boolean isInstanceStopped;
    private com.braze.configuration.e offlineUserStorageProvider;
    public com.braze.managers.q0 pushDeliveryManager;
    public com.braze.managers.l0 registrationDataProvider;
    public com.braze.managers.m0 udm;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ReentrantLock brazeClassLock = new ReentrantLock();
    private static final Set<String> KNOWN_APP_CRAWLER_DEVICE_MODELS = SetsKt.setOf("calypso appcrawler");
    private static final Set<String> NECESSARY_BRAZE_SDK_PERMISSIONS = SetsKt.setOf(new String[]{"android.permission.ACCESS_NETWORK_STATE", "android.permission.INTERNET"});
    private static final ReentrantLock endpointProviderLock = new ReentrantLock();
    private static boolean shouldRequestFrameworkListenToNetworkUpdates = true;
    private static final List<BrazeConfig> pendingConfigurations = new ArrayList();
    private static final BrazeConfig clearConfigSentinel = new BrazeConfig.Builder().build();

    @Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u0005\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\tH\u0007¢\u0006\u0004\b!\u0010\u000bJ\u0019\u0010%\u001a\u00020\u00162\b\u0010\"\u001a\u0004\u0018\u00010\u0011H\u0001¢\u0006\u0004\b#\u0010$J\u0017\u0010)\u001a\u00020&2\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b'\u0010(J\u001f\u00100\u001a\u00020\u00162\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,H\u0001¢\u0006\u0004\b.\u0010/R*\u00101\u001a\u0004\u0018\u00010\u00068\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b1\u00102\u0012\u0004\b7\u0010\u0003\u001a\u0004\b3\u00104\"\u0004\b5\u00106R*\u00108\u001a\u0004\u0018\u00010&8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b8\u00109\u0012\u0004\b=\u0010\u0003\u001a\u0004\b'\u0010:\"\u0004\b;\u0010<R*\u0010?\u001a\u0004\u0018\u00010>8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b?\u0010@\u0012\u0004\bE\u0010\u0003\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR*\u0010G\u001a\u0004\u0018\u00010F8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\bG\u0010H\u0012\u0004\bM\u0010\u0003\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR*\u0010S\u001a\u00020\t2\u0006\u0010N\u001a\u00020\t8F@FX\u0087\u000e¢\u0006\u0012\u0012\u0004\bR\u0010\u0003\u001a\u0004\bO\u0010\u000b\"\u0004\bP\u0010QR\u001a\u0010T\u001a\u00020\t8FX\u0087\u0004¢\u0006\f\u0012\u0004\bU\u0010\u0003\u001a\u0004\bT\u0010\u000bR\u001a\u0010V\u001a\u00020\t8FX\u0087\u0004¢\u0006\f\u0012\u0004\bW\u0010\u0003\u001a\u0004\bV\u0010\u000bR\u001a\u0010X\u001a\u00020\t8FX\u0087\u0004¢\u0006\f\u0012\u0004\bY\u0010\u0003\u001a\u0004\bX\u0010\u000bR\u0014\u0010[\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00110]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00110]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010_R\u0018\u0010a\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010c\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010\\R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010dR\u0016\u0010e\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010g\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010fR\u001a\u0010i\u001a\b\u0012\u0004\u0012\u00020\u001d0h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0014\u0010k\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010l¨\u0006m"}, d2 = {"Lcom/braze/Braze$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/braze/storage/j1;", "getSdkEnablementProvider", "(Landroid/content/Context;)Lcom/braze/storage/j1;", "", "shouldAllowSingletonInitialization", "()Z", "Lcom/braze/Braze;", "getInstance", "(Landroid/content/Context;)Lcom/braze/Braze;", "Lcom/braze/configuration/BrazeConfigurationProvider;", "configurationProvider", "", "getConfiguredApiKey", "(Lcom/braze/configuration/BrazeConfigurationProvider;)Ljava/lang/String;", "Lcom/braze/IBrazeEndpointProvider;", "endpointProvider", "", "setEndpointProvider", "(Lcom/braze/IBrazeEndpointProvider;)V", "Landroid/net/Uri;", "brazeEndpoint", "getApiEndpoint", "(Landroid/net/Uri;)Landroid/net/Uri;", "Lcom/braze/configuration/BrazeConfig;", "config", "configure", "(Landroid/content/Context;Lcom/braze/configuration/BrazeConfig;)Z", "enableMockNetworkRequestsAndDropEventsMode", "configuredCustomEndpoint", "setConfiguredCustomEndpoint$android_sdk_base_release", "(Ljava/lang/String;)V", "setConfiguredCustomEndpoint", "Lcom/braze/storage/q0;", "getDelayedInitializationProvider$android_sdk_base_release", "(Landroid/content/Context;)Lcom/braze/storage/q0;", "getDelayedInitializationProvider", "Landroid/content/Intent;", "intent", "Lcom/braze/managers/h0;", "brazeManager", "requestTriggersIfInAppMessageTestPush$android_sdk_base_release", "(Landroid/content/Intent;Lcom/braze/managers/h0;)V", "requestTriggersIfInAppMessageTestPush", "sdkEnablementProvider", "Lcom/braze/storage/j1;", "getSdkEnablementProvider$android_sdk_base_release", "()Lcom/braze/storage/j1;", "setSdkEnablementProvider$android_sdk_base_release", "(Lcom/braze/storage/j1;)V", "getSdkEnablementProvider$android_sdk_base_release$annotations", "delayedInitializationProvider", "Lcom/braze/storage/q0;", "()Lcom/braze/storage/q0;", "setDelayedInitializationProvider$android_sdk_base_release", "(Lcom/braze/storage/q0;)V", "getDelayedInitializationProvider$android_sdk_base_release$annotations", "Lcom/braze/IBrazeNotificationFactory;", "customBrazeNotificationFactory", "Lcom/braze/IBrazeNotificationFactory;", "getCustomBrazeNotificationFactory", "()Lcom/braze/IBrazeNotificationFactory;", "setCustomBrazeNotificationFactory", "(Lcom/braze/IBrazeNotificationFactory;)V", "getCustomBrazeNotificationFactory$annotations", "Lcom/braze/events/e;", "staticExternalIEventMessenger", "Lcom/braze/events/e;", "getStaticExternalIEventMessenger$android_sdk_base_release", "()Lcom/braze/events/e;", "setStaticExternalIEventMessenger$android_sdk_base_release", "(Lcom/braze/events/e;)V", "getStaticExternalIEventMessenger$android_sdk_base_release$annotations", "isOffline", "getOutboundNetworkRequestsOffline", "setOutboundNetworkRequestsOffline", "(Z)V", "getOutboundNetworkRequestsOffline$annotations", "outboundNetworkRequestsOffline", "isDisabled", "isDisabled$annotations", "isDelayedInitializationEnabled", "isDelayedInitializationEnabled$annotations", "isSdkDisabledOrDelayed", "isSdkDisabledOrDelayed$annotations", "Ljava/util/concurrent/locks/ReentrantLock;", "brazeClassLock", "Ljava/util/concurrent/locks/ReentrantLock;", "", "KNOWN_APP_CRAWLER_DEVICE_MODELS", "Ljava/util/Set;", "NECESSARY_BRAZE_SDK_PERMISSIONS", "instance", "Lcom/braze/Braze;", "endpointProviderLock", "Lcom/braze/IBrazeEndpointProvider;", "shouldMockNetworkRequestsAndDropEvents", "Z", "areOutboundNetworkRequestsOffline", "", "pendingConfigurations", "Ljava/util/List;", "clearConfigSentinel", "Lcom/braze/configuration/BrazeConfig;", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String _get_isDelayedInitializationEnabled_$lambda$5() {
            return "DelayedInitializationProvider was null. Returning delayed initialization as disabled.";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String _get_isDelayedInitializationEnabled_$lambda$6() {
            return "Delayed initialization mode is enabled. Actions will not be performed on the SDK.";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String _get_isDisabled_$lambda$2() {
            return "SDK enablement provider was null. Returning SDK as enabled.";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String _get_isDisabled_$lambda$3() {
            return "API key not present. Actions will not be performed on the SDK.";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String _get_isDisabled_$lambda$4() {
            return "SDK is disabled. Actions will not be performed on the SDK.";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String _set_outboundNetworkRequestsOffline_$lambda$0(boolean z) {
            return "Braze SDK outbound network requests are now " + (z ? "disabled" : "enabled");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String configure$lambda$15(BrazeConfig brazeConfig) {
            return "Braze.configure() called with configuration: " + brazeConfig;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String configure$lambda$18$lambda$16() {
            return "Braze.configure() cannot be called while the singleton is still live.";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String configure$lambda$18$lambda$17() {
            return "Braze.configure() called with a null config; Clearing all configuration values.";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String enableMockNetworkRequestsAndDropEventsMode$lambda$23$lambda$21() {
            return "Braze network requests already being mocked. Note that events dispatched in this mode are dropped.";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String enableMockNetworkRequestsAndDropEventsMode$lambda$23$lambda$22() {
            return "Braze network requests will be mocked. Events dispatchedin this mode will be dropped.";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String enableMockNetworkRequestsAndDropEventsMode$lambda$24() {
            return "Attempt to enable mocking Braze network requests had no effect since getInstance() has already been called.";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String getApiEndpoint$lambda$14$lambda$13$lambda$12() {
            return "Caught exception trying to get a Braze API endpoint from the BrazeEndpointProvider. Using the original URI";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String getConfiguredApiKey$lambda$9() {
            return "Caught exception while retrieving API key.";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String getInstance$lambda$8$lambda$7() {
            return "Created external messenger " + Braze.INSTANCE.getStaticExternalIEventMessenger$android_sdk_base_release();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final j1 getSdkEnablementProvider(Context context) {
            j1 sdkEnablementProvider$android_sdk_base_release = getSdkEnablementProvider$android_sdk_base_release();
            if (sdkEnablementProvider$android_sdk_base_release != null) {
                return sdkEnablementProvider$android_sdk_base_release;
            }
            j1 j1Var = new j1(context);
            setSdkEnablementProvider$android_sdk_base_release(j1Var);
            return j1Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String requestTriggersIfInAppMessageTestPush$lambda$49() {
            return "Push contained key for fetching test triggers, fetching triggers.";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Uri setConfiguredCustomEndpoint$lambda$45$lambda$44(String str, Uri uri) {
            String authority;
            Intrinsics.checkNotNullParameter(uri, "brazeEndpoint");
            Uri uri2 = str != null ? Uri.parse(str) : null;
            String scheme = uri2 != null ? uri2.getScheme() : null;
            boolean z = scheme == null || StringsKt.isBlank(scheme) || (authority = uri2.getAuthority()) == null || StringsKt.isBlank(authority);
            Uri.Builder builder = new Uri.Builder();
            if (z || uri2.getScheme() == null) {
                builder.scheme(uri.getScheme());
            } else {
                builder.scheme(uri2.getScheme());
            }
            if (z) {
                builder.encodedAuthority(str);
            } else if (uri2.getEncodedAuthority() != null) {
                builder.encodedAuthority(uri2.getEncodedAuthority());
            } else {
                builder.encodedAuthority(uri.getEncodedAuthority());
            }
            if (z || uri2.getPath() == null) {
                builder.path(uri.getPath());
            } else {
                builder.path(uri2.getPath() + uri.getPath());
            }
            return builder.build();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        private final boolean shouldAllowSingletonInitialization() throws NoWhenBranchMatchedException {
            Braze braze = Braze.instance;
            if (braze == null) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: we.d5
                    public final Object invoke() {
                        return Braze.Companion.shouldAllowSingletonInitialization$lambda$46();
                    }
                }, 6, (Object) null);
                return true;
            }
            if (braze.isInstanceStopped) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: we.e5
                    public final Object invoke() {
                        return Braze.Companion.shouldAllowSingletonInitialization$lambda$47();
                    }
                }, 7, (Object) null);
                return true;
            }
            if (!Intrinsics.areEqual(Boolean.FALSE, braze.getIsApiKeyPresent())) {
                return false;
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: we.f5
                public final Object invoke() {
                    return Braze.Companion.shouldAllowSingletonInitialization$lambda$48();
                }
            }, 7, (Object) null);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String shouldAllowSingletonInitialization$lambda$46() {
            return "The instance is null. Allowing instance initialization";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String shouldAllowSingletonInitialization$lambda$47() {
            return "The instance was stopped. Allowing instance initialization";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String shouldAllowSingletonInitialization$lambda$48() {
            return "No API key was found previously. Allowing instance initialization";
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @JvmStatic
        public final boolean configure(Context context, final BrazeConfig config) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(context, "context");
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeLogger.Priority priority = BrazeLogger.Priority.I;
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Function0() { // from class: we.l5
                public final Object invoke() {
                    return Braze.Companion.configure$lambda$15(config);
                }
            }, 6, (Object) null);
            ReentrantLock reentrantLock = Braze.brazeClassLock;
            reentrantLock.lock();
            try {
                Braze braze = Braze.instance;
                if (braze != null && !braze.isInstanceStopped && Intrinsics.areEqual(Boolean.TRUE, braze.getIsApiKeyPresent())) {
                    BrazeLogger.brazelog$default(brazeLogger, (Object) Braze.INSTANCE, priority, (Throwable) null, false, new Function0() { // from class: we.t4
                        public final Object invoke() {
                            return Braze.Companion.configure$lambda$18$lambda$16();
                        }
                    }, 6, (Object) null);
                    return false;
                }
                if (config != null) {
                    Braze.pendingConfigurations.add(config);
                } else {
                    BrazeLogger.brazelog$default(brazeLogger, (Object) Braze.INSTANCE, priority, (Throwable) null, false, new Function0() { // from class: we.u4
                        public final Object invoke() {
                            return Braze.Companion.configure$lambda$18$lambda$17();
                        }
                    }, 6, (Object) null);
                    Braze.pendingConfigurations.add(Braze.clearConfigSentinel);
                }
                return true;
            } finally {
                reentrantLock.unlock();
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @JvmStatic
        public final boolean enableMockNetworkRequestsAndDropEventsMode() throws NoWhenBranchMatchedException {
            if (Braze.instance == null) {
                ReentrantLock reentrantLock = Braze.brazeClassLock;
                reentrantLock.lock();
                try {
                    if (Braze.instance == null) {
                        if (Braze.shouldMockNetworkRequestsAndDropEvents) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) Braze.INSTANCE, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: we.g5
                                public final Object invoke() {
                                    return Braze.Companion.enableMockNetworkRequestsAndDropEventsMode$lambda$23$lambda$21();
                                }
                            }, 6, (Object) null);
                        } else {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) Braze.INSTANCE, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: we.h5
                                public final Object invoke() {
                                    return Braze.Companion.enableMockNetworkRequestsAndDropEventsMode$lambda$23$lambda$22();
                                }
                            }, 6, (Object) null);
                            Braze.shouldMockNetworkRequestsAndDropEvents = true;
                        }
                        reentrantLock.unlock();
                        return true;
                    }
                    Unit unit = Unit.INSTANCE;
                    reentrantLock.unlock();
                } catch (Throwable th2) {
                    reentrantLock.unlock();
                    throw th2;
                }
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: we.i5
                public final Object invoke() {
                    return Braze.Companion.enableMockNetworkRequestsAndDropEventsMode$lambda$24();
                }
            }, 6, (Object) null);
            return false;
        }

        @JvmStatic
        public final Uri getApiEndpoint(Uri brazeEndpoint) {
            Intrinsics.checkNotNullParameter(brazeEndpoint, "brazeEndpoint");
            ReentrantLock reentrantLock = Braze.endpointProviderLock;
            reentrantLock.lock();
            try {
                IBrazeEndpointProvider iBrazeEndpointProvider = Braze.endpointProvider;
                if (iBrazeEndpointProvider != null) {
                    try {
                        Uri apiEndpoint = iBrazeEndpointProvider.getApiEndpoint(brazeEndpoint);
                        if (apiEndpoint != null) {
                            reentrantLock.unlock();
                            return apiEndpoint;
                        }
                    } catch (Exception e) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) Braze.INSTANCE, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: we.a5
                            public final Object invoke() {
                                return Braze.Companion.getApiEndpoint$lambda$14$lambda$13$lambda$12();
                            }
                        }, 4, (Object) null);
                    }
                }
                reentrantLock.unlock();
                return brazeEndpoint;
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @JvmStatic
        public final String getConfiguredApiKey(BrazeConfigurationProvider configurationProvider) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(configurationProvider, "configurationProvider");
            try {
                return configurationProvider.getBrazeApiKey().a;
            } catch (Exception e) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: we.b5
                    public final Object invoke() {
                        return Braze.Companion.getConfiguredApiKey$lambda$9();
                    }
                }, 4, (Object) null);
                return null;
            }
        }

        public final IBrazeNotificationFactory getCustomBrazeNotificationFactory() {
            return Braze.customBrazeNotificationFactory;
        }

        public final q0 getDelayedInitializationProvider$android_sdk_base_release() {
            return Braze.delayedInitializationProvider;
        }

        @JvmStatic
        public final Braze getInstance(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (shouldAllowSingletonInitialization()) {
                ReentrantLock reentrantLock = Braze.brazeClassLock;
                reentrantLock.lock();
                try {
                    Companion companion = Braze.INSTANCE;
                    if (companion.shouldAllowSingletonInitialization()) {
                        if (companion.getStaticExternalIEventMessenger$android_sdk_base_release() == null) {
                            companion.setStaticExternalIEventMessenger$android_sdk_base_release(new com.braze.events.d(new j1(context), new q0(context), false));
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) companion, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: we.s4
                                public final Object invoke() {
                                    return Braze.Companion.getInstance$lambda$8$lambda$7();
                                }
                            }, 6, (Object) null);
                        }
                        Braze braze = new Braze(context);
                        braze.isInstanceStopped = false;
                        Braze.instance = braze;
                        reentrantLock.unlock();
                        return braze;
                    }
                    Unit unit = Unit.INSTANCE;
                    reentrantLock.unlock();
                } catch (Throwable th2) {
                    reentrantLock.unlock();
                    throw th2;
                }
            }
            Braze braze2 = Braze.instance;
            Intrinsics.checkNotNull(braze2, "null cannot be cast to non-null type com.braze.Braze");
            return braze2;
        }

        public final boolean getOutboundNetworkRequestsOffline() {
            return Braze.areOutboundNetworkRequestsOffline;
        }

        public final j1 getSdkEnablementProvider$android_sdk_base_release() {
            return Braze.sdkEnablementProvider;
        }

        public final e getStaticExternalIEventMessenger$android_sdk_base_release() {
            return Braze.staticExternalIEventMessenger;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final boolean isDelayedInitializationEnabled() throws NoWhenBranchMatchedException {
            q0 delayedInitializationProvider$android_sdk_base_release = getDelayedInitializationProvider$android_sdk_base_release();
            if (delayedInitializationProvider$android_sdk_base_release == null) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: we.j5
                    public final Object invoke() {
                        return Braze.Companion._get_isDelayedInitializationEnabled_$lambda$5();
                    }
                }, 7, (Object) null);
                return false;
            }
            boolean z = delayedInitializationProvider$android_sdk_base_release.a.getBoolean("delayed_initialization_enabled", false);
            if (z) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: we.k5
                    public final Object invoke() {
                        return Braze.Companion._get_isDelayedInitializationEnabled_$lambda$6();
                    }
                }, 6, (Object) null);
            }
            return z;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final boolean isDisabled() throws NoWhenBranchMatchedException {
            j1 sdkEnablementProvider$android_sdk_base_release = getSdkEnablementProvider$android_sdk_base_release();
            if (sdkEnablementProvider$android_sdk_base_release == null) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: we.v4
                    public final Object invoke() {
                        return Braze.Companion._get_isDisabled_$lambda$2();
                    }
                }, 7, (Object) null);
                return false;
            }
            Braze braze = Braze.instance;
            if (braze != null && Intrinsics.areEqual(Boolean.FALSE, braze.getIsApiKeyPresent())) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: we.w4
                    public final Object invoke() {
                        return Braze.Companion._get_isDisabled_$lambda$3();
                    }
                }, 6, (Object) null);
                return true;
            }
            boolean zA = sdkEnablementProvider$android_sdk_base_release.a();
            if (zA) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: we.x4
                    public final Object invoke() {
                        return Braze.Companion._get_isDisabled_$lambda$4();
                    }
                }, 6, (Object) null);
            }
            return zA;
        }

        public final boolean isSdkDisabledOrDelayed() {
            return isDisabled() || isDelayedInitializationEnabled();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void requestTriggersIfInAppMessageTestPush$android_sdk_base_release(Intent intent, com.braze.managers.h0 brazeManager) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(intent, "intent");
            Intrinsics.checkNotNullParameter(brazeManager, "brazeManager");
            String stringExtra = intent.getStringExtra("ab_push_fetch_test_triggers_key");
            if (stringExtra == null || !Intrinsics.areEqual(stringExtra, "true")) {
                return;
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: we.c5
                public final Object invoke() {
                    return Braze.Companion.requestTriggersIfInAppMessageTestPush$lambda$49();
                }
            }, 6, (Object) null);
            com.braze.models.outgoing.j jVar = new com.braze.models.outgoing.j();
            jVar.b = Boolean.TRUE;
            ((com.braze.managers.q) brazeManager).a(jVar);
        }

        public final void setConfiguredCustomEndpoint$android_sdk_base_release(final String configuredCustomEndpoint) {
            ReentrantLock reentrantLock = Braze.endpointProviderLock;
            reentrantLock.lock();
            try {
                Braze.INSTANCE.setEndpointProvider(new IBrazeEndpointProvider() { // from class: we.y4
                    @Override // com.braze.IBrazeEndpointProvider
                    public final Uri getApiEndpoint(Uri uri) {
                        return Braze.Companion.setConfiguredCustomEndpoint$lambda$45$lambda$44(configuredCustomEndpoint, uri);
                    }
                });
                Unit unit = Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        }

        public final void setDelayedInitializationProvider$android_sdk_base_release(q0 q0Var) {
            Braze.delayedInitializationProvider = q0Var;
        }

        @JvmStatic
        public final void setEndpointProvider(IBrazeEndpointProvider endpointProvider) {
            ReentrantLock reentrantLock = Braze.endpointProviderLock;
            reentrantLock.lock();
            try {
                Braze.endpointProvider = endpointProvider;
                Unit unit = Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void setOutboundNetworkRequestsOffline(final boolean z) throws NoWhenBranchMatchedException {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: we.z4
                public final Object invoke() {
                    return Braze.Companion._set_outboundNetworkRequestsOffline_$lambda$0(z);
                }
            }, 6, (Object) null);
            ReentrantLock reentrantLock = Braze.brazeClassLock;
            reentrantLock.lock();
            try {
                Braze.areOutboundNetworkRequestsOffline = z;
                Braze braze = Braze.instance;
                if (braze != null) {
                    braze.setSyncPolicyOfflineStatus(z);
                    Unit unit = Unit.INSTANCE;
                }
            } finally {
                reentrantLock.unlock();
            }
        }

        public final void setSdkEnablementProvider$android_sdk_base_release(j1 j1Var) {
            Braze.sdkEnablementProvider = j1Var;
        }

        public final void setStaticExternalIEventMessenger$android_sdk_base_release(e eVar) {
            Braze.staticExternalIEventMessenger = eVar;
        }

        private Companion() {
        }

        public final q0 getDelayedInitializationProvider$android_sdk_base_release(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            q0 delayedInitializationProvider$android_sdk_base_release = getDelayedInitializationProvider$android_sdk_base_release();
            if (delayedInitializationProvider$android_sdk_base_release != null) {
                return delayedInitializationProvider$android_sdk_base_release;
            }
            q0 q0Var = new q0(context);
            setDelayedInitializationProvider$android_sdk_base_release(q0Var);
            return q0Var;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0060  */
    public Braze(final Context context) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.imageLoader = new DefaultBrazeImageLoader(applicationContext);
        final long jNanoTime = System.nanoTime();
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: we.h1
            public final Object invoke() {
                return Braze._init_$lambda$0();
            }
        }, 7, (Object) null);
        this.applicationContext = context.getApplicationContext();
        final String str = Build.MODEL;
        if (str != null) {
            Set<String> set = KNOWN_APP_CRAWLER_DEVICE_MODELS;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (set.contains(lowerCase)) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: we.s1
                    public final Object invoke() {
                        return Braze.n(str);
                    }
                }, 6, (Object) null);
                INSTANCE.enableMockNetworkRequestsAndDropEventsMode();
            }
        }
        e eVar = staticExternalIEventMessenger;
        this.externalIEventMessenger = eVar == null ? new com.braze.events.d(new j1(this.applicationContext), new q0(this.applicationContext), false) : eVar;
        run$android_sdk_base_release(new Function0() { // from class: we.d2
            public final Object invoke() {
                return Braze._init_$lambda$3();
            }
        }, false, false, false, new Function0() { // from class: we.o2
            public final Object invoke() {
                return Braze._init_$lambda$27(this.a, context);
            }
        });
        final long jNanoTime2 = System.nanoTime();
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: we.z2
            public final Object invoke() {
                return Braze._init_$lambda$28(jNanoTime2, jNanoTime);
            }
        }, 7, (Object) null);
    }

    public static String A() {
        return "Failed to setup pre SDK tasks";
    }

    public static String K0() {
        return "Starting up a new user dependency manager";
    }

    public static String N() {
        return "***************************************************************************************";
    }

    public static String Q() {
        return "**                             instead of an SDK endpoint                            **";
    }

    public static String Q1() {
        return "Firebase Cloud Messaging requirements not met. Braze will not register for Firebase Cloud Messaging.";
    }

    public static String T() {
        return "***************************************************************************************";
    }

    public static String X() {
        return "Amazon Device Messaging found. Setting up Amazon Device Messaging";
    }

    public static String X0() {
        return "**                                                                                   **";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_cachedContentCardsUpdatedEvent_$lambda$37() {
        return "Failed to retrieve the cached ContentCardsUpdatedEvent.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _get_currentUser_$lambda$30() {
        return "Failed to retrieve the current user.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$0() {
        return "Braze SDK Initializing";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit _init_$lambda$27(Braze braze, Context context) throws NoWhenBranchMatchedException {
        Braze braze2;
        com.braze.configuration.e eVar;
        Braze braze3;
        braze.applyPendingRuntimeConfiguration$android_sdk_base_release();
        braze.setConfigurationProvider$android_sdk_base_release(new BrazeConfigurationProvider(braze.applicationContext));
        Companion companion = INSTANCE;
        String configuredApiKey = companion.getConfiguredApiKey(braze.getConfigurationProvider$android_sdk_base_release());
        braze.isApiKeyPresent = Boolean.valueOf(!(configuredApiKey == null || StringsKt.isBlank(configuredApiKey)));
        q0 delayedInitializationProvider$android_sdk_base_release = companion.getDelayedInitializationProvider$android_sdk_base_release(braze.applicationContext);
        BrazeConfigurationProvider configurationProvider$android_sdk_base_release = braze.getConfigurationProvider$android_sdk_base_release();
        delayedInitializationProvider$android_sdk_base_release.getClass();
        Intrinsics.checkNotNullParameter(configurationProvider$android_sdk_base_release, "configurationProvider");
        if (!delayedInitializationProvider$android_sdk_base_release.a.getBoolean("was_set_during_runtime", false) && configurationProvider$android_sdk_base_release.isDelayedInitializationEnabled()) {
            delayedInitializationProvider$android_sdk_base_release.b(true);
        }
        if (!delayedInitializationProvider$android_sdk_base_release.a.getBoolean("was_set_during_runtime", false)) {
            delayedInitializationProvider$android_sdk_base_release.c(configurationProvider$android_sdk_base_release.getDelayedInitializationAnalyticsBehavior());
        }
        BrazeLogger.setInitialLogLevelFromConfiguration(braze.getConfigurationProvider$android_sdk_base_release().getLoggerInitialLogLevel());
        BrazeLogger.checkForSystemLogLevelProperty$default(false, 1, null);
        if (companion.getSdkEnablementProvider(context).a() || companion.isDelayedInitializationEnabled()) {
            companion.setOutboundNetworkRequestsOffline(true);
        }
        String str = braze.getConfigurationProvider$android_sdk_base_release().getBrazeApiKey().a;
        braze.setPushDeliveryManager$android_sdk_base_release(new com.braze.managers.q0(braze.applicationContext, str));
        braze.setDeviceIdProvider$android_sdk_base_release(new com.braze.managers.x(braze.applicationContext, str));
        braze.offlineUserStorageProvider = new com.braze.configuration.e(braze.applicationContext);
        braze.setRegistrationDataProvider$android_sdk_base_release(new u0(braze.applicationContext, braze.getConfigurationProvider$android_sdk_base_release()));
        String customEndpoint = braze.getConfigurationProvider$android_sdk_base_release().getCustomEndpoint();
        if (customEndpoint != null && !StringsKt.isBlank(customEndpoint)) {
            if (ValidationUtils.isInvalidCustomEndpoint$android_sdk_base_release(braze.getConfigurationProvider$android_sdk_base_release().getCustomEndpoint())) {
                BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
                BrazeLogger.Priority priority = BrazeLogger.Priority.W;
                BrazeLogger.brazelog$default(brazeLogger, (Object) braze, priority, (Throwable) null, false, new Function0() { // from class: we.s2
                    public final Object invoke() {
                        return Braze.T();
                    }
                }, 6, (Object) null);
                BrazeLogger.brazelog$default(brazeLogger, (Object) braze, priority, (Throwable) null, false, new Function0() { // from class: we.e3
                    public final Object invoke() {
                        return Braze.c1();
                    }
                }, 6, (Object) null);
                BrazeLogger.brazelog$default(brazeLogger, (Object) braze, priority, (Throwable) null, false, new Function0() { // from class: we.h3
                    public final Object invoke() {
                        return Braze.r1();
                    }
                }, 6, (Object) null);
                BrazeLogger.brazelog$default(brazeLogger, (Object) braze, priority, (Throwable) null, false, new Function0() { // from class: we.i3
                    public final Object invoke() {
                        return Braze.X0();
                    }
                }, 6, (Object) null);
                BrazeLogger.brazelog$default(brazeLogger, (Object) braze, priority, (Throwable) null, false, new Function0() { // from class: we.j3
                    public final Object invoke() {
                        return Braze.u();
                    }
                }, 6, (Object) null);
                BrazeLogger.brazelog$default(brazeLogger, (Object) braze, priority, (Throwable) null, false, new Function0() { // from class: we.l3
                    public final Object invoke() {
                        return Braze.Q();
                    }
                }, 6, (Object) null);
                BrazeLogger.brazelog$default(brazeLogger, (Object) braze, priority, (Throwable) null, false, new Function0() { // from class: we.m3
                    public final Object invoke() {
                        return Braze.l0();
                    }
                }, 6, (Object) null);
                BrazeLogger.brazelog$default(brazeLogger, (Object) braze, priority, (Throwable) null, false, new Function0() { // from class: we.n3
                    public final Object invoke() {
                        return Braze.a0();
                    }
                }, 6, (Object) null);
                BrazeLogger.brazelog$default(brazeLogger, (Object) braze, priority, (Throwable) null, false, new Function0() { // from class: we.o3
                    public final Object invoke() {
                        return Braze.g1();
                    }
                }, 6, (Object) null);
                BrazeLogger.brazelog$default(brazeLogger, (Object) braze, priority, (Throwable) null, false, new Function0() { // from class: we.p3
                    public final Object invoke() {
                        return Braze.w();
                    }
                }, 6, (Object) null);
                BrazeLogger.brazelog$default(brazeLogger, (Object) braze, priority, (Throwable) null, false, new Function0() { // from class: we.t2
                    public final Object invoke() {
                        return Braze.N();
                    }
                }, 6, (Object) null);
            }
            companion.setConfiguredCustomEndpoint$android_sdk_base_release(braze.getConfigurationProvider$android_sdk_base_release().getCustomEndpoint());
        }
        try {
            if (braze.getConfigurationProvider$android_sdk_base_release().isFirebaseCloudMessagingRegistrationEnabled()) {
                com.braze.managers.g0 g0Var = new com.braze.managers.g0(context, braze.getRegistrationDataProvider$android_sdk_base_release());
                if (g0Var.a()) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: we.u2
                        public final Object invoke() {
                            return Braze.z();
                        }
                    }, 6, (Object) null);
                    String firebaseCloudMessagingSenderIdKey = braze.getConfigurationProvider$android_sdk_base_release().getFirebaseCloudMessagingSenderIdKey();
                    if (firebaseCloudMessagingSenderIdKey != null) {
                        g0Var.a(firebaseCloudMessagingSenderIdKey);
                    }
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: we.v2
                        public final Object invoke() {
                            return Braze.Q1();
                        }
                    }, 6, (Object) null);
                }
                braze3 = braze;
            } else {
                braze3 = braze;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze3, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: we.w2
                    public final Object invoke() {
                        return Braze.u0();
                    }
                }, 6, (Object) null);
            }
            if (braze3.getConfigurationProvider$android_sdk_base_release().isAdmMessagingRegistrationEnabled()) {
                a aVar = com.braze.managers.b.c;
                Context context2 = braze3.applicationContext;
                Intrinsics.checkNotNullParameter(context2, "context");
                if (aVar.a() && aVar.a(context2)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze3, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: we.x2
                        public final Object invoke() {
                            return Braze.X();
                        }
                    }, 6, (Object) null);
                    new com.braze.managers.b(braze3.applicationContext, braze3.getRegistrationDataProvider$android_sdk_base_release()).a();
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze3, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: we.y2
                        public final Object invoke() {
                            return Braze.x();
                        }
                    }, 6, (Object) null);
                }
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: we.a3
                    public final Object invoke() {
                        return Braze.u1();
                    }
                }, 6, (Object) null);
            }
            braze.verifyProperSdkSetup();
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: we.b3
                public final Object invoke() {
                    return Braze.A();
                }
            }, 4, (Object) null);
        }
        BrazeLogger brazeLogger2 = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority2 = BrazeLogger.Priority.V;
        BrazeLogger.brazelog$default(brazeLogger2, (Object) braze, priority2, (Throwable) null, false, new Function0() { // from class: we.c3
            public final Object invoke() {
                return Braze.K0();
            }
        }, 6, (Object) null);
        try {
            Context context3 = braze.applicationContext;
            com.braze.configuration.e eVar2 = braze.offlineUserStorageProvider;
            if (eVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("offlineUserStorageProvider");
                eVar = null;
            } else {
                eVar = eVar2;
            }
            braze.setUserSpecificMemberVariablesAndStartDispatch(new e1(context3, eVar, braze.getConfigurationProvider$android_sdk_base_release(), braze.externalIEventMessenger, braze.getDeviceIdProvider$android_sdk_base_release(), braze.getRegistrationDataProvider$android_sdk_base_release(), braze.getPushDeliveryManager$android_sdk_base_release(), shouldMockNetworkRequestsAndDropEvents, areOutboundNetworkRequestsOffline, braze.getDeviceDataProvider(), shouldRequestFrameworkListenToNetworkUpdates));
            BrazeLogger.brazelog$default(brazeLogger2, (Object) braze, priority2, (Throwable) null, false, new Function0() { // from class: we.d3
                public final Object invoke() {
                    return Braze.l1();
                }
            }, 6, (Object) null);
            braze2 = braze;
        } catch (Exception e2) {
            braze2 = braze;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze2, BrazeLogger.Priority.E, (Throwable) e2, false, new Function0() { // from class: we.f3
                public final Object invoke() {
                    return Braze.y1();
                }
            }, 4, (Object) null);
            braze2.publishError(e2);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze2, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: we.g3
            public final Object invoke() {
                return Braze.v();
            }
        }, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$28(long j, long j2) {
        long j3 = j - j2;
        return "Braze SDK loaded in " + TimeUnit.MILLISECONDS.convert(j3, TimeUnit.NANOSECONDS) + " ms / " + j3 + " nanos";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$3() {
        return "Failed to perform initial Braze singleton setup.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _set_registeredPushToken_$lambda$32(String str) {
        return "Failed to set the push token " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit _set_registeredPushToken_$lambda$36(Braze braze, final String str) throws NoWhenBranchMatchedException {
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority = BrazeLogger.Priority.I;
        BrazeLogger.brazelog$default(brazeLogger, (Object) braze, priority, (Throwable) null, false, new Function0() { // from class: we.q0
            public final Object invoke() {
                return Braze._set_registeredPushToken_$lambda$36$lambda$33(str);
            }
        }, 6, (Object) null);
        if (str == null || StringsKt.isBlank(str)) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) braze, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: we.t0
                public final Object invoke() {
                    return Braze._set_registeredPushToken_$lambda$36$lambda$34();
                }
            }, 6, (Object) null);
            return Unit.INSTANCE;
        }
        if (Intrinsics.areEqual(((u0) braze.getRegistrationDataProvider$android_sdk_base_release()).b(), str)) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) braze, priority, (Throwable) null, false, new Function0() { // from class: we.r0
                public final Object invoke() {
                    return Braze._set_registeredPushToken_$lambda$36$lambda$35(str);
                }
            }, 6, (Object) null);
            return Unit.INSTANCE;
        }
        ((u0) braze.getRegistrationDataProvider$android_sdk_base_release()).a(str);
        s0 s0Var = ((e1) braze.getUdm$android_sdk_base_release()).l;
        if (s0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceCache");
            s0Var = null;
        }
        s0Var.e();
        braze.requestImmediateDataFlush();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _set_registeredPushToken_$lambda$36$lambda$33(String str) {
        return "Push token registered: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _set_registeredPushToken_$lambda$36$lambda$34() {
        return "Push token must not be null or blank. Not registering for push with Braze.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _set_registeredPushToken_$lambda$36$lambda$35(String str) {
        return "Push token " + str + " is the same as the previous token. Not calling sendFullDeviceObjectOnNextExport or requesting data flush";
    }

    public static String a0() {
        return "**                                        See                                        **";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String addSerializedCardJsonToStorage$lambda$168(String str, String str2) {
        return "Failed to update ContentCard storage provider with single card update. User id: " + str + " Serialized json: " + str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit addSerializedCardJsonToStorage$lambda$170(final String str, Braze braze, final String str2) throws NoWhenBranchMatchedException {
        if (StringsKt.isBlank(str)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: we.u0
                public final Object invoke() {
                    return Braze.addSerializedCardJsonToStorage$lambda$170$lambda$169(str2, str);
                }
            }, 6, (Object) null);
            return Unit.INSTANCE;
        }
        ((e1) braze.getUdm$android_sdk_base_release()).C.a(new com.braze.models.response.c(str), str2);
        ((com.braze.events.d) braze.externalIEventMessenger).b(((e1) braze.getUdm$android_sdk_base_release()).C.a(true), ContentCardsUpdatedEvent.class);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String addSerializedCardJsonToStorage$lambda$170$lambda$169(String str, String str2) {
        return "Cannot add null or blank card json to storage. Returning. User id: " + str + " Serialized json: " + str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String addSingleSynchronousSubscription$lambda$124(Class cls) {
        return "Failed to add synchronous subscriber for class: " + cls;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String applyPendingRuntimeConfiguration$lambda$187$lambda$184() {
        return "Applying any pending runtime configuration values";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String applyPendingRuntimeConfiguration$lambda$187$lambda$185() {
        return "Clearing config values";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String applyPendingRuntimeConfiguration$lambda$187$lambda$186(BrazeConfig brazeConfig) {
        return "Setting pending config object: " + brazeConfig;
    }

    public static String c1() {
        return "**                                                                                   **";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String changeUser$lambda$129(String str) {
        return "Failed to set external id to: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit changeUser$lambda$136(final String str, Braze braze, final String str2) throws NoWhenBranchMatchedException {
        com.braze.configuration.e eVar;
        if (str == null || str.length() == 0) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: we.z1
                public final Object invoke() {
                    return Braze.changeUser$lambda$136$lambda$130();
                }
            }, 6, (Object) null);
            return Unit.INSTANCE;
        }
        if (StringUtils.getByteSize(str) > 997) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: we.u1
                public final Object invoke() {
                    return Braze.changeUser$lambda$136$lambda$131(str);
                }
            }, 6, (Object) null);
            return Unit.INSTANCE;
        }
        BrazeUser brazeUser = braze.brazeUser;
        if (brazeUser == null) {
            Intrinsics.throwUninitializedPropertyAccessException("brazeUser");
            brazeUser = null;
        }
        final String userId = brazeUser.getUserId();
        if (Intrinsics.areEqual(userId, str)) {
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeLogger.brazelog$default(brazeLogger, (Object) braze, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: we.v1
                public final Object invoke() {
                    return Braze.changeUser$lambda$136$lambda$132(str);
                }
            }, 6, (Object) null);
            if (str2 != null && !StringsKt.isBlank(str2)) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) braze, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: we.w1
                    public final Object invoke() {
                        return Braze.changeUser$lambda$136$lambda$133(str2);
                    }
                }, 7, (Object) null);
                ((e1) braze.getUdm$android_sdk_base_release()).u.b(str2);
            }
        } else {
            BrazeLogger brazeLogger2 = BrazeLogger.INSTANCE;
            BrazeLogger.brazelog$default(brazeLogger2, (Object) braze, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: we.x1
                public final Object invoke() {
                    return Braze.changeUser$lambda$136$lambda$134(userId, str);
                }
            }, 6, (Object) null);
            com.braze.events.d dVar = ((e1) braze.getUdm$android_sdk_base_release()).m;
            ReentrantLock reentrantLock = dVar.h;
            reentrantLock.lock();
            try {
                reentrantLock.unlock();
                t0 t0Var = ((e1) braze.getUdm$android_sdk_base_release()).t;
                t0Var.b.clearData(DataStoreKey.PUSH_MAX_CAMPAIGNS);
                t0Var.b.clearData(DataStoreKey.PUSH_MAX_LAST_UPDATE);
                ((e1) braze.getUdm$android_sdk_base_release()).x.d();
                ((e1) braze.getUdm$android_sdk_base_release()).o.a();
                com.braze.configuration.e eVar2 = braze.offlineUserStorageProvider;
                if (eVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("offlineUserStorageProvider");
                    eVar2 = null;
                }
                eVar2.b(str);
                com.braze.managers.m0 udm$android_sdk_base_release = braze.getUdm$android_sdk_base_release();
                Context context = braze.applicationContext;
                com.braze.configuration.e eVar3 = braze.offlineUserStorageProvider;
                if (eVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("offlineUserStorageProvider");
                    eVar = null;
                } else {
                    eVar = eVar3;
                }
                braze.setUserSpecificMemberVariablesAndStartDispatch(new e1(context, eVar, braze.getConfigurationProvider$android_sdk_base_release(), braze.externalIEventMessenger, braze.getDeviceIdProvider$android_sdk_base_release(), braze.getRegistrationDataProvider$android_sdk_base_release(), braze.getPushDeliveryManager$android_sdk_base_release(), shouldMockNetworkRequestsAndDropEvents, areOutboundNetworkRequestsOffline, braze.getDeviceDataProvider(), shouldRequestFrameworkListenToNetworkUpdates));
                if (str2 != null && !StringsKt.isBlank(str2)) {
                    BrazeLogger.brazelog$default(brazeLogger2, (Object) braze, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: we.y1
                        public final Object invoke() {
                            return Braze.changeUser$lambda$136$lambda$135(str2);
                        }
                    }, 7, (Object) null);
                    ((e1) braze.getUdm$android_sdk_base_release()).u.b(str2);
                }
                ((e1) braze.getUdm$android_sdk_base_release()).d().j();
                ((e1) braze.getUdm$android_sdk_base_release()).x.l();
                e1 e1Var = (e1) udm$android_sdk_base_release;
                e1Var.getClass();
                kotlinx.coroutines.i.d(BrazeCoroutineScope.INSTANCE, (CoroutineContext) null, (r0) null, new d1(e1Var, null), 3, (Object) null);
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String changeUser$lambda$136$lambda$130() {
        return "userId passed to changeUser was null or empty. The current user will remain the active user.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String changeUser$lambda$136$lambda$131(String str) {
        return "Rejected user id with byte length longer than 997. Not changing user. Input user id: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String changeUser$lambda$136$lambda$132(String str) {
        return "Received request to change current user " + str + " to the same user id. Not changing user.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String changeUser$lambda$136$lambda$133(String str) {
        return "Set sdk auth signature on changeUser call: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String changeUser$lambda$136$lambda$134(String str, String str2) {
        return "Changing current user '" + str + "' to new user '" + str2 + ".'";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String changeUser$lambda$136$lambda$135(String str) {
        return "Set sdk auth signature on changeUser call: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String closeSession$lambda$41() {
        return "Failed to close session.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit closeSession$lambda$43(Activity activity, Braze braze) throws NoWhenBranchMatchedException {
        if (activity == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: we.f2
                public final Object invoke() {
                    return Braze.closeSession$lambda$43$lambda$42();
                }
            }, 6, (Object) null);
            return Unit.INSTANCE;
        }
        ((e1) braze.getUdm$android_sdk_base_release()).x.a(activity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String closeSession$lambda$43$lambda$42() {
        return "Cannot close session with null activity.";
    }

    @JvmStatic
    public static final boolean configure(Context context, BrazeConfig brazeConfig) {
        return INSTANCE.configure(context, brazeConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String deleteRegisteredGeofenceCache$lambda$182() {
        return "Failed to delete registered geofence cache.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteRegisteredGeofenceCache$lambda$183(Braze braze) {
        GeofenceDataStoreProvider geofenceDataStoreProvider = ((e1) braze.getUdm$android_sdk_base_release()).y.getGeofenceDataStoreProvider();
        IBrazeGeofenceApi iBrazeGeofenceApi = new com.braze.location.a(geofenceDataStoreProvider).b;
        if (iBrazeGeofenceApi != null) {
            iBrazeGeofenceApi.deleteRegisteredGeofenceCache(geofenceDataStoreProvider);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String deserializeContentCard$lambda$144() {
        return "Cannot deserialize null content card json string. Returning null.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String deserializeContentCard$lambda$145(String str) {
        return "Failed to deserialize content card json string. Payload: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String deserializeContentCard$lambda$146(JSONObject jSONObject) {
        return "Failed to deserialize content card json. Payload: " + jSONObject;
    }

    public static String g1() {
        return "**  https://www.braze.com/docs/user_guide/administrative/access_braze/sdk_endpoints  **";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getCachedContentCards$lambda$142() {
        return "The ContentCardsUpdatedEvent was null. Returning null for the list of cached cards.";
    }

    private final ContentCardsUpdatedEvent getCachedContentCardsUpdatedEvent() {
        return (ContentCardsUpdatedEvent) runForResult$android_sdk_base_release$default(this, null, new Function0() { // from class: we.j4
            public final Object invoke() {
                return Braze._get_cachedContentCardsUpdatedEvent_$lambda$37();
            }
        }, false, false, false, new b(this, null), 28, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getConfigurationProviderSafe$lambda$215() {
        return "ConfigurationProvider has not been initialized. Constructing a new one.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getContentCardUnviewedCount$lambda$140() {
        return "The ContentCardsUpdatedEvent was null. Returning the default value for the unviewed card count.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getCurrentUser$lambda$137() {
        return "Failed to retrieve the current user.";
    }

    private final com.braze.managers.i0 getDeviceDataProvider() {
        com.braze.managers.i0 wVar = deviceDataProvider;
        if (wVar == null) {
            wVar = new w(this.applicationContext, getConfigurationProvider$android_sdk_base_release());
        }
        deviceDataProvider = wVar;
        return wVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getFeatureFlag$lambda$81(String str) {
        return "Failed to get feature flag " + str;
    }

    @JvmStatic
    public static final Braze getInstance(Context context) {
        return INSTANCE.getInstance(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String handleInAppMessageTestPush$lambda$178() {
        return "Error handling test in-app message push";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit handleInAppMessageTestPush$lambda$179(Intent intent, Braze braze) throws NoWhenBranchMatchedException {
        INSTANCE.requestTriggersIfInAppMessageTestPush$android_sdk_base_release(intent, ((e1) braze.getUdm$android_sdk_base_release()).x);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String handleInternalBannerRefresh$lambda$180() {
        return "Error handling banner push refresh";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleInternalBannerRefresh$lambda$181(Braze braze) {
        ((e1) braze.getUdm$android_sdk_base_release()).B.a();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final boolean isEphemeralEventKey(final String key) throws NoWhenBranchMatchedException {
        if (!getConfigurationProvider$android_sdk_base_release().isEphemeralEventsEnabled()) {
            return false;
        }
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority = BrazeLogger.Priority.V;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Function0() { // from class: we.e0
            public final Object invoke() {
                return Braze.isEphemeralEventKey$lambda$209();
            }
        }, 6, (Object) null);
        final Set<String> ephemeralEventKeys = getConfigurationProvider$android_sdk_base_release().getEphemeralEventKeys();
        final boolean zContains = ephemeralEventKeys.contains(key);
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Function0() { // from class: we.f0
            public final Object invoke() {
                return Braze.isEphemeralEventKey$lambda$210(key, ephemeralEventKeys, zContains);
            }
        }, 6, (Object) null);
        return zContains;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String isEphemeralEventKey$lambda$209() {
        return "Ephemeral events enabled";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String isEphemeralEventKey$lambda$210(String str, Set set, boolean z) {
        return "Checking event key [" + str + "] against ephemeral event list " + set + " and got match?: " + z;
    }

    public static String l0() {
        return "**                Replace \"rest\" with \"sdk\" in your configuration                    **";
    }

    public static String l1() {
        return "Finished UserDependencyManager creation.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logBannerImpression$lambda$95(String str) {
        return "Failed to log a Banner impression for " + str + ".";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logCustomEvent$lambda$44(String str) {
        return "Failed to log custom event: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit logCustomEvent$lambda$50(Braze braze, final String str, BrazeProperties brazeProperties, final BrazeProperties brazeProperties2) throws NoWhenBranchMatchedException {
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority = BrazeLogger.Priority.V;
        BrazeLogger.brazelog$default(brazeLogger, (Object) braze, priority, (Throwable) null, false, new Function0() { // from class: we.p4
            public final Object invoke() {
                return Braze.logCustomEvent$lambda$50$lambda$45(str, brazeProperties2);
            }
        }, 6, (Object) null);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = str;
        if (!ValidationUtils.isValidLogCustomEventInput(str, ((e1) braze.getUdm$android_sdk_base_release()).n)) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) braze, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: we.q4
                public final Object invoke() {
                    return Braze.logCustomEvent$lambda$50$lambda$46(objectRef);
                }
            }, 6, (Object) null);
            return Unit.INSTANCE;
        }
        if (brazeProperties != null && brazeProperties.isInvalid()) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) braze, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: we.b
                public final Object invoke() {
                    return Braze.logCustomEvent$lambda$50$lambda$47(objectRef);
                }
            }, 6, (Object) null);
            return Unit.INSTANCE;
        }
        String strEnsureBrazeFieldLength = ValidationUtils.ensureBrazeFieldLength((String) objectRef.element);
        objectRef.element = strEnsureBrazeFieldLength;
        k kVarA = com.braze.models.outgoing.event.b.g.a(strEnsureBrazeFieldLength, brazeProperties);
        if (kVarA == null) {
            return Unit.INSTANCE;
        }
        BrazeLogger.brazelog$default(brazeLogger, (Object) braze, priority, (Throwable) null, false, new Function0() { // from class: we.c
            public final Object invoke() {
                return Braze.logCustomEvent$lambda$50$lambda$48(str, brazeProperties2);
            }
        }, 6, (Object) null);
        if (braze.isEphemeralEventKey((String) objectRef.element) ? ((e1) braze.getUdm$android_sdk_base_release()).n.F() : ((e1) braze.getUdm$android_sdk_base_release()).x.a(kVarA)) {
            ((e1) braze.getUdm$android_sdk_base_release()).F.a((com.braze.triggers.events.i) new com.braze.triggers.events.a((String) objectRef.element, brazeProperties, kVarA));
        } else {
            BrazeLogger.brazelog$default(brazeLogger, (Object) braze, priority, (Throwable) null, false, new Function0() { // from class: we.d
                public final Object invoke() {
                    return Braze.logCustomEvent$lambda$50$lambda$49(objectRef);
                }
            }, 6, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logCustomEvent$lambda$50$lambda$45(String str, BrazeProperties brazeProperties) {
        return "Called logCustomEvent for custom event " + str + " and properties " + brazeProperties;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logCustomEvent$lambda$50$lambda$46(Ref.ObjectRef objectRef) {
        return "Logged custom event with name " + objectRef.element + " was invalid. Not logging custom event to Braze.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logCustomEvent$lambda$50$lambda$47(Ref.ObjectRef objectRef) {
        return "Custom event with name " + objectRef.element + " logged with invalid properties. Not logging custom event to Braze.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logCustomEvent$lambda$50$lambda$48(String str, BrazeProperties brazeProperties) {
        return "Logging custom event " + str + " and properties " + brazeProperties;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logCustomEvent$lambda$50$lambda$49(Ref.ObjectRef objectRef) {
        return "Not passing event with name " + objectRef.element + " to trigger manager";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logPurchase$lambda$51(String str) {
        return "Failed to log purchase event of: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit logPurchase$lambda$54(String str, String str2, BigDecimal bigDecimal, int i, Braze braze, BrazeProperties brazeProperties) throws NoWhenBranchMatchedException {
        if (!ValidationUtils.isValidLogPurchaseInput(str, str2, bigDecimal, i, ((e1) braze.getUdm$android_sdk_base_release()).n)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: we.w0
                public final Object invoke() {
                    return Braze.logPurchase$lambda$54$lambda$52();
                }
            }, 6, (Object) null);
            return Unit.INSTANCE;
        }
        if (brazeProperties != null && brazeProperties.isInvalid()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: we.x0
                public final Object invoke() {
                    return Braze.logPurchase$lambda$54$lambda$53();
                }
            }, 6, (Object) null);
            return Unit.INSTANCE;
        }
        String strEnsureBrazeFieldLength = ValidationUtils.ensureBrazeFieldLength(str);
        com.braze.models.outgoing.event.a aVar = com.braze.models.outgoing.event.b.g;
        Intrinsics.checkNotNull(str2);
        Intrinsics.checkNotNull(bigDecimal);
        k kVarA = aVar.a(strEnsureBrazeFieldLength, str2, bigDecimal, i, brazeProperties);
        if (kVarA == null) {
            return Unit.INSTANCE;
        }
        if (((e1) braze.getUdm$android_sdk_base_release()).x.a(kVarA)) {
            ((e1) braze.getUdm$android_sdk_base_release()).F.a((com.braze.triggers.events.i) new f(strEnsureBrazeFieldLength, brazeProperties, kVarA));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logPurchase$lambda$54$lambda$52() {
        return "Log purchase input was invalid. Not logging in-app purchase to Braze.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logPurchase$lambda$54$lambda$53() {
        return "Purchase logged with invalid properties. Not logging custom event to Braze.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logPushDelivery$lambda$192(String str) {
        return "Error logging Push Delivery " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit logPushDelivery$lambda$193(Braze braze, String str, long j) throws NoWhenBranchMatchedException {
        ((e1) braze.getUdm$android_sdk_base_release()).x.a(str);
        braze.schedulePushDelivery$android_sdk_base_release(j);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logPushMaxCampaign$lambda$198() {
        return "Failed to log push max campaign";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit logPushMaxCampaign$lambda$199(Braze braze, String str) {
        ((e1) braze.getUdm$android_sdk_base_release()).x.c(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logPushNotificationActionClicked$lambda$63() {
        return "Failed to log push notification action clicked.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit logPushNotificationActionClicked$lambda$67(String str, Braze braze, String str2, String str3) throws JSONException, NoWhenBranchMatchedException {
        if (str == null || StringsKt.isBlank(str)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: we.d0
                public final Object invoke() {
                    return Braze.logPushNotificationActionClicked$lambda$67$lambda$64();
                }
            }, 6, (Object) null);
            return Unit.INSTANCE;
        }
        if (str2 == null || StringsKt.isBlank(str2)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: we.c0
                public final Object invoke() {
                    return Braze.logPushNotificationActionClicked$lambda$67$lambda$65();
                }
            }, 6, (Object) null);
            return Unit.INSTANCE;
        }
        if (str3 == null || StringsKt.isBlank(str3)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: we.b0
                public final Object invoke() {
                    return Braze.logPushNotificationActionClicked$lambda$67$lambda$66();
                }
            }, 6, (Object) null);
            return Unit.INSTANCE;
        }
        int i = com.braze.models.outgoing.event.push.a.j;
        Intrinsics.checkNotNullParameter(str, "campaignId");
        Intrinsics.checkNotNullParameter(str2, "actionId");
        Intrinsics.checkNotNullParameter(str3, "actionType");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cid", str);
        jSONObject.put("a", str2);
        com.braze.enums.b bVar = com.braze.enums.c.b;
        com.braze.models.outgoing.event.push.a aVar = new com.braze.models.outgoing.event.push.a(jSONObject, str3);
        Companion companion = INSTANCE;
        if (companion.isDelayedInitializationEnabled()) {
            companion.getDelayedInitializationProvider$android_sdk_base_release(braze.applicationContext).a(aVar);
            return Unit.INSTANCE;
        }
        ((e1) braze.getUdm$android_sdk_base_release()).x.a(aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logPushNotificationActionClicked$lambda$67$lambda$64() {
        return "No campaign Id associated with this notification (this is expected for test sends). Not logging push notification action clicked.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logPushNotificationActionClicked$lambda$67$lambda$65() {
        return "Action ID cannot be null or blank.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logPushNotificationActionClicked$lambda$67$lambda$66() {
        return "Action Type cannot be null or blank.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logPushNotificationOpened$lambda$58(Intent intent) {
        return "Error logging push notification with intent: " + intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit logPushNotificationOpened$lambda$62(Intent intent, Braze braze) throws JSONException, NoWhenBranchMatchedException {
        if (intent == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: we.r
                public final Object invoke() {
                    return Braze.logPushNotificationOpened$lambda$62$lambda$59();
                }
            }, 6, (Object) null);
            return Unit.INSTANCE;
        }
        final String stringExtra = intent.getStringExtra("cid");
        if (stringExtra == null || StringsKt.isBlank(stringExtra)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: we.t
                public final Object invoke() {
                    return Braze.logPushNotificationOpened$lambda$62$lambda$61();
                }
            }, 6, (Object) null);
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: we.s
                public final Object invoke() {
                    return Braze.logPushNotificationOpened$lambda$62$lambda$60(stringExtra);
                }
            }, 6, (Object) null);
            int i = com.braze.models.outgoing.event.push.c.j;
            Intrinsics.checkNotNullParameter(stringExtra, "campaignId");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cid", stringExtra);
            com.braze.enums.b bVar = com.braze.enums.c.b;
            com.braze.models.outgoing.event.push.c cVar = new com.braze.models.outgoing.event.push.c(jSONObject);
            Companion companion = INSTANCE;
            if (companion.isDelayedInitializationEnabled()) {
                companion.getDelayedInitializationProvider$android_sdk_base_release(braze.applicationContext).a(cVar);
                return Unit.INSTANCE;
            }
            ((e1) braze.getUdm$android_sdk_base_release()).x.a(cVar);
        }
        INSTANCE.requestTriggersIfInAppMessageTestPush$android_sdk_base_release(intent, ((e1) braze.getUdm$android_sdk_base_release()).x);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logPushNotificationOpened$lambda$62$lambda$59() {
        return "Cannot logPushNotificationOpened with null intent. Not logging push click.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logPushNotificationOpened$lambda$62$lambda$60(String str) {
        return "Logging push click. Campaign Id: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logPushNotificationOpened$lambda$62$lambda$61() {
        return "No campaign Id associated with this notification (this is expected for test sends). Not logging push click.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logPushStoryPageClicked$lambda$68(String str, String str2) {
        return "Failed to log push story page clicked for pageId: " + str + " campaignId: " + str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit logPushStoryPageClicked$lambda$71(String str, String str2, Braze braze) throws NoWhenBranchMatchedException {
        if (!ValidationUtils.isValidPushStoryClickInput(str, str2)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: we.u
                public final Object invoke() {
                    return Braze.logPushStoryPageClicked$lambda$71$lambda$69();
                }
            }, 6, (Object) null);
            return Unit.INSTANCE;
        }
        com.braze.models.outgoing.event.a aVar = com.braze.models.outgoing.event.b.g;
        Intrinsics.checkNotNull(str);
        Intrinsics.checkNotNull(str2);
        k kVarO = aVar.o(str, str2);
        if (kVarO != null) {
            Companion companion = INSTANCE;
            if (companion.isDelayedInitializationEnabled()) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: we.v
                    public final Object invoke() {
                        return Braze.logPushStoryPageClicked$lambda$71$lambda$70();
                    }
                }, 7, (Object) null);
                companion.getDelayedInitializationProvider$android_sdk_base_release(braze.applicationContext).a(kVarO);
                return Unit.INSTANCE;
            }
            ((e1) braze.getUdm$android_sdk_base_release()).x.a(kVarO);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logPushStoryPageClicked$lambda$71$lambda$69() {
        return "Push story page click input was invalid. Not logging in-app purchase to Braze.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logPushStoryPageClicked$lambda$71$lambda$70() {
        return "Enqueuing push story page click to delayed init provider";
    }

    public static String n(String str) {
        return "Device build model matches a known crawler. Enabling mock network request mode. Device it: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String openSession$lambda$38() {
        return "Failed to open session.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit openSession$lambda$40(Activity activity, Braze braze) throws NoWhenBranchMatchedException {
        if (activity == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: we.p2
                public final Object invoke() {
                    return Braze.openSession$lambda$40$lambda$39();
                }
            }, 6, (Object) null);
            return Unit.INSTANCE;
        }
        ((e1) braze.getUdm$android_sdk_base_release()).x.c(activity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String openSession$lambda$40$lambda$39() {
        return "Cannot open session with null activity.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String performPushDeliveryFlush$lambda$196() {
        return "Failed to flush push delivery events";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit performPushDeliveryFlush$lambda$197(Braze braze) {
        ((e1) braze.getUdm$android_sdk_base_release()).x.a(0L);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void publishError(final Throwable throwable) throws NoWhenBranchMatchedException {
        if (this.udm == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, throwable, false, new Function0() { // from class: we.q2
                public final Object invoke() {
                    return Braze.publishError$lambda$204();
                }
            }, 4, (Object) null);
            return;
        }
        try {
            ((e1) getUdm$android_sdk_base_release()).m.b(throwable, Throwable.class);
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: we.r2
                public final Object invoke() {
                    return Braze.publishError$lambda$205(throwable);
                }
            }, 4, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String publishError$lambda$204() {
        return "User dependency manager is uninitialized. Not publishing error.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String publishError$lambda$205(Throwable th2) {
        return "Failed to log throwable: " + th2;
    }

    public static String r1() {
        return "**                                   !! WARNING !!                                   **";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String reenqueueInAppMessage$lambda$190(InAppMessageEvent inAppMessageEvent) {
        return "Error reenqueueing In-App Message from event " + inAppMessageEvent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reenqueueInAppMessage$lambda$191(Braze braze, InAppMessageEvent inAppMessageEvent) {
        ((e1) braze.getUdm$android_sdk_base_release()).F.b(inAppMessageEvent.getTriggerAction());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String refreshFeatureFlags$lambda$77() {
        return "Failed to refresh feature flags.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit refreshFeatureFlags$lambda$79(Braze braze) throws NoWhenBranchMatchedException {
        if (((e1) braze.getUdm$android_sdk_base_release()).n.G()) {
            ((e1) braze.getUdm$android_sdk_base_release()).A.e();
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: we.p0
                public final Object invoke() {
                    return Braze.refreshFeatureFlags$lambda$79$lambda$78();
                }
            }, 6, (Object) null);
            ((e1) braze.getUdm$android_sdk_base_release()).m.b(new com.braze.events.internal.j(), com.braze.events.internal.j.class);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String refreshFeatureFlags$lambda$79$lambda$78() {
        return "Feature flags not enabled. Not refreshing feature flags.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String removeSingleSubscription$lambda$127$lambda$125(Class cls, IEventSubscriber iEventSubscriber, boolean z) {
        return "Did remove the background " + cls + " " + iEventSubscriber + "? " + z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String removeSingleSubscription$lambda$127$lambda$126(Class cls, IEventSubscriber iEventSubscriber, boolean z) {
        return "Did remove the synchronous " + cls + " " + iEventSubscriber + "? " + z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String removeSingleSubscription$lambda$128(Class cls) {
        return "Failed to remove " + cls.getName() + " subscriber.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestContentCardsRefresh$lambda$72() {
        return "Failed to request Content Cards refresh from Braze servers.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit requestContentCardsRefresh$lambda$74(Braze braze) throws NoWhenBranchMatchedException {
        if (((e1) braze.getUdm$android_sdk_base_release()).n.D()) {
            ((e1) braze.getUdm$android_sdk_base_release()).x.a(((e1) braze.getUdm$android_sdk_base_release()).C.d, ((e1) braze.getUdm$android_sdk_base_release()).C.e, 0);
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: we.a2
                public final Object invoke() {
                    return Braze.requestContentCardsRefresh$lambda$74$lambda$73();
                }
            }, 7, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestContentCardsRefresh$lambda$74$lambda$73() {
        return "Content Cards is not enabled, skipping API call to refresh";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestContentCardsRefreshFromCache$lambda$75() {
        return "Failed to request Content Cards refresh from the cache.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit requestContentCardsRefreshFromCache$lambda$76(Braze braze) throws NoWhenBranchMatchedException {
        ((com.braze.events.d) braze.externalIEventMessenger).b(((e1) braze.getUdm$android_sdk_base_release()).C.a(true), ContentCardsUpdatedEvent.class);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestGeofenceRefresh$lambda$166(boolean z) {
        return "Failed to request geofence refresh with rate limit ignore: " + z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit requestGeofenceRefresh$lambda$167(Braze braze, boolean z) {
        ((e1) braze.getUdm$android_sdk_base_release()).y.requestGeofenceRefresh(z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestGeofencesInitialization$lambda$174() {
        return "Failed to initialize geofences with the geofence manager.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit requestGeofencesInitialization$lambda$175(Braze braze) {
        ((e1) braze.getUdm$android_sdk_base_release()).y.initializeGeofences();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit requestImmediateDataFlush$lambda$100(Braze braze) throws NoWhenBranchMatchedException {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: we.h4
            public final Object invoke() {
                return Braze.requestImmediateDataFlush$lambda$100$lambda$99();
            }
        }, 6, (Object) null);
        com.braze.managers.q qVar = ((e1) braze.getUdm$android_sdk_base_release()).x;
        qVar.getClass();
        qVar.a(new com.braze.models.outgoing.j());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestImmediateDataFlush$lambda$100$lambda$99() {
        return "requestImmediateDataFlush() called";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestImmediateDataFlush$lambda$98() {
        return "Failed to request data flush.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestLocationInitialization$lambda$152() {
        return "Location permissions were granted. Requesting geofence and location initialization.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestSingleLocationUpdate$lambda$176() {
        return "Failed to request single location update";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit requestSingleLocationUpdate$lambda$177(Braze braze) {
        ((e1) braze.getUdm$android_sdk_base_release()).z.g();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String retryInAppMessage$lambda$188(InAppMessageEvent inAppMessageEvent) {
        return "Error retrying In-App Message from event " + inAppMessageEvent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit retryInAppMessage$lambda$189(Braze braze, InAppMessageEvent inAppMessageEvent) {
        ((e1) braze.getUdm$android_sdk_base_release()).F.a(inAppMessageEvent.getTriggerEvent(), inAppMessageEvent.getTriggerAction());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void run$android_sdk_base_release$default(Braze braze, Function0 function0, boolean z, boolean z2, boolean z3, Function0 function1, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            z2 = true;
        }
        if ((i & 8) != 0) {
            z3 = true;
        }
        braze.run$android_sdk_base_release(function0, z, z2, z3, function1);
    }

    public static /* synthetic */ Object runForResult$android_sdk_base_release$default(Braze braze, Object obj, Function0 function0, boolean z, boolean z2, boolean z3, Function2 function2, int i, Object obj2) {
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            z2 = true;
        }
        if ((i & 16) != 0) {
            z3 = true;
        }
        return braze.runForResult$android_sdk_base_release(obj, function0, z, z2, z3, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String schedulePushDelivery$lambda$194() {
        return "Error scheduling push delivery";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit schedulePushDelivery$lambda$195(Braze braze, long j) {
        ((e1) braze.getUdm$android_sdk_base_release()).x.a(j);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setSyncPolicyOfflineStatus(final boolean isOffline) throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Function0() { // from class: we.x
            public final Object invoke() {
                return Braze.setSyncPolicyOfflineStatus$lambda$201(isOffline);
            }
        }, false, false, false, new Function0() { // from class: we.y
            public final Object invoke() {
                return Braze.setSyncPolicyOfflineStatus$lambda$203(this.a, isOffline);
            }
        }, 14, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setSyncPolicyOfflineStatus$lambda$201(boolean z) {
        return "Failed to set sync policy offline to " + z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit setSyncPolicyOfflineStatus$lambda$203(Braze braze, final boolean z) throws NoWhenBranchMatchedException {
        ((e1) braze.getUdm$android_sdk_base_release()).x.getClass();
        com.braze.dispatch.f fVar = ((e1) braze.getUdm$android_sdk_base_release()).q;
        synchronized (fVar) {
            try {
                fVar.l = z;
                fVar.b();
                if (z) {
                    fVar.f();
                } else {
                    fVar.c();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: we.v0
            public final Object invoke() {
                return Braze.setSyncPolicyOfflineStatus$lambda$203$lambda$202(z);
            }
        }, 7, (Object) null);
        braze.getImageLoader().setOffline(z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setSyncPolicyOfflineStatus$lambda$203$lambda$202(boolean z) {
        return "Setting the image loader deny network downloads to " + z;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void setUserSpecificMemberVariablesAndStartDispatch(e1 dependencyProvider) throws NoWhenBranchMatchedException {
        setUdm$android_sdk_base_release(dependencyProvider);
        com.braze.coroutine.f fVar = com.braze.coroutine.f.a;
        com.braze.coroutine.f.b = ((e1) getUdm$android_sdk_base_release()).m;
        u1 u1VarD = ((e1) getUdm$android_sdk_base_release()).d();
        com.braze.managers.q qVar = ((e1) getUdm$android_sdk_base_release()).x;
        com.braze.configuration.e eVar = this.offlineUserStorageProvider;
        BrazeUser brazeUser = null;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("offlineUserStorageProvider");
            eVar = null;
        }
        this.brazeUser = new BrazeUser(u1VarD, qVar, eVar.a(), ((e1) getUdm$android_sdk_base_release()).z, ((e1) getUdm$android_sdk_base_release()).n);
        ((e1) getUdm$android_sdk_base_release()).p.a(((e1) getUdm$android_sdk_base_release()).m);
        ((e1) getUdm$android_sdk_base_release()).m.a();
        ((e1) getUdm$android_sdk_base_release()).s.a(((e1) getUdm$android_sdk_base_release()).m);
        ((e1) getUdm$android_sdk_base_release()).E.i();
        e eVar2 = this.externalIEventMessenger;
        BrazeUser brazeUser2 = this.brazeUser;
        if (brazeUser2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("brazeUser");
            brazeUser2 = null;
        }
        ((com.braze.events.d) eVar2).b(new BrazeUserChangeEvent(brazeUser2.getUserId()), BrazeUserChangeEvent.class);
        com.braze.events.d dVar = ((e1) getUdm$android_sdk_base_release()).m;
        BrazeUser brazeUser3 = this.brazeUser;
        if (brazeUser3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("brazeUser");
        } else {
            brazeUser = brazeUser3;
        }
        dVar.b(new BrazeUserChangeEvent(brazeUser.getUserId()), BrazeUserChangeEvent.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String subscribeToChangeUserEvents$lambda$120() {
        return "Failed to send initial BrazeUserChangeEvent upon subscribeToChangeUserEvents.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit subscribeToChangeUserEvents$lambda$122(Braze braze) throws NoWhenBranchMatchedException {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: we.o
            public final Object invoke() {
                return Braze.subscribeToChangeUserEvents$lambda$122$lambda$121();
            }
        }, 7, (Object) null);
        e eVar = braze.externalIEventMessenger;
        BrazeUser brazeUser = braze.brazeUser;
        if (brazeUser == null) {
            Intrinsics.throwUninitializedPropertyAccessException("brazeUser");
            brazeUser = null;
        }
        ((com.braze.events.d) eVar).b(new BrazeUserChangeEvent(brazeUser.getUserId()), BrazeUserChangeEvent.class);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String subscribeToChangeUserEvents$lambda$122$lambda$121() {
        return "Sending initial BrazeUserChangeEvent upon subscribeToChangeUserEvents";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String subscribeToChangeUserEvents$lambda$123() {
        return "Failed to add subscriber for braze user change events.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String subscribeToContentCardsUpdates$lambda$103() {
        return "Failed to send cached content cards upon subscribeToContentCardsUpdates.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit subscribeToContentCardsUpdates$lambda$105(Braze braze) throws NoWhenBranchMatchedException {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: we.e2
            public final Object invoke() {
                return Braze.subscribeToContentCardsUpdates$lambda$105$lambda$104();
            }
        }, 7, (Object) null);
        if (((e1) braze.getUdm$android_sdk_base_release()).n.D()) {
            e eVar = braze.externalIEventMessenger;
            ((com.braze.events.d) eVar).b(((e1) braze.getUdm$android_sdk_base_release()).C.a(true), ContentCardsUpdatedEvent.class);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String subscribeToContentCardsUpdates$lambda$105$lambda$104() {
        return "Sending cached update upon content card subscription";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String subscribeToContentCardsUpdates$lambda$106() {
        return "Failed to add subscriber for Content Cards updates.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String subscribeToNewInAppMessages$lambda$101() {
        return "Failed to add subscriber to new in-app messages.";
    }

    public static String u() {
        return "**                       You are using a Braze REST API endpoint                     **";
    }

    public static String u0() {
        return "Automatic Firebase Cloud Messaging registration not enabled in configuration. Braze will not register for Firebase Cloud Messaging.";
    }

    public static String u1() {
        return "Automatic ADM registration not enabled in configuration. Braze will not register for ADM.";
    }

    public static String v() {
        return "Finished singleton setup.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String validateAndStorePushId$lambda$200() {
        return "Failed to validate and store push identifier";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void verifyProperSdkSetup() throws NoWhenBranchMatchedException {
        boolean z = true;
        for (final String str : NECESSARY_BRAZE_SDK_PERMISSIONS) {
            if (!PermissionUtils.hasPermission(this.applicationContext, str)) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: we.m4
                    public final Object invoke() {
                        return Braze.verifyProperSdkSetup$lambda$206(str);
                    }
                }, 6, (Object) null);
                z = false;
            }
        }
        if (StringsKt.isBlank(getConfigurationProvider$android_sdk_base_release().getBrazeApiKey().a)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: we.n4
                public final Object invoke() {
                    return Braze.verifyProperSdkSetup$lambda$207();
                }
            }, 6, (Object) null);
            z = false;
        }
        if (z) {
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: we.o4
            public final Object invoke() {
                return Braze.verifyProperSdkSetup$lambda$208();
            }
        }, 6, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String verifyProperSdkSetup$lambda$206(String str) {
        return "The Braze SDK requires the permission " + str + ". Check your AndroidManifest.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String verifyProperSdkSetup$lambda$207() {
        return "The Braze SDK requires a non-empty API key. Check your braze.xml or BrazeConfig.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String verifyProperSdkSetup$lambda$208() {
        return "The Braze SDK is not integrated correctly. Please visit https://www.braze.com/docs/developer_guide/platform_integration_guides/android/initial_sdk_setup/android_sdk_integration/";
    }

    public static String w() {
        return "**                                                                                   **";
    }

    public static String x() {
        return "ADM manifest requirements not met. Braze will not register for ADM.";
    }

    public static String y1() {
        return "Failed to startup user dependency manager.";
    }

    public static String z() {
        return "Firebase Cloud Messaging found. Setting up Firebase Cloud Messaging.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final /* synthetic */ void addSerializedCardJsonToStorage$android_sdk_base_release(final String serializedCardJson, final String userId) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(serializedCardJson, "serializedCardJson");
        run$android_sdk_base_release$default(this, new Function0() { // from class: we.z
            public final Object invoke() {
                return Braze.addSerializedCardJsonToStorage$lambda$168(userId, serializedCardJson);
            }
        }, false, false, false, new Function0() { // from class: we.a0
            public final Object invoke() {
                return Braze.addSerializedCardJsonToStorage$lambda$170(serializedCardJson, this, userId);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public <T> void addSingleSynchronousSubscription(IEventSubscriber<T> subscriber, final Class<T> eventClass) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Intrinsics.checkNotNullParameter(eventClass, "eventClass");
        try {
            ((com.braze.events.d) this.externalIEventMessenger).c(eventClass, subscriber);
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: we.j1
                public final Object invoke() {
                    return Braze.addSingleSynchronousSubscription$lambda$124(eventClass);
                }
            }, 4, (Object) null);
            publishError(e);
        }
    }

    public final /* synthetic */ void applyPendingRuntimeConfiguration$android_sdk_base_release() {
        ReentrantLock reentrantLock = brazeClassLock;
        reentrantLock.lock();
        try {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: we.j2
                public final Object invoke() {
                    return Braze.applyPendingRuntimeConfiguration$lambda$187$lambda$184();
                }
            }, 7, (Object) null);
            Braze braze = this;
            RuntimeAppConfigurationProvider runtimeAppConfigurationProvider = new RuntimeAppConfigurationProvider(braze.applicationContext);
            for (final BrazeConfig brazeConfig : pendingConfigurations) {
                if (Intrinsics.areEqual(brazeConfig, clearConfigSentinel)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: we.k2
                        public final Object invoke() {
                            return Braze.applyPendingRuntimeConfiguration$lambda$187$lambda$185();
                        }
                    }, 6, (Object) null);
                    runtimeAppConfigurationProvider.clearAllConfigurationValues();
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: we.l2
                        public final Object invoke() {
                            return Braze.applyPendingRuntimeConfiguration$lambda$187$lambda$186(brazeConfig);
                        }
                    }, 6, (Object) null);
                    runtimeAppConfigurationProvider.setConfiguration(brazeConfig);
                }
                braze = this;
            }
            pendingConfigurations.clear();
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.IBraze
    public void changeUser(String userId) throws NoWhenBranchMatchedException {
        changeUser(userId, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void closeSession(final Activity activity) throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Function0() { // from class: we.s0
            public final Object invoke() {
                return Braze.closeSession$lambda$41();
            }
        }, false, false, false, new Function0() { // from class: we.b1
            public final Object invoke() {
                return Braze.closeSession$lambda$43(activity, this);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void deleteRegisteredGeofenceCache$android_sdk_base_release() throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Function0() { // from class: we.w3
            public final Object invoke() {
                return Braze.deleteRegisteredGeofenceCache$lambda$182();
            }
        }, false, false, false, new Function0() { // from class: we.x3
            public final Object invoke() {
                return Braze.deleteRegisteredGeofenceCache$lambda$183(this.a);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.IBraze
    public Card deserializeContentCard(final String contentCardString) throws NoWhenBranchMatchedException {
        if (contentCardString == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: we.b2
                public final Object invoke() {
                    return Braze.deserializeContentCard$lambda$144();
                }
            }, 6, (Object) null);
            return null;
        }
        try {
            return deserializeContentCard(new JSONObject(contentCardString));
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: we.c2
                public final Object invoke() {
                    return Braze.deserializeContentCard$lambda$145(contentCardString);
                }
            }, 4, (Object) null);
            publishError(e);
            return null;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.IBraze
    public List<Card> getCachedContentCards() throws NoWhenBranchMatchedException {
        ContentCardsUpdatedEvent cachedContentCardsUpdatedEvent = getCachedContentCardsUpdatedEvent();
        if (cachedContentCardsUpdatedEvent != null) {
            return cachedContentCardsUpdatedEvent.getAllCards();
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: we.a4
            public final Object invoke() {
                return Braze.getCachedContentCards$lambda$142();
            }
        }, 6, (Object) null);
        return null;
    }

    public final BrazeConfigurationProvider getConfigurationProvider$android_sdk_base_release() {
        BrazeConfigurationProvider brazeConfigurationProvider = this.configurationProvider;
        if (brazeConfigurationProvider != null) {
            return brazeConfigurationProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("configurationProvider");
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final BrazeConfigurationProvider getConfigurationProviderSafe$android_sdk_base_release(Context context) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.configurationProvider != null) {
            return getConfigurationProvider$android_sdk_base_release();
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: we.v3
            public final Object invoke() {
                return Braze.getConfigurationProviderSafe$lambda$215();
            }
        }, 7, (Object) null);
        return new BrazeConfigurationProvider(context);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.IBraze
    public int getContentCardUnviewedCount() throws NoWhenBranchMatchedException {
        ContentCardsUpdatedEvent cachedContentCardsUpdatedEvent = getCachedContentCardsUpdatedEvent();
        if (cachedContentCardsUpdatedEvent != null) {
            return cachedContentCardsUpdatedEvent.getUnviewedCardCount();
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: we.b4
            public final Object invoke() {
                return Braze.getContentCardUnviewedCount$lambda$140();
            }
        }, 6, (Object) null);
        return -1;
    }

    @Override // com.braze.IBraze
    public BrazeUser getCurrentUser() {
        return (BrazeUser) runForResult$android_sdk_base_release(null, new Function0() { // from class: we.k3
            public final Object invoke() {
                return Braze._get_currentUser_$lambda$30();
            }
        }, false, false, true, new c(this, null));
    }

    public final com.braze.managers.j0 getDeviceIdProvider$android_sdk_base_release() {
        com.braze.managers.j0 j0Var = this.deviceIdProvider;
        if (j0Var != null) {
            return j0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("deviceIdProvider");
        return null;
    }

    public FeatureFlag getFeatureFlag(final String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return (FeatureFlag) runForResult$android_sdk_base_release$default(this, null, new Function0() { // from class: we.q3
            public final Object invoke() {
                return Braze.getFeatureFlag$lambda$81(id);
            }
        }, false, false, false, new m(this, id, null), 28, null);
    }

    public IBrazeImageLoader getImageLoader() {
        return this.imageLoader;
    }

    public final com.braze.managers.q0 getPushDeliveryManager$android_sdk_base_release() {
        com.braze.managers.q0 q0Var = this.pushDeliveryManager;
        if (q0Var != null) {
            return q0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pushDeliveryManager");
        return null;
    }

    public final com.braze.managers.l0 getRegistrationDataProvider$android_sdk_base_release() {
        com.braze.managers.l0 l0Var = this.registrationDataProvider;
        if (l0Var != null) {
            return l0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("registrationDataProvider");
        return null;
    }

    public final com.braze.managers.m0 getUdm$android_sdk_base_release() {
        com.braze.managers.m0 m0Var = this.udm;
        if (m0Var != null) {
            return m0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("udm");
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final /* synthetic */ void handleInAppMessageTestPush$android_sdk_base_release(final Intent intent) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(intent, "intent");
        run$android_sdk_base_release$default(this, new Function0() { // from class: we.k4
            public final Object invoke() {
                return Braze.handleInAppMessageTestPush$lambda$178();
            }
        }, false, false, false, new Function0() { // from class: we.l4
            public final Object invoke() {
                return Braze.handleInAppMessageTestPush$lambda$179(intent, this);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final /* synthetic */ void handleInternalBannerRefresh$android_sdk_base_release() throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Function0() { // from class: we.g0
            public final Object invoke() {
                return Braze.handleInternalBannerRefresh$lambda$180();
            }
        }, false, false, false, new Function0() { // from class: we.i0
            public final Object invoke() {
                return Braze.handleInternalBannerRefresh$lambda$181(this.a);
            }
        }, 14, null);
    }

    /* JADX INFO: renamed from: isApiKeyPresent$android_sdk_base_release, reason: from getter */
    public final Boolean getIsApiKeyPresent() {
        return this.isApiKeyPresent;
    }

    public boolean logBannerImpression(final String placementId) {
        Intrinsics.checkNotNullParameter(placementId, "placementId");
        return ((Boolean) runForResult$android_sdk_base_release$default(this, Boolean.FALSE, new Function0() { // from class: we.a
            public final Object invoke() {
                return Braze.logBannerImpression$lambda$95(placementId);
            }
        }, false, false, false, new n(this, placementId, null), 28, null)).booleanValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.IBraze
    public void logCustomEvent(final String eventName, final BrazeProperties properties) throws NoWhenBranchMatchedException {
        final BrazeProperties brazePropertiesClone = properties != null ? properties.clone() : null;
        run$android_sdk_base_release$default(this, new Function0() { // from class: we.q1
            public final Object invoke() {
                return Braze.logCustomEvent$lambda$44(eventName);
            }
        }, false, false, false, new Function0() { // from class: we.r1
            public final Object invoke() {
                return Braze.logCustomEvent$lambda$50(this.a, eventName, brazePropertiesClone, properties);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void logPurchase(final String productId, final String currencyCode, final BigDecimal price, final int quantity, BrazeProperties properties) throws NoWhenBranchMatchedException {
        final BrazeProperties brazePropertiesClone = properties != null ? properties.clone() : null;
        run$android_sdk_base_release$default(this, new Function0() { // from class: we.n0
            public final Object invoke() {
                return Braze.logPurchase$lambda$51(productId);
            }
        }, false, false, false, new Function0() { // from class: we.o0
            public final Object invoke() {
                return Braze.logPurchase$lambda$54(productId, currencyCode, price, quantity, this, brazePropertiesClone);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final /* synthetic */ void logPushDelivery$android_sdk_base_release(final String campaignId, final long timeInMs) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        run$android_sdk_base_release$default(this, new Function0() { // from class: we.e4
            public final Object invoke() {
                return Braze.logPushDelivery$lambda$192(campaignId);
            }
        }, false, false, false, new Function0() { // from class: we.f4
            public final Object invoke() {
                return Braze.logPushDelivery$lambda$193(this.a, campaignId, timeInMs);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final /* synthetic */ void logPushMaxCampaign$android_sdk_base_release(final String campaign) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(campaign, "campaign");
        run$android_sdk_base_release$default(this, new Function0() { // from class: we.m
            public final Object invoke() {
                return Braze.logPushMaxCampaign$lambda$198();
            }
        }, false, false, false, new Function0() { // from class: we.n
            public final Object invoke() {
                return Braze.logPushMaxCampaign$lambda$199(this.a, campaign);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void logPushNotificationActionClicked(final String campaignId, final String actionId, final String actionType) throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Function0() { // from class: we.j
            public final Object invoke() {
                return Braze.logPushNotificationActionClicked$lambda$63();
            }
        }, false, false, false, new Function0() { // from class: we.k
            public final Object invoke() {
                return Braze.logPushNotificationActionClicked$lambda$67(campaignId, this, actionId, actionType);
            }
        }, 10, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void logPushNotificationOpened(final Intent intent) throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Function0() { // from class: we.g
            public final Object invoke() {
                return Braze.logPushNotificationOpened$lambda$58(intent);
            }
        }, false, false, false, new Function0() { // from class: we.h
            public final Object invoke() {
                return Braze.logPushNotificationOpened$lambda$62(intent, this);
            }
        }, 10, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void logPushStoryPageClicked(final String campaignId, final String pageId) throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Function0() { // from class: we.e
            public final Object invoke() {
                return Braze.logPushStoryPageClicked$lambda$68(pageId, campaignId);
            }
        }, false, false, false, new Function0() { // from class: we.f
            public final Object invoke() {
                return Braze.logPushStoryPageClicked$lambda$71(campaignId, pageId, this);
            }
        }, 10, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void openSession(final Activity activity) throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Function0() { // from class: we.d1
            public final Object invoke() {
                return Braze.openSession$lambda$38();
            }
        }, false, false, false, new Function0() { // from class: we.e1
            public final Object invoke() {
                return Braze.openSession$lambda$40(activity, this);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final /* synthetic */ void performPushDeliveryFlush$android_sdk_base_release() throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Function0() { // from class: we.o1
            public final Object invoke() {
                return Braze.performPushDeliveryFlush$lambda$196();
            }
        }, false, false, false, new Function0() { // from class: we.p1
            public final Object invoke() {
                return Braze.performPushDeliveryFlush$lambda$197(this.a);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final /* synthetic */ void publishBrazePushAction$android_sdk_base_release(BrazePushEventType pushActionType, BrazeNotificationPayload payload) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(pushActionType, "pushActionType");
        Intrinsics.checkNotNullParameter(payload, "payload");
        ((com.braze.events.d) this.externalIEventMessenger).b(new BrazePushEvent(pushActionType, payload), BrazePushEvent.class);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void reenqueueInAppMessage$android_sdk_base_release(final InAppMessageEvent event) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(event, "event");
        run$android_sdk_base_release$default(this, new Function0() { // from class: we.r3
            public final Object invoke() {
                return Braze.reenqueueInAppMessage$lambda$190(event);
            }
        }, false, false, false, new Function0() { // from class: we.s3
            public final Object invoke() {
                return Braze.reenqueueInAppMessage$lambda$191(this.a, event);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void refreshFeatureFlags() throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Function0() { // from class: we.j0
            public final Object invoke() {
                return Braze.refreshFeatureFlags$lambda$77();
            }
        }, false, false, false, new Function0() { // from class: we.k0
            public final Object invoke() {
                return Braze.refreshFeatureFlags$lambda$79(this.a);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public <T> void removeSingleSubscription(final IEventSubscriber<T> subscriber, final Class<T> eventClass) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(eventClass, "eventClass");
        if (subscriber != null) {
            try {
                final boolean zA = ((com.braze.events.d) this.externalIEventMessenger).a((Class) eventClass, (IEventSubscriber) subscriber);
                BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
                BrazeLogger.Priority priority = BrazeLogger.Priority.V;
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Function0() { // from class: we.f1
                    public final Object invoke() {
                        return Braze.removeSingleSubscription$lambda$127$lambda$125(eventClass, subscriber, zA);
                    }
                }, 6, (Object) null);
                final boolean zB = ((com.braze.events.d) this.externalIEventMessenger).b((Class) eventClass, (IEventSubscriber) subscriber);
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Function0() { // from class: we.g1
                    public final Object invoke() {
                        return Braze.removeSingleSubscription$lambda$127$lambda$126(eventClass, subscriber, zB);
                    }
                }, 6, (Object) null);
            } catch (Exception e) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: we.i1
                    public final Object invoke() {
                        return Braze.removeSingleSubscription$lambda$128(eventClass);
                    }
                }, 4, (Object) null);
                publishError(e);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.IBraze
    public void requestContentCardsRefresh() throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Function0() { // from class: we.k1
            public final Object invoke() {
                return Braze.requestContentCardsRefresh$lambda$72();
            }
        }, false, false, false, new Function0() { // from class: we.l1
            public final Object invoke() {
                return Braze.requestContentCardsRefresh$lambda$74(this.a);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void requestContentCardsRefreshFromCache() throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Function0() { // from class: we.m1
            public final Object invoke() {
                return Braze.requestContentCardsRefreshFromCache$lambda$75();
            }
        }, false, false, false, new Function0() { // from class: we.n1
            public final Object invoke() {
                return Braze.requestContentCardsRefreshFromCache$lambda$76(this.a);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final /* synthetic */ void requestGeofenceRefresh$android_sdk_base_release(final boolean ignoreRateLimit) throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Function0() { // from class: we.z0
            public final Object invoke() {
                return Braze.requestGeofenceRefresh$lambda$166(ignoreRateLimit);
            }
        }, false, false, false, new Function0() { // from class: we.a1
            public final Object invoke() {
                return Braze.requestGeofenceRefresh$lambda$167(this.a, ignoreRateLimit);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final /* synthetic */ void requestGeofencesInitialization$android_sdk_base_release() throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Function0() { // from class: we.m2
            public final Object invoke() {
                return Braze.requestGeofencesInitialization$lambda$174();
            }
        }, false, false, false, new Function0() { // from class: we.n2
            public final Object invoke() {
                return Braze.requestGeofencesInitialization$lambda$175(this.a);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.IBraze
    public void requestImmediateDataFlush() throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Function0() { // from class: we.t3
            public final Object invoke() {
                return Braze.requestImmediateDataFlush$lambda$98();
            }
        }, false, false, false, new Function0() { // from class: we.u3
            public final Object invoke() {
                return Braze.requestImmediateDataFlush$lambda$100(this.a);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void requestLocationInitialization() throws NoWhenBranchMatchedException {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: we.c1
            public final Object invoke() {
                return Braze.requestLocationInitialization$lambda$152();
            }
        }, 7, (Object) null);
        requestGeofencesInitialization$android_sdk_base_release();
        requestSingleLocationUpdate$android_sdk_base_release();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final /* synthetic */ void requestSingleLocationUpdate$android_sdk_base_release() throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Function0() { // from class: we.y3
            public final Object invoke() {
                return Braze.requestSingleLocationUpdate$lambda$176();
            }
        }, false, false, false, new Function0() { // from class: we.z3
            public final Object invoke() {
                return Braze.requestSingleLocationUpdate$lambda$177(this.a);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final /* synthetic */ void retryInAppMessage$android_sdk_base_release(final InAppMessageEvent event) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(event, "event");
        run$android_sdk_base_release$default(this, new Function0() { // from class: we.c4
            public final Object invoke() {
                return Braze.retryInAppMessage$lambda$188(event);
            }
        }, false, false, false, new Function0() { // from class: we.d4
            public final Object invoke() {
                return Braze.retryInAppMessage$lambda$189(this.a, event);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final /* synthetic */ void run$android_sdk_base_release(Function0 errorLog, boolean earlyReturnIfDisabled, boolean earlyReturnIfDelayedInitEnabled, boolean earlyReturnIfUdmUninitialized, Function0 block) throws NoWhenBranchMatchedException {
        Function0 function0;
        Intrinsics.checkNotNullParameter(errorLog, "errorLog");
        Intrinsics.checkNotNullParameter(block, "block");
        Braze braze = this;
        try {
            com.braze.coroutine.f fVar = com.braze.coroutine.f.a;
            try {
                q qVar = new q(earlyReturnIfDisabled, earlyReturnIfDelayedInitEnabled, earlyReturnIfUdmUninitialized, braze, block, errorLog, null);
                braze = braze;
                function0 = errorLog;
                try {
                    kotlinx.coroutines.i.d(fVar, (CoroutineContext) null, (r0) null, qVar, 3, (Object) null);
                } catch (Exception e) {
                    e = e;
                    Exception exc = e;
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.W, (Throwable) exc, false, function0, 4, (Object) null);
                    braze.publishError(exc);
                }
            } catch (Exception e2) {
                e = e2;
                braze = braze;
                function0 = errorLog;
            }
        } catch (Exception e3) {
            e = e3;
            function0 = errorLog;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final <T> T runForResult$android_sdk_base_release(T defaultValueOnException, Function0<String> errorLog, boolean earlyReturnIfDisabled, boolean earlyReturnIfDelayedInitEnabled, boolean earlyReturnIfUdmUninitialized, Function2<? super p0, ? super Continuation<? super T>, ? extends Object> block) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(errorLog, "errorLog");
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            return (T) kotlinx.coroutines.i.f((CoroutineContext) null, new u(earlyReturnIfDisabled, defaultValueOnException, earlyReturnIfDelayedInitEnabled, earlyReturnIfUdmUninitialized, this, block, errorLog, null), 1, (Object) null);
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e, false, (Function0) errorLog, 4, (Object) null);
            publishError(e);
            return defaultValueOnException;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final /* synthetic */ void schedulePushDelivery$android_sdk_base_release(final long timeInMs) throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Function0() { // from class: we.l0
            public final Object invoke() {
                return Braze.schedulePushDelivery$lambda$194();
            }
        }, false, false, false, new Function0() { // from class: we.m0
            public final Object invoke() {
                return Braze.schedulePushDelivery$lambda$195(this.a, timeInMs);
            }
        }, 14, null);
    }

    public final void setConfigurationProvider$android_sdk_base_release(BrazeConfigurationProvider brazeConfigurationProvider) {
        Intrinsics.checkNotNullParameter(brazeConfigurationProvider, "<set-?>");
        this.configurationProvider = brazeConfigurationProvider;
    }

    public final void setDeviceIdProvider$android_sdk_base_release(com.braze.managers.j0 j0Var) {
        Intrinsics.checkNotNullParameter(j0Var, "<set-?>");
        this.deviceIdProvider = j0Var;
    }

    public final void setPushDeliveryManager$android_sdk_base_release(com.braze.managers.q0 q0Var) {
        Intrinsics.checkNotNullParameter(q0Var, "<set-?>");
        this.pushDeliveryManager = q0Var;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void setRegisteredPushToken(final String str) throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Function0() { // from class: we.p
            public final Object invoke() {
                return Braze._set_registeredPushToken_$lambda$32(str);
            }
        }, false, false, false, new Function0() { // from class: we.q
            public final Object invoke() {
                return Braze._set_registeredPushToken_$lambda$36(this.a, str);
            }
        }, 14, null);
    }

    public final void setRegistrationDataProvider$android_sdk_base_release(com.braze.managers.l0 l0Var) {
        Intrinsics.checkNotNullParameter(l0Var, "<set-?>");
        this.registrationDataProvider = l0Var;
    }

    public final void setUdm$android_sdk_base_release(com.braze.managers.m0 m0Var) {
        Intrinsics.checkNotNullParameter(m0Var, "<set-?>");
        this.udm = m0Var;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void subscribeToChangeUserEvents(IEventSubscriber<BrazeUserChangeEvent> subscriber) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        try {
            ((com.braze.events.d) this.externalIEventMessenger).c(BrazeUserChangeEvent.class, subscriber);
            run$android_sdk_base_release$default(this, new Function0() { // from class: we.g2
                public final Object invoke() {
                    return Braze.subscribeToChangeUserEvents$lambda$120();
                }
            }, false, false, false, new Function0() { // from class: we.h2
                public final Object invoke() {
                    return Braze.subscribeToChangeUserEvents$lambda$122(this.a);
                }
            }, 14, null);
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: we.i2
                public final Object invoke() {
                    return Braze.subscribeToChangeUserEvents$lambda$123();
                }
            }, 4, (Object) null);
            publishError(e);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void subscribeToContentCardsUpdates(IEventSubscriber<ContentCardsUpdatedEvent> subscriber) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        try {
            ((com.braze.events.d) this.externalIEventMessenger).d(ContentCardsUpdatedEvent.class, subscriber);
            run$android_sdk_base_release$default(this, new Function0() { // from class: we.l
                public final Object invoke() {
                    return Braze.subscribeToContentCardsUpdates$lambda$103();
                }
            }, false, false, false, new Function0() { // from class: we.w
                public final Object invoke() {
                    return Braze.subscribeToContentCardsUpdates$lambda$105(this.a);
                }
            }, 14, null);
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: we.h0
                public final Object invoke() {
                    return Braze.subscribeToContentCardsUpdates$lambda$106();
                }
            }, 4, (Object) null);
            publishError(e);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void subscribeToNewInAppMessages(IEventSubscriber<InAppMessageEvent> subscriber) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        try {
            ((com.braze.events.d) this.externalIEventMessenger).d(InAppMessageEvent.class, subscriber);
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: we.t1
                public final Object invoke() {
                    return Braze.subscribeToNewInAppMessages$lambda$101();
                }
            }, 4, (Object) null);
            publishError(e);
        }
    }

    public final /* synthetic */ boolean validateAndStorePushId$android_sdk_base_release(String pushId) {
        Intrinsics.checkNotNullParameter(pushId, "pushId");
        return ((Boolean) runForResult$android_sdk_base_release$default(this, Boolean.TRUE, new Function0() { // from class: we.i
            public final Object invoke() {
                return Braze.validateAndStorePushId$lambda$200();
            }
        }, false, false, false, new v(this, pushId, null), 28, null)).booleanValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void changeUser(final String userId, final String sdkAuthSignature) throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Function0() { // from class: we.g4
            public final Object invoke() {
                return Braze.changeUser$lambda$129(userId);
            }
        }, false, false, false, new Function0() { // from class: we.r4
            public final Object invoke() {
                return Braze.changeUser$lambda$136(userId, this, sdkAuthSignature);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void getCurrentUser(IValueCallback<BrazeUser> completionCallback) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(completionCallback, "completionCallback");
        try {
            kotlinx.coroutines.i.d(com.braze.coroutine.f.a, (CoroutineContext) null, (r0) null, new j(completionCallback, this, null), 3, (Object) null);
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: we.y0
                public final Object invoke() {
                    return Braze.getCurrentUser$lambda$137();
                }
            }, 4, (Object) null);
            completionCallback.onError();
            publishError(e);
        }
    }

    public Card deserializeContentCard(final JSONObject contentCardJson) {
        return (Card) runForResult$android_sdk_base_release$default(this, null, new Function0() { // from class: we.i4
            public final Object invoke() {
                return Braze.deserializeContentCard$lambda$146(contentCardJson);
            }
        }, false, false, false, new d(this, contentCardJson, null), 28, null);
    }
}
