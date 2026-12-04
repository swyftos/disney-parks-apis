package com.braze;

import Xa.J;
import Xa.L;
import Xa.g;
import Xa.w0;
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
import com.braze.enums.GeofenceTransitionType;
import com.braze.events.BrazePushEvent;
import com.braze.events.BrazeUserChangeEvent;
import com.braze.events.ContentCardsUpdatedEvent;
import com.braze.events.IEventSubscriber;
import com.braze.events.IValueCallback;
import com.braze.events.InAppMessageEvent;
import com.braze.events.d;
import com.braze.events.e;
import com.braze.images.DefaultBrazeImageLoader;
import com.braze.images.IBrazeImageLoader;
import com.braze.location.IBrazeGeofenceApi;
import com.braze.managers.c;
import com.braze.managers.i1;
import com.braze.managers.j1;
import com.braze.managers.m0;
import com.braze.managers.n0;
import com.braze.managers.o0;
import com.braze.managers.q0;
import com.braze.managers.r;
import com.braze.managers.r0;
import com.braze.managers.v0;
import com.braze.managers.y;
import com.braze.managers.y0;
import com.braze.managers.z0;
import com.braze.models.IBrazeLocation;
import com.braze.models.outgoing.BrazeProperties;
import com.braze.models.outgoing.j;
import com.braze.models.push.BrazeNotificationPayload;
import com.braze.storage.DataStoreProvider;
import com.braze.storage.GeofenceDataStoreProvider;
import com.braze.storage.n3;
import com.braze.storage.s0;
import com.braze.storage.t0;
import com.braze.storage.v2;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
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
import kotlin.collections.U;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.k;
import org.json.JSONException;
import org.json.JSONObject;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0096\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 ô\u00012\u00020\u0001:\u0002ô\u0001B\u0011\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b \u0010\u001fJ\u0019\u0010\"\u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\"\u0010#J#\u0010\"\u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u00182\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b\"\u0010&J?\u0010-\u001a\u00020\u000b2\b\u0010'\u001a\u0004\u0018\u00010\u00182\b\u0010(\u001a\u0004\u0018\u00010\u00182\b\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010,\u001a\u00020+2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b-\u0010.J\u0019\u00101\u001a\u00020\u000b2\b\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b1\u00102J-\u00106\u001a\u00020\u000b2\b\u00103\u001a\u0004\u0018\u00010\u00182\b\u00104\u001a\u0004\u0018\u00010\u00182\b\u00105\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b6\u00107J#\u00109\u001a\u00020\u000b2\b\u00103\u001a\u0004\u0018\u00010\u00182\b\u00108\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u000bH\u0016¢\u0006\u0004\b;\u0010\u0013J\u000f\u0010<\u001a\u00020\u000bH\u0016¢\u0006\u0004\b<\u0010\u0013J\u000f\u0010=\u001a\u00020\u000bH\u0016¢\u0006\u0004\b=\u0010\u0013J\u0017\u0010?\u001a\u00020\t2\u0006\u0010>\u001a\u00020\u0018H\u0016¢\u0006\u0004\b?\u0010\u001bJ\u000f\u0010@\u001a\u00020\u000bH\u0016¢\u0006\u0004\b@\u0010\u0013J\u001d\u0010D\u001a\u00020\u000b2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020B0AH\u0016¢\u0006\u0004\bD\u0010EJ\u001d\u0010G\u001a\u00020\u000b2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020F0AH\u0016¢\u0006\u0004\bG\u0010EJ\u001d\u0010I\u001a\u00020\u000b2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020H0AH\u0016¢\u0006\u0004\bI\u0010EJ\u001d\u0010K\u001a\u00020\u000b2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020J0AH\u0016¢\u0006\u0004\bK\u0010EJ1\u0010O\u001a\u00020\u000b\"\u0004\b\u0000\u0010L2\f\u0010C\u001a\b\u0012\u0004\u0012\u00028\u00000A2\f\u0010N\u001a\b\u0012\u0004\u0012\u00028\u00000MH\u0016¢\u0006\u0004\bO\u0010PJ3\u0010Q\u001a\u00020\u000b\"\u0004\b\u0000\u0010L2\u000e\u0010C\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010A2\f\u0010N\u001a\b\u0012\u0004\u0012\u00028\u00000MH\u0016¢\u0006\u0004\bQ\u0010PJ\u0019\u0010S\u001a\u00020\u000b2\b\u0010R\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\bS\u0010#J#\u0010S\u001a\u00020\u000b2\b\u0010R\u001a\u0004\u0018\u00010\u00182\b\u0010T\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\bS\u0010:J\u001d\u0010X\u001a\u00020\u000b2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020V0UH\u0016¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020\u000bH\u0016¢\u0006\u0004\bZ\u0010\u0013J#\u0010`\u001a\u00020\u000b2\b\u0010[\u001a\u0004\u0018\u00010\u00182\b\u0010]\u001a\u0004\u0018\u00010\\H\u0000¢\u0006\u0004\b^\u0010_J\u0017\u0010c\u001a\u00020\u000b2\u0006\u0010a\u001a\u00020\tH\u0000¢\u0006\u0004\bb\u0010\rJ!\u0010f\u001a\u00020\u000b2\u0006\u0010d\u001a\u00020\u00182\b\u0010R\u001a\u0004\u0018\u00010\u0018H\u0000¢\u0006\u0004\be\u0010:J\u0017\u0010k\u001a\u00020\u000b2\u0006\u0010h\u001a\u00020gH\u0000¢\u0006\u0004\bi\u0010jJ\u000f\u0010m\u001a\u00020\u000bH\u0000¢\u0006\u0004\bl\u0010\u0013J\u000f\u0010o\u001a\u00020\u000bH\u0000¢\u0006\u0004\bn\u0010\u0013J\u0017\u0010q\u001a\u00020\u000b2\u0006\u00100\u001a\u00020/H\u0000¢\u0006\u0004\bp\u00102J\u000f\u0010s\u001a\u00020\u000bH\u0000¢\u0006\u0004\br\u0010\u0013J\u000f\u0010u\u001a\u00020\u000bH\u0000¢\u0006\u0004\bt\u0010\u0013J\u000f\u0010w\u001a\u00020\u000bH\u0000¢\u0006\u0004\bv\u0010\u0013J\u0017\u0010{\u001a\u00020\u000b2\u0006\u0010x\u001a\u00020BH\u0000¢\u0006\u0004\by\u0010zJ\u0017\u0010}\u001a\u00020\u000b2\u0006\u0010x\u001a\u00020BH\u0000¢\u0006\u0004\b|\u0010zJ$\u0010\u0084\u0001\u001a\u00020\u000b2\u0006\u0010\u007f\u001a\u00020~2\b\u0010\u0081\u0001\u001a\u00030\u0080\u0001H\u0000¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J$\u0010\u0089\u0001\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\u00182\b\u0010\u0086\u0001\u001a\u00030\u0085\u0001H\u0000¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u001c\u0010\u008c\u0001\u001a\u00020\u000b2\b\u0010\u0086\u0001\u001a\u00030\u0085\u0001H\u0000¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0011\u0010\u008e\u0001\u001a\u00020\u000bH\u0000¢\u0006\u0005\b\u008d\u0001\u0010\u0013J\u001a\u0010\u0091\u0001\u001a\u00020\u000b2\u0007\u0010\u008f\u0001\u001a\u00020\u0018H\u0000¢\u0006\u0005\b\u0090\u0001\u0010#J\u001a\u0010\u0094\u0001\u001a\u00020\t2\u0007\u0010\u0092\u0001\u001a\u00020\u0018H\u0000¢\u0006\u0005\b\u0093\u0001\u0010\u001bJz\u0010¡\u0001\u001a\u00028\u0000\"\u0004\b\u0000\u0010L2\u0007\u0010\u0095\u0001\u001a\u00028\u00002\u000e\u0010\u0097\u0001\u001a\t\u0012\u0004\u0012\u00020\u00180\u0096\u00012\t\b\u0002\u0010\u0098\u0001\u001a\u00020\t2\t\b\u0002\u0010\u0099\u0001\u001a\u00020\t2\t\b\u0002\u0010\u009a\u0001\u001a\u00020\t2&\u0010\u009e\u0001\u001a!\b\u0001\u0012\u0005\u0012\u00030\u009c\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00028\u00000\u009d\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u009b\u0001H\u0001¢\u0006\u0006\b\u009f\u0001\u0010 \u0001JS\u0010¤\u0001\u001a\u00020\u000b2\u000e\u0010\u0097\u0001\u001a\t\u0012\u0004\u0012\u00020\u00180\u0096\u00012\t\b\u0002\u0010\u0098\u0001\u001a\u00020\t2\t\b\u0002\u0010\u0099\u0001\u001a\u00020\t2\t\b\u0002\u0010\u009a\u0001\u001a\u00020\t2\u000e\u0010\u009e\u0001\u001a\t\u0012\u0004\u0012\u00020\u000b0\u0096\u0001H\u0001¢\u0006\u0006\b¢\u0001\u0010£\u0001J\u001b\u0010¨\u0001\u001a\u00030¥\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0006\b¦\u0001\u0010§\u0001R4\u0010«\u0001\u001a\u00030©\u00012\b\u0010ª\u0001\u001a\u00030©\u00018\u0016@VX\u0096\u000e¢\u0006\u0018\n\u0006\b«\u0001\u0010¬\u0001\u001a\u0006\b\u00ad\u0001\u0010®\u0001\"\u0006\b¯\u0001\u0010°\u0001R\u0019\u0010±\u0001\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R\u001a\u0010´\u0001\u001a\u00030³\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001R\u0019\u0010¶\u0001\u001a\u00020V8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R2\u0010¸\u0001\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0081\u000e¢\u0006\u001f\n\u0006\b¸\u0001\u0010¹\u0001\u0012\u0005\b¾\u0001\u0010\u0013\u001a\u0006\bº\u0001\u0010»\u0001\"\u0006\b¼\u0001\u0010½\u0001R\u0019\u0010¿\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001R1\u0010Â\u0001\u001a\u00030Á\u00018\u0000@\u0000X\u0081.¢\u0006\u001f\n\u0006\bÂ\u0001\u0010Ã\u0001\u0012\u0005\bÈ\u0001\u0010\u0013\u001a\u0006\bÄ\u0001\u0010Å\u0001\"\u0006\bÆ\u0001\u0010Ç\u0001R1\u0010Ê\u0001\u001a\u00030É\u00018\u0000@\u0000X\u0081\u000e¢\u0006\u001f\n\u0006\bÊ\u0001\u0010Ë\u0001\u0012\u0005\bÐ\u0001\u0010\u0013\u001a\u0006\bÌ\u0001\u0010Í\u0001\"\u0006\bÎ\u0001\u0010Ï\u0001R1\u0010Ò\u0001\u001a\u00030Ñ\u00018\u0000@\u0000X\u0081.¢\u0006\u001f\n\u0006\bÒ\u0001\u0010Ó\u0001\u0012\u0005\bØ\u0001\u0010\u0013\u001a\u0006\bÔ\u0001\u0010Õ\u0001\"\u0006\bÖ\u0001\u0010×\u0001R1\u0010Ù\u0001\u001a\u00030¥\u00018\u0000@\u0000X\u0081.¢\u0006\u001f\n\u0006\bÙ\u0001\u0010Ú\u0001\u0012\u0005\bß\u0001\u0010\u0013\u001a\u0006\bÛ\u0001\u0010Ü\u0001\"\u0006\bÝ\u0001\u0010Þ\u0001R1\u0010á\u0001\u001a\u00030à\u00018\u0000@\u0000X\u0081.¢\u0006\u001f\n\u0006\bá\u0001\u0010â\u0001\u0012\u0005\bç\u0001\u0010\u0013\u001a\u0006\bã\u0001\u0010ä\u0001\"\u0006\bå\u0001\u0010æ\u0001R1\u0010é\u0001\u001a\u00030è\u00018\u0000@\u0000X\u0081.¢\u0006\u001f\n\u0006\bé\u0001\u0010ê\u0001\u0012\u0005\bï\u0001\u0010\u0013\u001a\u0006\bë\u0001\u0010ì\u0001\"\u0006\bí\u0001\u0010î\u0001R-\u0010ó\u0001\u001a\u0004\u0018\u00010\u00182\t\u0010ª\u0001\u001a\u0004\u0018\u00010\u00188V@VX\u0096\u000e¢\u0006\u000f\u001a\u0006\bð\u0001\u0010ñ\u0001\"\u0005\bò\u0001\u0010#¨\u0006õ\u0001"}, d2 = {"Lcom/braze/Braze;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/braze/managers/n0;", "getDeviceDataProvider", "()Lcom/braze/managers/n0;", "", "isOffline", "Lza/G;", "setSyncPolicyOfflineStatus", "(Z)V", "", "throwable", "publishError", "(Ljava/lang/Throwable;)V", "verifyProperSdkSetup", "()V", "Lcom/braze/managers/j1;", "dependencyProvider", "setUserSpecificMemberVariablesAndStartDispatch", "(Lcom/braze/managers/j1;)V", "", "key", "isEphemeralEventKey", "(Ljava/lang/String;)Z", "Landroid/app/Activity;", "activity", "openSession", "(Landroid/app/Activity;)V", "closeSession", "eventName", "logCustomEvent", "(Ljava/lang/String;)V", "Lcom/braze/models/outgoing/BrazeProperties;", "properties", "(Ljava/lang/String;Lcom/braze/models/outgoing/BrazeProperties;)V", "productId", "currencyCode", "Ljava/math/BigDecimal;", "price", "", "quantity", "logPurchase", "(Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;ILcom/braze/models/outgoing/BrazeProperties;)V", "Landroid/content/Intent;", "intent", "logPushNotificationOpened", "(Landroid/content/Intent;)V", "campaignId", "actionId", "actionType", "logPushNotificationActionClicked", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "pageId", "logPushStoryPageClicked", "(Ljava/lang/String;Ljava/lang/String;)V", "requestContentCardsRefresh", "requestContentCardsRefreshFromCache", "refreshFeatureFlags", "placementId", "logBannerImpression", "requestImmediateDataFlush", "Lcom/braze/events/IEventSubscriber;", "Lcom/braze/events/InAppMessageEvent;", "subscriber", "subscribeToNewInAppMessages", "(Lcom/braze/events/IEventSubscriber;)V", "Lcom/braze/events/ContentCardsUpdatedEvent;", "subscribeToContentCardsUpdates", "Lcom/braze/events/BrazePushEvent;", "subscribeToPushNotificationEvents", "Lcom/braze/events/BrazeUserChangeEvent;", "subscribeToChangeUserEvents", "T", "Ljava/lang/Class;", "eventClass", "addSingleSynchronousSubscription", "(Lcom/braze/events/IEventSubscriber;Ljava/lang/Class;)V", "removeSingleSubscription", "userId", "changeUser", "sdkAuthSignature", "Lcom/braze/events/IValueCallback;", "Lcom/braze/BrazeUser;", "completionCallback", "getCurrentUser", "(Lcom/braze/events/IValueCallback;)V", "requestLocationInitialization", "geofenceId", "Lcom/braze/enums/GeofenceTransitionType;", "transitionType", "recordGeofenceTransition$android_sdk_base_release", "(Ljava/lang/String;Lcom/braze/enums/GeofenceTransitionType;)V", "recordGeofenceTransition", "ignoreRateLimit", "requestGeofenceRefresh$android_sdk_base_release", "requestGeofenceRefresh", "serializedCardJson", "addSerializedCardJsonToStorage$android_sdk_base_release", "addSerializedCardJsonToStorage", "Lcom/braze/models/IBrazeLocation;", "location", "logLocationRecordedEventFromLocationUpdate$android_sdk_base_release", "(Lcom/braze/models/IBrazeLocation;)V", "logLocationRecordedEventFromLocationUpdate", "requestGeofencesInitialization$android_sdk_base_release", "requestGeofencesInitialization", "requestSingleLocationUpdate$android_sdk_base_release", "requestSingleLocationUpdate", "handleInAppMessageTestPush$android_sdk_base_release", "handleInAppMessageTestPush", "handleInternalBannerRefresh$android_sdk_base_release", "handleInternalBannerRefresh", "deleteRegisteredGeofenceCache$android_sdk_base_release", "deleteRegisteredGeofenceCache", "applyPendingRuntimeConfiguration$android_sdk_base_release", "applyPendingRuntimeConfiguration", "event", "retryInAppMessage$android_sdk_base_release", "(Lcom/braze/events/InAppMessageEvent;)V", "retryInAppMessage", "reenqueueInAppMessage$android_sdk_base_release", "reenqueueInAppMessage", "Lcom/braze/enums/BrazePushEventType;", "pushActionType", "Lcom/braze/models/push/BrazeNotificationPayload;", "payload", "publishBrazePushAction$android_sdk_base_release", "(Lcom/braze/enums/BrazePushEventType;Lcom/braze/models/push/BrazeNotificationPayload;)V", "publishBrazePushAction", "", "timeInMs", "logPushDelivery$android_sdk_base_release", "(Ljava/lang/String;J)V", "logPushDelivery", "schedulePushDelivery$android_sdk_base_release", "(J)V", "schedulePushDelivery", "performPushDeliveryFlush$android_sdk_base_release", "performPushDeliveryFlush", "campaign", "logPushMaxCampaign$android_sdk_base_release", "logPushMaxCampaign", "pushId", "validateAndStorePushId$android_sdk_base_release", "validateAndStorePushId", "defaultValueOnException", "Lkotlin/Function0;", "errorLog", "earlyReturnIfDisabled", "earlyReturnIfDelayedInitEnabled", "earlyReturnIfUdmUninitialized", "Lkotlin/Function2;", "LXa/J;", "LCa/e;", "block", "runForResult$android_sdk_base_release", "(Ljava/lang/Object;LKa/a;ZZZLKa/p;)Ljava/lang/Object;", "runForResult", "run$android_sdk_base_release", "(LKa/a;ZZZLKa/a;)V", "run", "Lcom/braze/configuration/BrazeConfigurationProvider;", "getConfigurationProviderSafe$android_sdk_base_release", "(Landroid/content/Context;)Lcom/braze/configuration/BrazeConfigurationProvider;", "getConfigurationProviderSafe", "Lcom/braze/images/IBrazeImageLoader;", "value", "imageLoader", "Lcom/braze/images/IBrazeImageLoader;", "getImageLoader", "()Lcom/braze/images/IBrazeImageLoader;", "setImageLoader", "(Lcom/braze/images/IBrazeImageLoader;)V", "applicationContext", "Landroid/content/Context;", "Lcom/braze/configuration/e;", "offlineUserStorageProvider", "Lcom/braze/configuration/e;", "brazeUser", "Lcom/braze/BrazeUser;", "isApiKeyPresent", "Ljava/lang/Boolean;", "isApiKeyPresent$android_sdk_base_release", "()Ljava/lang/Boolean;", "setApiKeyPresent$android_sdk_base_release", "(Ljava/lang/Boolean;)V", "isApiKeyPresent$android_sdk_base_release$annotations", "isInstanceStopped", "Z", "Lcom/braze/managers/o0;", "deviceIdProvider", "Lcom/braze/managers/o0;", "getDeviceIdProvider$android_sdk_base_release", "()Lcom/braze/managers/o0;", "setDeviceIdProvider$android_sdk_base_release", "(Lcom/braze/managers/o0;)V", "getDeviceIdProvider$android_sdk_base_release$annotations", "Lcom/braze/events/e;", "externalIEventMessenger", "Lcom/braze/events/e;", "getExternalIEventMessenger$android_sdk_base_release", "()Lcom/braze/events/e;", "setExternalIEventMessenger$android_sdk_base_release", "(Lcom/braze/events/e;)V", "getExternalIEventMessenger$android_sdk_base_release$annotations", "Lcom/braze/managers/q0;", "registrationDataProvider", "Lcom/braze/managers/q0;", "getRegistrationDataProvider$android_sdk_base_release", "()Lcom/braze/managers/q0;", "setRegistrationDataProvider$android_sdk_base_release", "(Lcom/braze/managers/q0;)V", "getRegistrationDataProvider$android_sdk_base_release$annotations", "configurationProvider", "Lcom/braze/configuration/BrazeConfigurationProvider;", "getConfigurationProvider$android_sdk_base_release", "()Lcom/braze/configuration/BrazeConfigurationProvider;", "setConfigurationProvider$android_sdk_base_release", "(Lcom/braze/configuration/BrazeConfigurationProvider;)V", "getConfigurationProvider$android_sdk_base_release$annotations", "Lcom/braze/managers/v0;", "pushDeliveryManager", "Lcom/braze/managers/v0;", "getPushDeliveryManager$android_sdk_base_release", "()Lcom/braze/managers/v0;", "setPushDeliveryManager$android_sdk_base_release", "(Lcom/braze/managers/v0;)V", "getPushDeliveryManager$android_sdk_base_release$annotations", "Lcom/braze/managers/r0;", "udm", "Lcom/braze/managers/r0;", "getUdm$android_sdk_base_release", "()Lcom/braze/managers/r0;", "setUdm$android_sdk_base_release", "(Lcom/braze/managers/r0;)V", "getUdm$android_sdk_base_release$annotations", "getRegisteredPushToken", "()Ljava/lang/String;", "setRegisteredPushToken", "registeredPushToken", "Companion", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Braze {
    private static boolean areOutboundNetworkRequestsOffline;
    private static IBrazeNotificationFactory customBrazeNotificationFactory;
    private static t0 delayedInitializationProvider;
    private static n0 deviceDataProvider;
    private static IBrazeEndpointProvider endpointProvider;
    private static volatile Braze instance;
    private static v2 sdkEnablementProvider;
    private static boolean shouldMockNetworkRequestsAndDropEvents;
    private static e staticExternalIEventMessenger;
    private Context applicationContext;
    private BrazeUser brazeUser;
    public BrazeConfigurationProvider configurationProvider;
    public o0 deviceIdProvider;
    private e externalIEventMessenger;
    private IBrazeImageLoader imageLoader;
    private Boolean isApiKeyPresent;
    private boolean isInstanceStopped;
    private com.braze.configuration.e offlineUserStorageProvider;
    public v0 pushDeliveryManager;
    public q0 registrationDataProvider;
    public r0 udm;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ReentrantLock brazeClassLock = new ReentrantLock();
    private static final Set<String> KNOWN_APP_CRAWLER_DEVICE_MODELS = U.c("calypso appcrawler");
    private static final Set<String> NECESSARY_BRAZE_SDK_PERMISSIONS = U.g(new String[]{"android.permission.ACCESS_NETWORK_STATE", "android.permission.INTERNET"});
    private static final ReentrantLock endpointProviderLock = new ReentrantLock();
    private static boolean shouldRequestFrameworkListenToNetworkUpdates = true;
    private static final List<BrazeConfig> pendingConfigurations = new ArrayList();
    private static final BrazeConfig clearConfigSentinel = new BrazeConfig.Builder().build();

    @Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\n\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\tH\u0007¢\u0006\u0004\b\u001d\u0010\u000bJ\u0019\u0010!\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u0011H\u0001¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010%\u001a\u00020\"2\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b#\u0010$J\u001f\u0010,\u001a\u00020\u00162\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(H\u0001¢\u0006\u0004\b*\u0010+R*\u0010-\u001a\u0004\u0018\u00010\u00068\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b-\u0010.\u0012\u0004\b3\u0010\u0003\u001a\u0004\b/\u00100\"\u0004\b1\u00102R*\u00104\u001a\u0004\u0018\u00010\"8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b4\u00105\u0012\u0004\b9\u0010\u0003\u001a\u0004\b#\u00106\"\u0004\b7\u00108R*\u0010;\u001a\u0004\u0018\u00010:8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b;\u0010<\u0012\u0004\bA\u0010\u0003\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R*\u0010C\u001a\u0004\u0018\u00010B8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\bC\u0010D\u0012\u0004\bI\u0010\u0003\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR*\u0010O\u001a\u00020\t2\u0006\u0010J\u001a\u00020\t8F@FX\u0087\u000e¢\u0006\u0012\u0012\u0004\bN\u0010\u0003\u001a\u0004\bK\u0010\u000b\"\u0004\bL\u0010MR\u001a\u0010P\u001a\u00020\t8FX\u0087\u0004¢\u0006\f\u0012\u0004\bQ\u0010\u0003\u001a\u0004\bP\u0010\u000bR\u001a\u0010R\u001a\u00020\t8FX\u0087\u0004¢\u0006\f\u0012\u0004\bS\u0010\u0003\u001a\u0004\bR\u0010\u000bR\u001a\u0010T\u001a\u00020\t8FX\u0087\u0004¢\u0006\f\u0012\u0004\bU\u0010\u0003\u001a\u0004\bT\u0010\u000bR\u0014\u0010W\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00110Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00110Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010[R\u0018\u0010]\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010_\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010XR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010`R\u0016\u0010a\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010c\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010bR\u001a\u0010f\u001a\b\u0012\u0004\u0012\u00020e0d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010h\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010i¨\u0006j"}, d2 = {"Lcom/braze/Braze$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/braze/storage/v2;", "getSdkEnablementProvider", "(Landroid/content/Context;)Lcom/braze/storage/v2;", "", "shouldAllowSingletonInitialization", "()Z", "Lcom/braze/Braze;", "getInstance", "(Landroid/content/Context;)Lcom/braze/Braze;", "Lcom/braze/configuration/BrazeConfigurationProvider;", "configurationProvider", "", "getConfiguredApiKey", "(Lcom/braze/configuration/BrazeConfigurationProvider;)Ljava/lang/String;", "Lcom/braze/IBrazeEndpointProvider;", "endpointProvider", "Lza/G;", "setEndpointProvider", "(Lcom/braze/IBrazeEndpointProvider;)V", "Landroid/net/Uri;", "brazeEndpoint", "getApiEndpoint", "(Landroid/net/Uri;)Landroid/net/Uri;", "enableMockNetworkRequestsAndDropEventsMode", "configuredCustomEndpoint", "setConfiguredCustomEndpoint$android_sdk_base_release", "(Ljava/lang/String;)V", "setConfiguredCustomEndpoint", "Lcom/braze/storage/t0;", "getDelayedInitializationProvider$android_sdk_base_release", "(Landroid/content/Context;)Lcom/braze/storage/t0;", "getDelayedInitializationProvider", "Landroid/content/Intent;", "intent", "Lcom/braze/managers/m0;", "brazeManager", "requestTriggersIfInAppMessageTestPush$android_sdk_base_release", "(Landroid/content/Intent;Lcom/braze/managers/m0;)V", "requestTriggersIfInAppMessageTestPush", "sdkEnablementProvider", "Lcom/braze/storage/v2;", "getSdkEnablementProvider$android_sdk_base_release", "()Lcom/braze/storage/v2;", "setSdkEnablementProvider$android_sdk_base_release", "(Lcom/braze/storage/v2;)V", "getSdkEnablementProvider$android_sdk_base_release$annotations", "delayedInitializationProvider", "Lcom/braze/storage/t0;", "()Lcom/braze/storage/t0;", "setDelayedInitializationProvider$android_sdk_base_release", "(Lcom/braze/storage/t0;)V", "getDelayedInitializationProvider$android_sdk_base_release$annotations", "Lcom/braze/IBrazeNotificationFactory;", "customBrazeNotificationFactory", "Lcom/braze/IBrazeNotificationFactory;", "getCustomBrazeNotificationFactory", "()Lcom/braze/IBrazeNotificationFactory;", "setCustomBrazeNotificationFactory", "(Lcom/braze/IBrazeNotificationFactory;)V", "getCustomBrazeNotificationFactory$annotations", "Lcom/braze/events/e;", "staticExternalIEventMessenger", "Lcom/braze/events/e;", "getStaticExternalIEventMessenger$android_sdk_base_release", "()Lcom/braze/events/e;", "setStaticExternalIEventMessenger$android_sdk_base_release", "(Lcom/braze/events/e;)V", "getStaticExternalIEventMessenger$android_sdk_base_release$annotations", "isOffline", "getOutboundNetworkRequestsOffline", "setOutboundNetworkRequestsOffline", "(Z)V", "getOutboundNetworkRequestsOffline$annotations", "outboundNetworkRequestsOffline", "isDisabled", "isDisabled$annotations", "isDelayedInitializationEnabled", "isDelayedInitializationEnabled$annotations", "isSdkDisabledOrDelayed", "isSdkDisabledOrDelayed$annotations", "Ljava/util/concurrent/locks/ReentrantLock;", "brazeClassLock", "Ljava/util/concurrent/locks/ReentrantLock;", "", "KNOWN_APP_CRAWLER_DEVICE_MODELS", "Ljava/util/Set;", "NECESSARY_BRAZE_SDK_PERMISSIONS", "instance", "Lcom/braze/Braze;", "endpointProviderLock", "Lcom/braze/IBrazeEndpointProvider;", "shouldMockNetworkRequestsAndDropEvents", "Z", "areOutboundNetworkRequestsOffline", "", "Lcom/braze/configuration/BrazeConfig;", "pendingConfigurations", "Ljava/util/List;", "clearConfigSentinel", "Lcom/braze/configuration/BrazeConfig;", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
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
        public static final String _set_outboundNetworkRequestsOffline_$lambda$0(boolean z4) {
            return "Braze SDK outbound network requests are now " + (z4 ? "disabled" : "enabled");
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
        public final v2 getSdkEnablementProvider(Context context) {
            v2 sdkEnablementProvider$android_sdk_base_release = getSdkEnablementProvider$android_sdk_base_release();
            if (sdkEnablementProvider$android_sdk_base_release != null) {
                return sdkEnablementProvider$android_sdk_base_release;
            }
            v2 v2Var = new v2(context);
            setSdkEnablementProvider$android_sdk_base_release(v2Var);
            return v2Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String requestTriggersIfInAppMessageTestPush$lambda$47() {
            return "Push contained key for fetching test triggers, fetching triggers.";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Uri setConfiguredCustomEndpoint$lambda$43$lambda$42(String str, Uri uri) {
            String authority;
            kotlin.jvm.internal.t.f(uri, "brazeEndpoint");
            Uri uri2 = str != null ? Uri.parse(str) : null;
            String scheme = uri2 != null ? uri2.getScheme() : null;
            boolean z4 = scheme == null || Ua.s.i0(scheme) || (authority = uri2.getAuthority()) == null || Ua.s.i0(authority);
            Uri.Builder builder = new Uri.Builder();
            if (z4 || uri2.getScheme() == null) {
                builder.scheme(uri.getScheme());
            } else {
                builder.scheme(uri2.getScheme());
            }
            if (z4) {
                builder.encodedAuthority(str);
            } else if (uri2.getEncodedAuthority() != null) {
                builder.encodedAuthority(uri2.getEncodedAuthority());
            } else {
                builder.encodedAuthority(uri.getEncodedAuthority());
            }
            if (z4 || uri2.getPath() == null) {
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
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: C2.a2
                    public final Object invoke() {
                        return Braze.Companion.shouldAllowSingletonInitialization$lambda$44();
                    }
                }, 6, (Object) null);
                return true;
            }
            if (braze.isInstanceStopped) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: C2.b2
                    public final Object invoke() {
                        return Braze.Companion.shouldAllowSingletonInitialization$lambda$45();
                    }
                }, 7, (Object) null);
                return true;
            }
            if (!kotlin.jvm.internal.t.a(Boolean.FALSE, braze.getIsApiKeyPresent())) {
                return false;
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: C2.c2
                public final Object invoke() {
                    return Braze.Companion.shouldAllowSingletonInitialization$lambda$46();
                }
            }, 7, (Object) null);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String shouldAllowSingletonInitialization$lambda$44() {
            return "The instance is null. Allowing instance initialization";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String shouldAllowSingletonInitialization$lambda$45() {
            return "The instance was stopped. Allowing instance initialization";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String shouldAllowSingletonInitialization$lambda$46() {
            return "No API key was found previously. Allowing instance initialization";
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final boolean enableMockNetworkRequestsAndDropEventsMode() throws NoWhenBranchMatchedException {
            if (Braze.instance == null) {
                ReentrantLock reentrantLock = Braze.brazeClassLock;
                reentrantLock.lock();
                try {
                    if (Braze.instance == null) {
                        if (Braze.shouldMockNetworkRequestsAndDropEvents) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) Braze.INSTANCE, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: C2.d2
                                public final Object invoke() {
                                    return Braze.Companion.enableMockNetworkRequestsAndDropEventsMode$lambda$23$lambda$21();
                                }
                            }, 6, (Object) null);
                        } else {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) Braze.INSTANCE, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: C2.e2
                                public final Object invoke() {
                                    return Braze.Companion.enableMockNetworkRequestsAndDropEventsMode$lambda$23$lambda$22();
                                }
                            }, 6, (Object) null);
                            Braze.shouldMockNetworkRequestsAndDropEvents = true;
                        }
                        reentrantLock.unlock();
                        return true;
                    }
                    G g5 = G.a;
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.f2
                public final Object invoke() {
                    return Braze.Companion.enableMockNetworkRequestsAndDropEventsMode$lambda$24();
                }
            }, 6, (Object) null);
            return false;
        }

        public final Uri getApiEndpoint(Uri brazeEndpoint) {
            kotlin.jvm.internal.t.f(brazeEndpoint, "brazeEndpoint");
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
                    } catch (Exception e5) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) Braze.INSTANCE, BrazeLogger.Priority.W, (Throwable) e5, false, new Ka.a() { // from class: C2.X1
                            public final Object invoke() {
                                return Braze.Companion.getApiEndpoint$lambda$14$lambda$13$lambda$12();
                            }
                        }, 4, (Object) null);
                    }
                }
                reentrantLock.unlock();
                return brazeEndpoint;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final String getConfiguredApiKey(BrazeConfigurationProvider configurationProvider) throws NoWhenBranchMatchedException {
            kotlin.jvm.internal.t.f(configurationProvider, "configurationProvider");
            try {
                return configurationProvider.getBrazeApiKey().f14797a;
            } catch (Exception e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: C2.Y1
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

        public final t0 getDelayedInitializationProvider$android_sdk_base_release() {
            return Braze.delayedInitializationProvider;
        }

        public final Braze getInstance(Context context) {
            kotlin.jvm.internal.t.f(context, "context");
            if (shouldAllowSingletonInitialization()) {
                ReentrantLock reentrantLock = Braze.brazeClassLock;
                reentrantLock.lock();
                try {
                    Companion companion = Braze.INSTANCE;
                    if (companion.shouldAllowSingletonInitialization()) {
                        if (companion.getStaticExternalIEventMessenger$android_sdk_base_release() == null) {
                            companion.setStaticExternalIEventMessenger$android_sdk_base_release(new d(new v2(context), new t0(context), false));
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) companion, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: C2.S1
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
                    G g5 = G.a;
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            Braze braze2 = Braze.instance;
            kotlin.jvm.internal.t.d(braze2, "null cannot be cast to non-null type com.braze.Braze");
            return braze2;
        }

        public final boolean getOutboundNetworkRequestsOffline() {
            return Braze.areOutboundNetworkRequestsOffline;
        }

        public final v2 getSdkEnablementProvider$android_sdk_base_release() {
            return Braze.sdkEnablementProvider;
        }

        public final e getStaticExternalIEventMessenger$android_sdk_base_release() {
            return Braze.staticExternalIEventMessenger;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final boolean isDelayedInitializationEnabled() throws NoWhenBranchMatchedException {
            t0 delayedInitializationProvider$android_sdk_base_release = getDelayedInitializationProvider$android_sdk_base_release();
            if (delayedInitializationProvider$android_sdk_base_release == null) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: C2.i2
                    public final Object invoke() {
                        return Braze.Companion._get_isDelayedInitializationEnabled_$lambda$5();
                    }
                }, 7, (Object) null);
                return false;
            }
            boolean zC = delayedInitializationProvider$android_sdk_base_release.c();
            if (zC) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.T1
                    public final Object invoke() {
                        return Braze.Companion._get_isDelayedInitializationEnabled_$lambda$6();
                    }
                }, 6, (Object) null);
            }
            return zC;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final boolean isDisabled() throws NoWhenBranchMatchedException {
            v2 sdkEnablementProvider$android_sdk_base_release = getSdkEnablementProvider$android_sdk_base_release();
            if (sdkEnablementProvider$android_sdk_base_release == null) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: C2.U1
                    public final Object invoke() {
                        return Braze.Companion._get_isDisabled_$lambda$2();
                    }
                }, 7, (Object) null);
                return false;
            }
            Braze braze = Braze.instance;
            if (braze != null && kotlin.jvm.internal.t.a(Boolean.FALSE, braze.getIsApiKeyPresent())) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.V1
                    public final Object invoke() {
                        return Braze.Companion._get_isDisabled_$lambda$3();
                    }
                }, 6, (Object) null);
                return true;
            }
            boolean zA = sdkEnablementProvider$android_sdk_base_release.a();
            if (zA) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.W1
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
        public final void requestTriggersIfInAppMessageTestPush$android_sdk_base_release(Intent intent, m0 brazeManager) throws NoWhenBranchMatchedException {
            kotlin.jvm.internal.t.f(intent, "intent");
            kotlin.jvm.internal.t.f(brazeManager, "brazeManager");
            String stringExtra = intent.getStringExtra("ab_push_fetch_test_triggers_key");
            if (stringExtra == null || !kotlin.jvm.internal.t.a(stringExtra, "true")) {
                return;
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: C2.Z1
                public final Object invoke() {
                    return Braze.Companion.requestTriggersIfInAppMessageTestPush$lambda$47();
                }
            }, 6, (Object) null);
            j jVar = new j();
            jVar.f14827b = Boolean.TRUE;
            ((r) brazeManager).a(jVar);
        }

        public final void setConfiguredCustomEndpoint$android_sdk_base_release(final String configuredCustomEndpoint) {
            ReentrantLock reentrantLock = Braze.endpointProviderLock;
            reentrantLock.lock();
            try {
                Braze.INSTANCE.setEndpointProvider(new IBrazeEndpointProvider() { // from class: C2.g2
                    @Override // com.braze.IBrazeEndpointProvider
                    public final Uri getApiEndpoint(Uri uri) {
                        return Braze.Companion.setConfiguredCustomEndpoint$lambda$43$lambda$42(configuredCustomEndpoint, uri);
                    }
                });
                G g5 = G.a;
            } finally {
                reentrantLock.unlock();
            }
        }

        public final void setDelayedInitializationProvider$android_sdk_base_release(t0 t0Var) {
            Braze.delayedInitializationProvider = t0Var;
        }

        public final void setEndpointProvider(IBrazeEndpointProvider endpointProvider) {
            ReentrantLock reentrantLock = Braze.endpointProviderLock;
            reentrantLock.lock();
            try {
                Braze.endpointProvider = endpointProvider;
                G g5 = G.a;
            } finally {
                reentrantLock.unlock();
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void setOutboundNetworkRequestsOffline(final boolean z4) throws NoWhenBranchMatchedException {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: C2.h2
                public final Object invoke() {
                    return Braze.Companion._set_outboundNetworkRequestsOffline_$lambda$0(z4);
                }
            }, 6, (Object) null);
            ReentrantLock reentrantLock = Braze.brazeClassLock;
            reentrantLock.lock();
            try {
                Braze.areOutboundNetworkRequestsOffline = z4;
                Braze braze = Braze.instance;
                if (braze != null) {
                    braze.setSyncPolicyOfflineStatus(z4);
                    G g5 = G.a;
                }
            } finally {
                reentrantLock.unlock();
            }
        }

        public final void setSdkEnablementProvider$android_sdk_base_release(v2 v2Var) {
            Braze.sdkEnablementProvider = v2Var;
        }

        public final void setStaticExternalIEventMessenger$android_sdk_base_release(e eVar) {
            Braze.staticExternalIEventMessenger = eVar;
        }

        private Companion() {
        }

        public final t0 getDelayedInitializationProvider$android_sdk_base_release(Context context) {
            kotlin.jvm.internal.t.f(context, "context");
            t0 delayedInitializationProvider$android_sdk_base_release = getDelayedInitializationProvider$android_sdk_base_release();
            if (delayedInitializationProvider$android_sdk_base_release != null) {
                return delayedInitializationProvider$android_sdk_base_release;
            }
            t0 t0Var = new t0(context);
            setDelayedInitializationProvider$android_sdk_base_release(t0Var);
            return t0Var;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0060  */
    public Braze(final Context context) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(context, "context");
        Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.t.e(applicationContext, "getApplicationContext(...)");
        this.imageLoader = new DefaultBrazeImageLoader(applicationContext);
        final long jNanoTime = System.nanoTime();
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: C2.h0
            public final Object invoke() {
                return Braze._init_$lambda$0();
            }
        }, 7, (Object) null);
        this.applicationContext = context.getApplicationContext();
        final String str = Build.MODEL;
        if (str != null) {
            Set<String> set = KNOWN_APP_CRAWLER_DEVICE_MODELS;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.t.e(lowerCase, "toLowerCase(...)");
            if (set.contains(lowerCase)) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: C2.s0
                    public final Object invoke() {
                        return Braze.p(str);
                    }
                }, 6, (Object) null);
                INSTANCE.enableMockNetworkRequestsAndDropEventsMode();
            }
        }
        e eVar = staticExternalIEventMessenger;
        this.externalIEventMessenger = eVar == null ? new d(new v2(this.applicationContext), new t0(this.applicationContext), false) : eVar;
        run$android_sdk_base_release(new Ka.a() { // from class: C2.D0
            public final Object invoke() {
                return Braze._init_$lambda$3();
            }
        }, false, false, false, new Ka.a() { // from class: C2.O0
            public final Object invoke() {
                return Braze._init_$lambda$27(this.f425a, context);
            }
        });
        final long jNanoTime2 = System.nanoTime();
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: C2.Z0
            public final Object invoke() {
                return Braze._init_$lambda$28(jNanoTime2, jNanoTime);
            }
        }, 7, (Object) null);
    }

    public static String A() {
        return "Firebase Cloud Messaging found. Setting up Firebase Cloud Messaging.";
    }

    public static String B() {
        return "Failed to setup pre SDK tasks";
    }

    public static String N() {
        return "***************************************************************************************";
    }

    public static String N1() {
        return "Firebase Cloud Messaging requirements not met. Braze will not register for Firebase Cloud Messaging.";
    }

    public static String R0() {
        return "Starting up a new user dependency manager";
    }

    public static String S() {
        return "**                             instead of an SDK endpoint                            **";
    }

    public static String W() {
        return "***************************************************************************************";
    }

    public static String Y0() {
        return "**                                                                                   **";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$0() {
        return "Braze SDK Initializing";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G _init_$lambda$27(Braze braze, Context context) throws NoWhenBranchMatchedException {
        Braze braze2;
        com.braze.configuration.e eVar;
        Braze braze3;
        braze.applyPendingRuntimeConfiguration$android_sdk_base_release();
        braze.setConfigurationProvider$android_sdk_base_release(new BrazeConfigurationProvider(braze.applicationContext));
        Companion companion = INSTANCE;
        String configuredApiKey = companion.getConfiguredApiKey(braze.getConfigurationProvider$android_sdk_base_release());
        braze.isApiKeyPresent = Boolean.valueOf(!(configuredApiKey == null || Ua.s.i0(configuredApiKey)));
        t0 delayedInitializationProvider$android_sdk_base_release = companion.getDelayedInitializationProvider$android_sdk_base_release(braze.applicationContext);
        BrazeConfigurationProvider configurationProvider$android_sdk_base_release = braze.getConfigurationProvider$android_sdk_base_release();
        delayedInitializationProvider$android_sdk_base_release.getClass();
        kotlin.jvm.internal.t.f(configurationProvider$android_sdk_base_release, "configurationProvider");
        s0 s0Var = delayedInitializationProvider$android_sdk_base_release.f15300a;
        DataStoreKey dataStoreKey = DataStoreKey.DELAYED_INIT_SET_DURING_RUNTIME_FLAG;
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = s0Var.readBoolean(dataStoreKey, bool);
        Boolean bool3 = Boolean.TRUE;
        if (!kotlin.jvm.internal.t.a(bool2, bool3) && configurationProvider$android_sdk_base_release.isDelayedInitializationEnabled()) {
            delayedInitializationProvider$android_sdk_base_release.b(true);
        }
        if (!kotlin.jvm.internal.t.a(delayedInitializationProvider$android_sdk_base_release.f15300a.readBoolean(dataStoreKey, bool), bool3)) {
            delayedInitializationProvider$android_sdk_base_release.c(configurationProvider$android_sdk_base_release.getDelayedInitializationAnalyticsBehavior());
        }
        BrazeLogger.setInitialLogLevelFromConfiguration(braze.getConfigurationProvider$android_sdk_base_release().getLoggerInitialLogLevel());
        BrazeLogger.checkForSystemLogLevelProperty$default(false, 1, null);
        if (companion.getSdkEnablementProvider(context).a() || companion.isDelayedInitializationEnabled()) {
            companion.setOutboundNetworkRequestsOffline(true);
        }
        String str = braze.getConfigurationProvider$android_sdk_base_release().getBrazeApiKey().f14797a;
        braze.setPushDeliveryManager$android_sdk_base_release(new v0(braze.applicationContext, str));
        braze.setDeviceIdProvider$android_sdk_base_release(new y(braze.applicationContext, str));
        braze.offlineUserStorageProvider = new com.braze.configuration.e(braze.applicationContext);
        braze.setRegistrationDataProvider$android_sdk_base_release(new z0(braze.applicationContext, braze.getConfigurationProvider$android_sdk_base_release()));
        String customEndpoint = braze.getConfigurationProvider$android_sdk_base_release().getCustomEndpoint();
        if (customEndpoint != null && !Ua.s.i0(customEndpoint)) {
            if (ValidationUtils.isInvalidCustomEndpoint$android_sdk_base_release(braze.getConfigurationProvider$android_sdk_base_release().getCustomEndpoint())) {
                BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
                BrazeLogger.Priority priority = BrazeLogger.Priority.W;
                BrazeLogger.brazelog$default(brazeLogger, (Object) braze, priority, (Throwable) null, false, new Ka.a() { // from class: C2.Q0
                    public final Object invoke() {
                        return Braze.W();
                    }
                }, 6, (Object) null);
                BrazeLogger.brazelog$default(brazeLogger, (Object) braze, priority, (Throwable) null, false, new Ka.a() { // from class: C2.c1
                    public final Object invoke() {
                        return Braze.f1();
                    }
                }, 6, (Object) null);
                BrazeLogger.brazelog$default(brazeLogger, (Object) braze, priority, (Throwable) null, false, new Ka.a() { // from class: C2.f1
                    public final Object invoke() {
                        return Braze.r1();
                    }
                }, 6, (Object) null);
                BrazeLogger.brazelog$default(brazeLogger, (Object) braze, priority, (Throwable) null, false, new Ka.a() { // from class: C2.g1
                    public final Object invoke() {
                        return Braze.Y0();
                    }
                }, 6, (Object) null);
                BrazeLogger.brazelog$default(brazeLogger, (Object) braze, priority, (Throwable) null, false, new Ka.a() { // from class: C2.h1
                    public final Object invoke() {
                        return Braze.v();
                    }
                }, 6, (Object) null);
                BrazeLogger.brazelog$default(brazeLogger, (Object) braze, priority, (Throwable) null, false, new Ka.a() { // from class: C2.i1
                    public final Object invoke() {
                        return Braze.S();
                    }
                }, 6, (Object) null);
                BrazeLogger.brazelog$default(brazeLogger, (Object) braze, priority, (Throwable) null, false, new Ka.a() { // from class: C2.j1
                    public final Object invoke() {
                        return Braze.q0();
                    }
                }, 6, (Object) null);
                BrazeLogger.brazelog$default(brazeLogger, (Object) braze, priority, (Throwable) null, false, new Ka.a() { // from class: C2.l1
                    public final Object invoke() {
                        return Braze.f0();
                    }
                }, 6, (Object) null);
                BrazeLogger.brazelog$default(brazeLogger, (Object) braze, priority, (Throwable) null, false, new Ka.a() { // from class: C2.m1
                    public final Object invoke() {
                        return Braze.l1();
                    }
                }, 6, (Object) null);
                BrazeLogger.brazelog$default(brazeLogger, (Object) braze, priority, (Throwable) null, false, new Ka.a() { // from class: C2.n1
                    public final Object invoke() {
                        return Braze.x();
                    }
                }, 6, (Object) null);
                BrazeLogger.brazelog$default(brazeLogger, (Object) braze, priority, (Throwable) null, false, new Ka.a() { // from class: C2.R0
                    public final Object invoke() {
                        return Braze.N();
                    }
                }, 6, (Object) null);
            }
            companion.setConfiguredCustomEndpoint$android_sdk_base_release(braze.getConfigurationProvider$android_sdk_base_release().getCustomEndpoint());
        }
        try {
            if (braze.getConfigurationProvider$android_sdk_base_release().isFirebaseCloudMessagingRegistrationEnabled()) {
                com.braze.managers.l0 l0Var = new com.braze.managers.l0(context, braze.getRegistrationDataProvider$android_sdk_base_release());
                if (l0Var.a()) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: C2.S0
                        public final Object invoke() {
                            return Braze.A();
                        }
                    }, 6, (Object) null);
                    String firebaseCloudMessagingSenderIdKey = braze.getConfigurationProvider$android_sdk_base_release().getFirebaseCloudMessagingSenderIdKey();
                    if (firebaseCloudMessagingSenderIdKey != null) {
                        l0Var.a(firebaseCloudMessagingSenderIdKey);
                    }
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.T0
                        public final Object invoke() {
                            return Braze.N1();
                        }
                    }, 6, (Object) null);
                }
                braze3 = braze;
            } else {
                braze3 = braze;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze3, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: C2.U0
                    public final Object invoke() {
                        return Braze.z0();
                    }
                }, 6, (Object) null);
            }
            if (braze3.getConfigurationProvider$android_sdk_base_release().isAdmMessagingRegistrationEnabled()) {
                com.braze.managers.b bVar = c.f14574c;
                Context context2 = braze3.applicationContext;
                kotlin.jvm.internal.t.f(context2, "context");
                if (bVar.a() && bVar.a(context2)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze3, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: C2.V0
                        public final Object invoke() {
                            return Braze.c0();
                        }
                    }, 6, (Object) null);
                    new c(braze3.applicationContext, braze3.getRegistrationDataProvider$android_sdk_base_release()).a();
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze3, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.W0
                        public final Object invoke() {
                            return Braze.y();
                        }
                    }, 6, (Object) null);
                }
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: C2.X0
                    public final Object invoke() {
                        return Braze.t1();
                    }
                }, 6, (Object) null);
            }
            braze.verifyProperSdkSetup();
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: C2.Y0
                public final Object invoke() {
                    return Braze.B();
                }
            }, 4, (Object) null);
        }
        BrazeLogger brazeLogger2 = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority2 = BrazeLogger.Priority.V;
        BrazeLogger.brazelog$default(brazeLogger2, (Object) braze, priority2, (Throwable) null, false, new Ka.a() { // from class: C2.a1
            public final Object invoke() {
                return Braze.R0();
            }
        }, 6, (Object) null);
        try {
            Context context3 = braze.applicationContext;
            com.braze.configuration.e eVar2 = braze.offlineUserStorageProvider;
            if (eVar2 == null) {
                kotlin.jvm.internal.t.w("offlineUserStorageProvider");
                eVar = null;
            } else {
                eVar = eVar2;
            }
            braze.setUserSpecificMemberVariablesAndStartDispatch(new j1(context3, eVar, braze.getConfigurationProvider$android_sdk_base_release(), braze.externalIEventMessenger, braze.getDeviceIdProvider$android_sdk_base_release(), braze.getRegistrationDataProvider$android_sdk_base_release(), braze.getPushDeliveryManager$android_sdk_base_release(), shouldMockNetworkRequestsAndDropEvents, areOutboundNetworkRequestsOffline, braze.getDeviceDataProvider(), shouldRequestFrameworkListenToNetworkUpdates));
            BrazeLogger.brazelog$default(brazeLogger2, (Object) braze, priority2, (Throwable) null, false, new Ka.a() { // from class: C2.b1
                public final Object invoke() {
                    return Braze.n1();
                }
            }, 6, (Object) null);
            braze2 = braze;
        } catch (Exception e6) {
            braze2 = braze;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze2, BrazeLogger.Priority.E, (Throwable) e6, false, new Ka.a() { // from class: C2.d1
                public final Object invoke() {
                    return Braze.w1();
                }
            }, 4, (Object) null);
            braze2.publishError(e6);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze2, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: C2.e1
            public final Object invoke() {
                return Braze.w();
            }
        }, 6, (Object) null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$28(long j5, long j6) {
        long j7 = j5 - j6;
        return "Braze SDK loaded in " + TimeUnit.MILLISECONDS.convert(j7, TimeUnit.NANOSECONDS) + " ms / " + j7 + " nanos";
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
    public static final G _set_registeredPushToken_$lambda$36(Braze braze, final String str) throws NoWhenBranchMatchedException {
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority = BrazeLogger.Priority.I;
        BrazeLogger.brazelog$default(brazeLogger, (Object) braze, priority, (Throwable) null, false, new Ka.a() { // from class: C2.O
            public final Object invoke() {
                return Braze._set_registeredPushToken_$lambda$36$lambda$33(str);
            }
        }, 6, (Object) null);
        if (str == null || Ua.s.i0(str)) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) braze, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.Q
                public final Object invoke() {
                    return Braze._set_registeredPushToken_$lambda$36$lambda$34();
                }
            }, 6, (Object) null);
            return G.a;
        }
        if (kotlin.jvm.internal.t.a(((z0) braze.getRegistrationDataProvider$android_sdk_base_release()).b(), str)) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) braze, priority, (Throwable) null, false, new Ka.a() { // from class: C2.P
                public final Object invoke() {
                    return Braze._set_registeredPushToken_$lambda$36$lambda$35(str);
                }
            }, 6, (Object) null);
            return G.a;
        }
        ((z0) braze.getRegistrationDataProvider$android_sdk_base_release()).a(str);
        com.braze.storage.v0 v0Var = ((j1) braze.getUdm$android_sdk_base_release()).f14654m;
        if (v0Var == null) {
            kotlin.jvm.internal.t.w("deviceCache");
            v0Var = null;
        }
        v0Var.e();
        braze.requestImmediateDataFlush();
        return G.a;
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final String addSerializedCardJsonToStorage$lambda$168(String str, String str2) {
        return "Failed to update ContentCard storage provider with single card update. User id: " + str + " Serialized json: " + str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G addSerializedCardJsonToStorage$lambda$170(final String str, Braze braze, final String str2) throws NoWhenBranchMatchedException {
        if (Ua.s.i0(str)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.U
                public final Object invoke() {
                    return Braze.addSerializedCardJsonToStorage$lambda$170$lambda$169(str2, str);
                }
            }, 6, (Object) null);
            return G.a;
        }
        ((j1) braze.getUdm$android_sdk_base_release()).f14638D.a(new com.braze.models.response.c(str), str2);
        ((d) braze.externalIEventMessenger).b(((j1) braze.getUdm$android_sdk_base_release()).f14638D.a(true, (Long) null), ContentCardsUpdatedEvent.class);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String addSerializedCardJsonToStorage$lambda$170$lambda$169(String str, String str2) {
        return "Cannot add null or blank card json to storage. Returning. User id: " + str + " Serialized json: " + str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String addSingleSynchronousSubscription$lambda$125(Class cls) {
        return "Failed to add synchronous subscriber for class: " + cls;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String applyPendingRuntimeConfiguration$lambda$188$lambda$185() {
        return "Applying any pending runtime configuration values";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String applyPendingRuntimeConfiguration$lambda$188$lambda$186() {
        return "Clearing config values";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String applyPendingRuntimeConfiguration$lambda$188$lambda$187(BrazeConfig brazeConfig) {
        return "Setting pending config object: " + brazeConfig;
    }

    public static String c0() {
        return "Amazon Device Messaging found. Setting up Amazon Device Messaging";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String changeUser$lambda$130(String str) {
        return "Failed to set external id to: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G changeUser$lambda$137(final String str, Braze braze, final String str2) throws NoWhenBranchMatchedException {
        com.braze.configuration.e eVar;
        if (str == null || str.length() == 0) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.F1
                public final Object invoke() {
                    return Braze.changeUser$lambda$137$lambda$131();
                }
            }, 6, (Object) null);
            return G.a;
        }
        if (StringUtils.getByteSize(str) > 997) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.A1
                public final Object invoke() {
                    return Braze.changeUser$lambda$137$lambda$132(str);
                }
            }, 6, (Object) null);
            return G.a;
        }
        BrazeUser brazeUser = braze.brazeUser;
        if (brazeUser == null) {
            kotlin.jvm.internal.t.w("brazeUser");
            brazeUser = null;
        }
        final String userId = brazeUser.getUserId();
        if (kotlin.jvm.internal.t.a(userId, str)) {
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeLogger.brazelog$default(brazeLogger, (Object) braze, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: C2.B1
                public final Object invoke() {
                    return Braze.changeUser$lambda$137$lambda$133(str);
                }
            }, 6, (Object) null);
            if (str2 != null && !Ua.s.i0(str2)) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) braze, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: C2.C1
                    public final Object invoke() {
                        return Braze.changeUser$lambda$137$lambda$134(str2);
                    }
                }, 7, (Object) null);
                ((j1) braze.getUdm$android_sdk_base_release()).f14663v.b(str2);
            }
        } else {
            BrazeLogger brazeLogger2 = BrazeLogger.INSTANCE;
            BrazeLogger.brazelog$default(brazeLogger2, (Object) braze, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: C2.D1
                public final Object invoke() {
                    return Braze.changeUser$lambda$137$lambda$135(userId, str);
                }
            }, 6, (Object) null);
            d dVar = ((j1) braze.getUdm$android_sdk_base_release()).f14655n;
            ReentrantLock reentrantLock = dVar.f14442h;
            reentrantLock.lock();
            try {
                reentrantLock.unlock();
                y0 y0Var = ((j1) braze.getUdm$android_sdk_base_release()).f14662u;
                y0Var.f14759b.clearData(DataStoreKey.PUSH_MAX_CAMPAIGNS);
                y0Var.f14759b.clearData(DataStoreKey.PUSH_MAX_LAST_UPDATE);
                ((j1) braze.getUdm$android_sdk_base_release()).f14666y.d();
                ((j1) braze.getUdm$android_sdk_base_release()).f14657p.a();
                com.braze.configuration.e eVar2 = braze.offlineUserStorageProvider;
                if (eVar2 == null) {
                    kotlin.jvm.internal.t.w("offlineUserStorageProvider");
                    eVar2 = null;
                }
                eVar2.b(str);
                r0 udm$android_sdk_base_release = braze.getUdm$android_sdk_base_release();
                Context context = braze.applicationContext;
                com.braze.configuration.e eVar3 = braze.offlineUserStorageProvider;
                if (eVar3 == null) {
                    kotlin.jvm.internal.t.w("offlineUserStorageProvider");
                    eVar = null;
                } else {
                    eVar = eVar3;
                }
                braze.setUserSpecificMemberVariablesAndStartDispatch(new j1(context, eVar, braze.getConfigurationProvider$android_sdk_base_release(), braze.externalIEventMessenger, braze.getDeviceIdProvider$android_sdk_base_release(), braze.getRegistrationDataProvider$android_sdk_base_release(), braze.getPushDeliveryManager$android_sdk_base_release(), shouldMockNetworkRequestsAndDropEvents, areOutboundNetworkRequestsOffline, braze.getDeviceDataProvider(), shouldRequestFrameworkListenToNetworkUpdates));
                if (str2 != null && !Ua.s.i0(str2)) {
                    BrazeLogger.brazelog$default(brazeLogger2, (Object) braze, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: C2.E1
                        public final Object invoke() {
                            return Braze.changeUser$lambda$137$lambda$136(str2);
                        }
                    }, 7, (Object) null);
                    ((j1) braze.getUdm$android_sdk_base_release()).f14663v.b(str2);
                }
                ((j1) braze.getUdm$android_sdk_base_release()).d().j();
                ((j1) braze.getUdm$android_sdk_base_release()).f14666y.l();
                j1 j1Var = (j1) udm$android_sdk_base_release;
                j1Var.getClass();
                g.d(BrazeCoroutineScope.INSTANCE, (Ca.i) null, (L) null, new i1(j1Var, null), 3, (Object) null);
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String changeUser$lambda$137$lambda$131() {
        return "userId passed to changeUser was null or empty. The current user will remain the active user.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String changeUser$lambda$137$lambda$132(String str) {
        return "Rejected user id with byte length longer than 997. Not changing user. Input user id: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String changeUser$lambda$137$lambda$133(String str) {
        return "Received request to change current user " + str + " to the same user id. Not changing user.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String changeUser$lambda$137$lambda$134(String str) {
        return "Set sdk auth signature on changeUser call: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String changeUser$lambda$137$lambda$135(String str, String str2) {
        return "Changing current user '" + str + "' to new user '" + str2 + ".'";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String changeUser$lambda$137$lambda$136(String str) {
        return "Set sdk auth signature on changeUser call: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String closeSession$lambda$41() {
        return "Cannot close session with null activity.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String closeSession$lambda$42() {
        return "Failed to close session.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G closeSession$lambda$43(Braze braze, com.braze.managers.a aVar) {
        ((j1) braze.getUdm$android_sdk_base_release()).f14666y.a(aVar);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String deleteRegisteredGeofenceCache$lambda$183() {
        return "Failed to delete registered geofence cache.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G deleteRegisteredGeofenceCache$lambda$184(Braze braze) {
        GeofenceDataStoreProvider geofenceDataStoreProvider = ((j1) braze.getUdm$android_sdk_base_release()).f14667z.getGeofenceDataStoreProvider();
        IBrazeGeofenceApi iBrazeGeofenceApi = new com.braze.location.a(geofenceDataStoreProvider).f14528b;
        if (iBrazeGeofenceApi != null) {
            iBrazeGeofenceApi.deleteRegisteredGeofenceCache(geofenceDataStoreProvider);
        }
        return G.a;
    }

    public static String f0() {
        return "**                                        See                                        **";
    }

    public static String f1() {
        return "**                                                                                   **";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getConfigurationProviderSafe$lambda$216() {
        return "ConfigurationProvider has not been initialized. Constructing a new one.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getCurrentUser$lambda$138() {
        return "Failed to retrieve the current user.";
    }

    private final n0 getDeviceDataProvider() {
        n0 xVar = deviceDataProvider;
        if (xVar == null) {
            xVar = new com.braze.managers.x(this.applicationContext, getConfigurationProvider$android_sdk_base_release());
        }
        deviceDataProvider = xVar;
        return xVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String handleInAppMessageTestPush$lambda$179() {
        return "Error handling test in-app message push";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G handleInAppMessageTestPush$lambda$180(Intent intent, Braze braze) throws NoWhenBranchMatchedException {
        INSTANCE.requestTriggersIfInAppMessageTestPush$android_sdk_base_release(intent, ((j1) braze.getUdm$android_sdk_base_release()).f14666y);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String handleInternalBannerRefresh$lambda$181() {
        return "Error handling banner push refresh";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G handleInternalBannerRefresh$lambda$182(Braze braze) {
        ((j1) braze.getUdm$android_sdk_base_release()).f14637C.a();
        return G.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final boolean isEphemeralEventKey(final String key) throws NoWhenBranchMatchedException {
        if (!getConfigurationProvider$android_sdk_base_release().isEphemeralEventsEnabled()) {
            return false;
        }
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority = BrazeLogger.Priority.V;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: C2.c
            public final Object invoke() {
                return Braze.isEphemeralEventKey$lambda$210();
            }
        }, 6, (Object) null);
        final Set<String> ephemeralEventKeys = getConfigurationProvider$android_sdk_base_release().getEphemeralEventKeys();
        final boolean zContains = ephemeralEventKeys.contains(key);
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: C2.d
            public final Object invoke() {
                return Braze.isEphemeralEventKey$lambda$211(key, ephemeralEventKeys, zContains);
            }
        }, 6, (Object) null);
        return zContains;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String isEphemeralEventKey$lambda$210() {
        return "Ephemeral events enabled";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String isEphemeralEventKey$lambda$211(String str, Set set, boolean z4) {
        return "Checking event key [" + str + "] against ephemeral event list " + set + " and got match?: " + z4;
    }

    public static String l1() {
        return "**  https://www.braze.com/docs/user_guide/administrative/access_braze/sdk_endpoints  **";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logBannerImpression$lambda$96(String str) {
        return "Failed to log a Banner impression for " + str + ".";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logCustomEvent$lambda$44(String str) {
        return "Failed to log custom event: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G logCustomEvent$lambda$50(Braze braze, final String str, BrazeProperties brazeProperties, final BrazeProperties brazeProperties2) throws NoWhenBranchMatchedException {
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority = BrazeLogger.Priority.V;
        BrazeLogger.brazelog$default(brazeLogger, (Object) braze, priority, (Throwable) null, false, new Ka.a() { // from class: C2.G0
            public final Object invoke() {
                return Braze.logCustomEvent$lambda$50$lambda$45(str, brazeProperties2);
            }
        }, 6, (Object) null);
        final N n5 = new N();
        n5.a = str;
        if (!ValidationUtils.isValidLogCustomEventInput(str, ((j1) braze.getUdm$android_sdk_base_release()).f14656o)) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) braze, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.H0
                public final Object invoke() {
                    return Braze.logCustomEvent$lambda$50$lambda$46(n5);
                }
            }, 6, (Object) null);
            return G.a;
        }
        if (brazeProperties != null && brazeProperties.isInvalid()) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) braze, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.I0
                public final Object invoke() {
                    return Braze.logCustomEvent$lambda$50$lambda$47(n5);
                }
            }, 6, (Object) null);
            return G.a;
        }
        String strEnsureBrazeFieldLength = ValidationUtils.ensureBrazeFieldLength((String) n5.a);
        n5.a = strEnsureBrazeFieldLength;
        com.braze.models.k kVarA = com.braze.models.outgoing.event.b.f14798g.a(strEnsureBrazeFieldLength, brazeProperties);
        if (kVarA == null) {
            return G.a;
        }
        BrazeLogger.brazelog$default(brazeLogger, (Object) braze, priority, (Throwable) null, false, new Ka.a() { // from class: C2.J0
            public final Object invoke() {
                return Braze.logCustomEvent$lambda$50$lambda$48(str, brazeProperties2);
            }
        }, 6, (Object) null);
        if (braze.isEphemeralEventKey((String) n5.a) ? ((j1) braze.getUdm$android_sdk_base_release()).f14656o.G() : ((j1) braze.getUdm$android_sdk_base_release()).f14666y.a(kVarA)) {
            ((j1) braze.getUdm$android_sdk_base_release()).f14641G.a((com.braze.triggers.events.i) new com.braze.triggers.events.a((String) n5.a, brazeProperties, kVarA));
        } else {
            BrazeLogger.brazelog$default(brazeLogger, (Object) braze, priority, (Throwable) null, false, new Ka.a() { // from class: C2.K0
                public final Object invoke() {
                    return Braze.logCustomEvent$lambda$50$lambda$49(n5);
                }
            }, 6, (Object) null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logCustomEvent$lambda$50$lambda$45(String str, BrazeProperties brazeProperties) {
        return "Called logCustomEvent for custom event " + str + " and properties " + brazeProperties;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logCustomEvent$lambda$50$lambda$46(N n5) {
        return "Logged custom event with name " + n5.a + " was invalid. Not logging custom event to Braze.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logCustomEvent$lambda$50$lambda$47(N n5) {
        return "Custom event with name " + n5.a + " logged with invalid properties. Not logging custom event to Braze.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logCustomEvent$lambda$50$lambda$48(String str, BrazeProperties brazeProperties) {
        return "Logging custom event " + str + " and properties " + brazeProperties;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logCustomEvent$lambda$50$lambda$49(N n5) {
        return "Not passing event with name " + n5.a + " to trigger manager";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logLocationRecordedEventFromLocationUpdate$lambda$171() {
        return "Failed to log location recorded event.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G logLocationRecordedEventFromLocationUpdate$lambda$174(Braze braze, IBrazeLocation iBrazeLocation) throws NoWhenBranchMatchedException {
        if (!braze.getConfigurationProvider$android_sdk_base_release().isAutomaticLocationCollectionEnabled()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: C2.S
                public final Object invoke() {
                    return Braze.logLocationRecordedEventFromLocationUpdate$lambda$174$lambda$172();
                }
            }, 6, (Object) null);
            return G.a;
        }
        com.braze.models.k kVarA = com.braze.models.outgoing.event.b.f14798g.a(iBrazeLocation);
        if (kVarA != null) {
            ((j1) braze.getUdm$android_sdk_base_release()).f14666y.a(kVarA);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logLocationRecordedEventFromLocationUpdate$lambda$174$lambda$172() {
        return "Automatic location collection is disabled. Not logging location recorded event.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logPurchase$lambda$51(String str) {
        return "Failed to log purchase event of: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G logPurchase$lambda$54(String str, String str2, BigDecimal bigDecimal, int i5, Braze braze, BrazeProperties brazeProperties) throws NoWhenBranchMatchedException {
        if (!ValidationUtils.isValidLogPurchaseInput(str, str2, bigDecimal, i5, ((j1) braze.getUdm$android_sdk_base_release()).f14656o)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.X
                public final Object invoke() {
                    return Braze.logPurchase$lambda$54$lambda$52();
                }
            }, 6, (Object) null);
            return G.a;
        }
        if (brazeProperties != null && brazeProperties.isInvalid()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.Y
                public final Object invoke() {
                    return Braze.logPurchase$lambda$54$lambda$53();
                }
            }, 6, (Object) null);
            return G.a;
        }
        String strEnsureBrazeFieldLength = ValidationUtils.ensureBrazeFieldLength(str);
        com.braze.models.outgoing.event.a aVar = com.braze.models.outgoing.event.b.f14798g;
        kotlin.jvm.internal.t.c(str2);
        kotlin.jvm.internal.t.c(bigDecimal);
        com.braze.models.k kVarA = aVar.a(strEnsureBrazeFieldLength, str2, bigDecimal, i5, brazeProperties);
        if (kVarA == null) {
            return G.a;
        }
        if (((j1) braze.getUdm$android_sdk_base_release()).f14666y.a(kVarA)) {
            ((j1) braze.getUdm$android_sdk_base_release()).f14641G.a((com.braze.triggers.events.i) new f(strEnsureBrazeFieldLength, brazeProperties, kVarA));
        }
        return G.a;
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
    public static final String logPushDelivery$lambda$193(String str) {
        return "Error logging Push Delivery " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G logPushDelivery$lambda$194(Braze braze, String str, long j5) throws NoWhenBranchMatchedException {
        ((j1) braze.getUdm$android_sdk_base_release()).f14666y.a(str);
        braze.schedulePushDelivery$android_sdk_base_release(j5);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logPushMaxCampaign$lambda$199() {
        return "Failed to log push max campaign";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G logPushMaxCampaign$lambda$200(Braze braze, String str) {
        ((j1) braze.getUdm$android_sdk_base_release()).f14666y.c(str);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logPushNotificationActionClicked$lambda$63() {
        return "Failed to log push notification action clicked.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G logPushNotificationActionClicked$lambda$67(String str, Braze braze, String str2, String str3) throws JSONException, NoWhenBranchMatchedException {
        if (str == null || Ua.s.i0(str)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.B
                public final Object invoke() {
                    return Braze.logPushNotificationActionClicked$lambda$67$lambda$64();
                }
            }, 6, (Object) null);
            return G.a;
        }
        if (str2 == null || Ua.s.i0(str2)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.A
                public final Object invoke() {
                    return Braze.logPushNotificationActionClicked$lambda$67$lambda$65();
                }
            }, 6, (Object) null);
            return G.a;
        }
        if (str3 == null || Ua.s.i0(str3)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.z
                public final Object invoke() {
                    return Braze.logPushNotificationActionClicked$lambda$67$lambda$66();
                }
            }, 6, (Object) null);
            return G.a;
        }
        int i5 = com.braze.models.outgoing.event.push.a.f14806j;
        kotlin.jvm.internal.t.f(str, "campaignId");
        kotlin.jvm.internal.t.f(str2, "actionId");
        kotlin.jvm.internal.t.f(str3, "actionType");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cid", str);
        jSONObject.put("a", str2);
        com.braze.enums.c cVar = com.braze.enums.d.f14367b;
        com.braze.models.outgoing.event.push.a aVar = new com.braze.models.outgoing.event.push.a(jSONObject, str3);
        Companion companion = INSTANCE;
        if (companion.isDelayedInitializationEnabled()) {
            companion.getDelayedInitializationProvider$android_sdk_base_release(braze.applicationContext).a(aVar);
            return G.a;
        }
        ((j1) braze.getUdm$android_sdk_base_release()).f14666y.a(aVar);
        return G.a;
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
    public static final G logPushNotificationOpened$lambda$62(Intent intent, Braze braze) throws JSONException, NoWhenBranchMatchedException {
        if (intent == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: C2.n
                public final Object invoke() {
                    return Braze.logPushNotificationOpened$lambda$62$lambda$59();
                }
            }, 6, (Object) null);
            return G.a;
        }
        final String stringExtra = intent.getStringExtra("cid");
        if (stringExtra == null || Ua.s.i0(stringExtra)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: C2.p
                public final Object invoke() {
                    return Braze.logPushNotificationOpened$lambda$62$lambda$61();
                }
            }, 6, (Object) null);
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: C2.o
                public final Object invoke() {
                    return Braze.logPushNotificationOpened$lambda$62$lambda$60(stringExtra);
                }
            }, 6, (Object) null);
            int i5 = com.braze.models.outgoing.event.push.c.f14808j;
            kotlin.jvm.internal.t.f(stringExtra, "campaignId");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cid", stringExtra);
            com.braze.enums.c cVar = com.braze.enums.d.f14367b;
            com.braze.models.outgoing.event.push.c cVar2 = new com.braze.models.outgoing.event.push.c(jSONObject);
            Companion companion = INSTANCE;
            if (companion.isDelayedInitializationEnabled()) {
                companion.getDelayedInitializationProvider$android_sdk_base_release(braze.applicationContext).a(cVar2);
                return G.a;
            }
            ((j1) braze.getUdm$android_sdk_base_release()).f14666y.a(cVar2);
        }
        INSTANCE.requestTriggersIfInAppMessageTestPush$android_sdk_base_release(intent, ((j1) braze.getUdm$android_sdk_base_release()).f14666y);
        return G.a;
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
    public static final G logPushStoryPageClicked$lambda$71(String str, String str2, Braze braze) throws NoWhenBranchMatchedException {
        if (!ValidationUtils.isValidPushStoryClickInput(str, str2)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.s
                public final Object invoke() {
                    return Braze.logPushStoryPageClicked$lambda$71$lambda$69();
                }
            }, 6, (Object) null);
            return G.a;
        }
        com.braze.models.outgoing.event.a aVar = com.braze.models.outgoing.event.b.f14798g;
        kotlin.jvm.internal.t.c(str);
        kotlin.jvm.internal.t.c(str2);
        com.braze.models.k kVarO = aVar.o(str, str2);
        if (kVarO != null) {
            Companion companion = INSTANCE;
            if (companion.isDelayedInitializationEnabled()) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: C2.t
                    public final Object invoke() {
                        return Braze.logPushStoryPageClicked$lambda$71$lambda$70();
                    }
                }, 7, (Object) null);
                companion.getDelayedInitializationProvider$android_sdk_base_release(braze.applicationContext).a(kVarO);
                return G.a;
            }
            ((j1) braze.getUdm$android_sdk_base_release()).f14666y.a(kVarO);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logPushStoryPageClicked$lambda$71$lambda$69() {
        return "Push story page click input was invalid. Not logging in-app purchase to Braze.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String logPushStoryPageClicked$lambda$71$lambda$70() {
        return "Enqueuing push story page click to delayed init provider";
    }

    public static String n1() {
        return "Finished UserDependencyManager creation.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String openSession$lambda$38() {
        return "Cannot open session with null activity.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String openSession$lambda$39() {
        return "Failed to open session.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G openSession$lambda$40(Braze braze, com.braze.managers.a aVar) {
        ((j1) braze.getUdm$android_sdk_base_release()).f14666y.b(aVar);
        return G.a;
    }

    public static String p(String str) {
        return "Device build model matches a known crawler. Enabling mock network request mode. Device it: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String performPushDeliveryFlush$lambda$197() {
        return "Failed to flush push delivery events";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G performPushDeliveryFlush$lambda$198(Braze braze) {
        ((j1) braze.getUdm$android_sdk_base_release()).f14666y.a(0L);
        return G.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void publishError(final Throwable throwable) throws NoWhenBranchMatchedException {
        if (this.udm == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, throwable, false, new Ka.a() { // from class: C2.N0
                public final Object invoke() {
                    return Braze.publishError$lambda$205();
                }
            }, 4, (Object) null);
            return;
        }
        try {
            ((j1) getUdm$android_sdk_base_release()).f14655n.b(throwable, Throwable.class);
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: C2.P0
                public final Object invoke() {
                    return Braze.publishError$lambda$206(throwable);
                }
            }, 4, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String publishError$lambda$205() {
        return "User dependency manager is uninitialized. Not publishing error.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String publishError$lambda$206(Throwable th) {
        return "Failed to log throwable: " + th;
    }

    public static String q0() {
        return "**                Replace \"rest\" with \"sdk\" in your configuration                    **";
    }

    public static String r1() {
        return "**                                   !! WARNING !!                                   **";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String recordGeofenceTransition$lambda$161() {
        return "Failed to post geofence report.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G recordGeofenceTransition$lambda$162(String str, GeofenceTransitionType geofenceTransitionType, Braze braze) {
        if (str == null || Ua.s.i0(str) || geofenceTransitionType == null) {
            return G.a;
        }
        ((j1) braze.getUdm$android_sdk_base_release()).f14667z.postGeofenceReport(str, geofenceTransitionType);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String reenqueueInAppMessage$lambda$191(InAppMessageEvent inAppMessageEvent) {
        return "Error reenqueueing In-App Message from event " + inAppMessageEvent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G reenqueueInAppMessage$lambda$192(Braze braze, InAppMessageEvent inAppMessageEvent) {
        ((j1) braze.getUdm$android_sdk_base_release()).f14641G.b(inAppMessageEvent.getTriggerAction());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String refreshFeatureFlags$lambda$78() {
        return "Failed to refresh feature flags.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G refreshFeatureFlags$lambda$80(Braze braze) throws NoWhenBranchMatchedException {
        if (((j1) braze.getUdm$android_sdk_base_release()).f14656o.H()) {
            ((j1) braze.getUdm$android_sdk_base_release()).f14636B.e();
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: C2.V
                public final Object invoke() {
                    return Braze.refreshFeatureFlags$lambda$80$lambda$79();
                }
            }, 6, (Object) null);
            ((j1) braze.getUdm$android_sdk_base_release()).f14655n.b(new com.braze.events.internal.j(), com.braze.events.internal.j.class);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String refreshFeatureFlags$lambda$80$lambda$79() {
        return "Feature flags not enabled. Not refreshing feature flags.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String removeSingleSubscription$lambda$128$lambda$126(Class cls, IEventSubscriber iEventSubscriber, boolean z4) {
        return "Did remove the background " + cls + " " + iEventSubscriber + "? " + z4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String removeSingleSubscription$lambda$128$lambda$127(Class cls, IEventSubscriber iEventSubscriber, boolean z4) {
        return "Did remove the synchronous " + cls + " " + iEventSubscriber + "? " + z4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String removeSingleSubscription$lambda$129(Class cls) {
        return "Failed to remove " + cls.getName() + " subscriber.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestContentCardsRefresh$lambda$72() {
        return "Failed to request Content Cards refresh from Braze servers.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G requestContentCardsRefresh$lambda$75(Braze braze) throws NoWhenBranchMatchedException {
        if (((j1) braze.getUdm$android_sdk_base_release()).f14656o.E()) {
            if (((j1) braze.getUdm$android_sdk_base_release()).f14656o.D()) {
                com.braze.communication.dust.i iVar = (com.braze.communication.dust.i) ((j1) braze.getUdm$android_sdk_base_release()).f14657p.f14596c;
                iVar.getClass();
                long jNowInMilliseconds = DateTimeUtils.nowInMilliseconds();
                long j5 = iVar.f14304c.get();
                long j6 = jNowInMilliseconds - j5;
                w0 w0Var = iVar.f14302a;
                if (w0Var != null && w0Var.a() && iVar.f14303b.get() && j5 != 0 && j6 > 3000) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: C2.L0
                        public final Object invoke() {
                            return Braze.requestContentCardsRefresh$lambda$75$lambda$73();
                        }
                    }, 6, (Object) null);
                    e eVar = braze.externalIEventMessenger;
                    com.braze.storage.p pVar = ((j1) braze.getUdm$android_sdk_base_release()).f14638D;
                    pVar.getClass();
                    ((d) eVar).b(pVar.a(true, Long.valueOf(DateTimeUtils.nowInSeconds())), ContentCardsUpdatedEvent.class);
                    return G.a;
                }
            }
            ((j1) braze.getUdm$android_sdk_base_release()).f14666y.a(((j1) braze.getUdm$android_sdk_base_release()).f14638D.f15255d, ((j1) braze.getUdm$android_sdk_base_release()).f14638D.f15256e, 0, com.braze.requests.c.CLIENT_INITIATED);
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: C2.M0
                public final Object invoke() {
                    return Braze.requestContentCardsRefresh$lambda$75$lambda$74();
                }
            }, 7, (Object) null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestContentCardsRefresh$lambda$75$lambda$73() {
        return "DUST is enabled and blocking Content Cards refreshes during active connections. Returning cached Content Cards.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestContentCardsRefresh$lambda$75$lambda$74() {
        return "Content Cards is not enabled, skipping API call to refresh";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestContentCardsRefreshFromCache$lambda$76() {
        return "Failed to request Content Cards refresh from the cache.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G requestContentCardsRefreshFromCache$lambda$77(Braze braze) throws NoWhenBranchMatchedException {
        ((d) braze.externalIEventMessenger).b(((j1) braze.getUdm$android_sdk_base_release()).f14638D.a(true, (Long) null), ContentCardsUpdatedEvent.class);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestGeofenceRefresh$lambda$166(boolean z4) {
        return "Failed to request geofence refresh with rate limit ignore: " + z4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G requestGeofenceRefresh$lambda$167(Braze braze, boolean z4) {
        ((j1) braze.getUdm$android_sdk_base_release()).f14667z.requestGeofenceRefresh(z4);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestGeofencesInitialization$lambda$175() {
        return "Failed to initialize geofences with the geofence manager.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G requestGeofencesInitialization$lambda$176(Braze braze) {
        ((j1) braze.getUdm$android_sdk_base_release()).f14667z.initializeGeofences();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G requestImmediateDataFlush$lambda$101(Braze braze) throws NoWhenBranchMatchedException {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: C2.C
            public final Object invoke() {
                return Braze.requestImmediateDataFlush$lambda$101$lambda$100();
            }
        }, 6, (Object) null);
        r rVar = ((j1) braze.getUdm$android_sdk_base_release()).f14666y;
        rVar.getClass();
        rVar.a(new j());
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestImmediateDataFlush$lambda$101$lambda$100() {
        return "requestImmediateDataFlush() called";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestImmediateDataFlush$lambda$99() {
        return "Failed to request data flush.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestLocationInitialization$lambda$153() {
        return "Location permissions were granted. Requesting geofence and location initialization.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestSingleLocationUpdate$lambda$177() {
        return "Failed to request single location update";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G requestSingleLocationUpdate$lambda$178(Braze braze) {
        ((j1) braze.getUdm$android_sdk_base_release()).f14635A.f();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String retryInAppMessage$lambda$189(InAppMessageEvent inAppMessageEvent) {
        return "Error retrying In-App Message from event " + inAppMessageEvent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G retryInAppMessage$lambda$190(Braze braze, InAppMessageEvent inAppMessageEvent) {
        ((j1) braze.getUdm$android_sdk_base_release()).f14641G.a(inAppMessageEvent.getTriggerEvent(), inAppMessageEvent.getTriggerAction());
        return G.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void run$android_sdk_base_release$default(Braze braze, Ka.a aVar, boolean z4, boolean z5, boolean z6, Ka.a aVar2, int i5, Object obj) throws NoWhenBranchMatchedException {
        if ((i5 & 2) != 0) {
            z4 = true;
        }
        if ((i5 & 4) != 0) {
            z5 = true;
        }
        if ((i5 & 8) != 0) {
            z6 = true;
        }
        braze.run$android_sdk_base_release(aVar, z4, z5, z6, aVar2);
    }

    public static /* synthetic */ Object runForResult$android_sdk_base_release$default(Braze braze, Object obj, Ka.a aVar, boolean z4, boolean z5, boolean z6, Ka.p pVar, int i5, Object obj2) {
        if ((i5 & 4) != 0) {
            z4 = true;
        }
        if ((i5 & 8) != 0) {
            z5 = true;
        }
        if ((i5 & 16) != 0) {
            z6 = true;
        }
        return braze.runForResult$android_sdk_base_release(obj, aVar, z4, z5, z6, pVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String schedulePushDelivery$lambda$195() {
        return "Error scheduling push delivery";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G schedulePushDelivery$lambda$196(Braze braze, long j5) {
        ((j1) braze.getUdm$android_sdk_base_release()).f14666y.a(j5);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setSyncPolicyOfflineStatus(final boolean isOffline) throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Ka.a() { // from class: C2.u
            public final Object invoke() {
                return Braze.setSyncPolicyOfflineStatus$lambda$202(isOffline);
            }
        }, false, false, false, new Ka.a() { // from class: C2.v
            public final Object invoke() {
                return Braze.setSyncPolicyOfflineStatus$lambda$204(this.f524a, isOffline);
            }
        }, 14, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setSyncPolicyOfflineStatus$lambda$202(boolean z4) {
        return "Failed to set sync policy offline to " + z4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G setSyncPolicyOfflineStatus$lambda$204(Braze braze, final boolean z4) throws NoWhenBranchMatchedException {
        ((j1) braze.getUdm$android_sdk_base_release()).f14666y.getClass();
        com.braze.dispatch.f fVar = ((j1) braze.getUdm$android_sdk_base_release()).f14659r;
        synchronized (fVar) {
            try {
                fVar.f14350l = z4;
                fVar.b();
                if (z4) {
                    fVar.f();
                } else {
                    fVar.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: C2.W
            public final Object invoke() {
                return Braze.setSyncPolicyOfflineStatus$lambda$204$lambda$203(z4);
            }
        }, 7, (Object) null);
        braze.getImageLoader().setOffline(z4);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setSyncPolicyOfflineStatus$lambda$204$lambda$203(boolean z4) {
        return "Setting the image loader deny network downloads to " + z4;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void setUserSpecificMemberVariablesAndStartDispatch(j1 dependencyProvider) throws NoWhenBranchMatchedException {
        setUdm$android_sdk_base_release(dependencyProvider);
        com.braze.coroutine.f fVar = com.braze.coroutine.f.f14328a;
        com.braze.coroutine.f.f14329b = ((j1) getUdm$android_sdk_base_release()).f14655n;
        DataStoreProvider.INSTANCE.setEventPublisher$android_sdk_base_release(((j1) getUdm$android_sdk_base_release()).f14655n);
        n3 n3VarD = ((j1) getUdm$android_sdk_base_release()).d();
        r rVar = ((j1) getUdm$android_sdk_base_release()).f14666y;
        com.braze.configuration.e eVar = this.offlineUserStorageProvider;
        BrazeUser brazeUser = null;
        if (eVar == null) {
            kotlin.jvm.internal.t.w("offlineUserStorageProvider");
            eVar = null;
        }
        this.brazeUser = new BrazeUser(n3VarD, rVar, eVar.a(), ((j1) getUdm$android_sdk_base_release()).f14635A, ((j1) getUdm$android_sdk_base_release()).f14656o);
        ((j1) getUdm$android_sdk_base_release()).f14658q.a(((j1) getUdm$android_sdk_base_release()).f14655n);
        ((j1) getUdm$android_sdk_base_release()).f14655n.a();
        ((j1) getUdm$android_sdk_base_release()).f14661t.a(((j1) getUdm$android_sdk_base_release()).f14655n);
        ((j1) getUdm$android_sdk_base_release()).f14640F.i();
        e eVar2 = this.externalIEventMessenger;
        BrazeUser brazeUser2 = this.brazeUser;
        if (brazeUser2 == null) {
            kotlin.jvm.internal.t.w("brazeUser");
            brazeUser2 = null;
        }
        ((d) eVar2).b(new BrazeUserChangeEvent(brazeUser2.getUserId()), BrazeUserChangeEvent.class);
        d dVar = ((j1) getUdm$android_sdk_base_release()).f14655n;
        BrazeUser brazeUser3 = this.brazeUser;
        if (brazeUser3 == null) {
            kotlin.jvm.internal.t.w("brazeUser");
        } else {
            brazeUser = brazeUser3;
        }
        dVar.b(new BrazeUserChangeEvent(brazeUser.getUserId()), BrazeUserChangeEvent.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String subscribeToChangeUserEvents$lambda$121() {
        return "Failed to send initial BrazeUserChangeEvent upon subscribeToChangeUserEvents.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G subscribeToChangeUserEvents$lambda$123(Braze braze) throws NoWhenBranchMatchedException {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: C2.J1
            public final Object invoke() {
                return Braze.subscribeToChangeUserEvents$lambda$123$lambda$122();
            }
        }, 7, (Object) null);
        e eVar = braze.externalIEventMessenger;
        BrazeUser brazeUser = braze.brazeUser;
        if (brazeUser == null) {
            kotlin.jvm.internal.t.w("brazeUser");
            brazeUser = null;
        }
        ((d) eVar).b(new BrazeUserChangeEvent(brazeUser.getUserId()), BrazeUserChangeEvent.class);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String subscribeToChangeUserEvents$lambda$123$lambda$122() {
        return "Sending initial BrazeUserChangeEvent upon subscribeToChangeUserEvents";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String subscribeToChangeUserEvents$lambda$124() {
        return "Failed to add subscriber for braze user change events.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String subscribeToContentCardsUpdates$lambda$104() {
        return "Failed to send cached content cards upon subscribeToContentCardsUpdates.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final G subscribeToContentCardsUpdates$lambda$106(Braze braze) throws NoWhenBranchMatchedException {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: C2.u0
            public final Object invoke() {
                return Braze.subscribeToContentCardsUpdates$lambda$106$lambda$105();
            }
        }, 7, (Object) null);
        if (((j1) braze.getUdm$android_sdk_base_release()).f14656o.E()) {
            e eVar = braze.externalIEventMessenger;
            ((d) eVar).b(((j1) braze.getUdm$android_sdk_base_release()).f14638D.a(true, (Long) null), ContentCardsUpdatedEvent.class);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String subscribeToContentCardsUpdates$lambda$106$lambda$105() {
        return "Sending cached update upon content card subscription";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String subscribeToContentCardsUpdates$lambda$107() {
        return "Failed to add subscriber for Content Cards updates.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String subscribeToNewInAppMessages$lambda$102() {
        return "Failed to add subscriber to new in-app messages.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String subscribeToPushNotificationEvents$lambda$120() {
        return "Failed to add subscriber for push notification updates.";
    }

    public static String t1() {
        return "Automatic ADM registration not enabled in configuration. Braze will not register for ADM.";
    }

    public static String v() {
        return "**                       You are using a Braze REST API endpoint                     **";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String validateAndStorePushId$lambda$201() {
        return "Failed to validate and store push identifier";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void verifyProperSdkSetup() throws NoWhenBranchMatchedException {
        boolean z4 = true;
        for (final String str : NECESSARY_BRAZE_SDK_PERMISSIONS) {
            if (!PermissionUtils.hasPermission(this.applicationContext, str)) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.K1
                    public final Object invoke() {
                        return Braze.verifyProperSdkSetup$lambda$207(str);
                    }
                }, 6, (Object) null);
                z4 = false;
            }
        }
        if (Ua.s.i0(getConfigurationProvider$android_sdk_base_release().getBrazeApiKey().f14797a)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.L1
                public final Object invoke() {
                    return Braze.verifyProperSdkSetup$lambda$208();
                }
            }, 6, (Object) null);
            z4 = false;
        }
        if (z4) {
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.M1
            public final Object invoke() {
                return Braze.verifyProperSdkSetup$lambda$209();
            }
        }, 6, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String verifyProperSdkSetup$lambda$207(String str) {
        return "The Braze SDK requires the permission " + str + ". Check your AndroidManifest.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String verifyProperSdkSetup$lambda$208() {
        return "The Braze SDK requires a non-empty API key. Check your braze.xml or BrazeConfig.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String verifyProperSdkSetup$lambda$209() {
        return "The Braze SDK is not integrated correctly. Please visit https://www.braze.com/docs/developer_guide/platform_integration_guides/android/initial_sdk_setup/android_sdk_integration/";
    }

    public static String w() {
        return "Finished singleton setup.";
    }

    public static String w1() {
        return "Failed to startup user dependency manager.";
    }

    public static String x() {
        return "**                                                                                   **";
    }

    public static String y() {
        return "ADM manifest requirements not met. Braze will not register for ADM.";
    }

    public static String z0() {
        return "Automatic Firebase Cloud Messaging registration not enabled in configuration. Braze will not register for Firebase Cloud Messaging.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final /* synthetic */ void addSerializedCardJsonToStorage$android_sdk_base_release(final String serializedCardJson, final String userId) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(serializedCardJson, "serializedCardJson");
        run$android_sdk_base_release$default(this, new Ka.a() { // from class: C2.x
            public final Object invoke() {
                return Braze.addSerializedCardJsonToStorage$lambda$168(userId, serializedCardJson);
            }
        }, false, false, false, new Ka.a() { // from class: C2.y
            public final Object invoke() {
                return Braze.addSerializedCardJsonToStorage$lambda$170(serializedCardJson, this, userId);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public <T> void addSingleSynchronousSubscription(IEventSubscriber<T> subscriber, final Class<T> eventClass) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(subscriber, "subscriber");
        kotlin.jvm.internal.t.f(eventClass, "eventClass");
        try {
            ((d) this.externalIEventMessenger).c(eventClass, subscriber);
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e5, false, new Ka.a() { // from class: C2.k0
                public final Object invoke() {
                    return Braze.addSingleSynchronousSubscription$lambda$125(eventClass);
                }
            }, 4, (Object) null);
            publishError(e5);
        }
    }

    public final /* synthetic */ void applyPendingRuntimeConfiguration$android_sdk_base_release() {
        ReentrantLock reentrantLock = brazeClassLock;
        reentrantLock.lock();
        try {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: C2.A0
                public final Object invoke() {
                    return Braze.applyPendingRuntimeConfiguration$lambda$188$lambda$185();
                }
            }, 7, (Object) null);
            Braze braze = this;
            RuntimeAppConfigurationProvider runtimeAppConfigurationProvider = new RuntimeAppConfigurationProvider(braze.applicationContext);
            for (final BrazeConfig brazeConfig : pendingConfigurations) {
                if (kotlin.jvm.internal.t.a(brazeConfig, clearConfigSentinel)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: C2.B0
                        public final Object invoke() {
                            return Braze.applyPendingRuntimeConfiguration$lambda$188$lambda$186();
                        }
                    }, 6, (Object) null);
                    runtimeAppConfigurationProvider.clearAllConfigurationValues();
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: C2.C0
                        public final Object invoke() {
                            return Braze.applyPendingRuntimeConfiguration$lambda$188$lambda$187(brazeConfig);
                        }
                    }, 6, (Object) null);
                    runtimeAppConfigurationProvider.setConfiguration(brazeConfig);
                }
                braze = this;
            }
            pendingConfigurations.clear();
            G g5 = G.a;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void changeUser(String userId) throws NoWhenBranchMatchedException {
        changeUser(userId, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void closeSession(Activity activity) throws NoWhenBranchMatchedException {
        if (activity == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.H
                public final Object invoke() {
                    return Braze.closeSession$lambda$41();
                }
            }, 6, (Object) null);
        } else {
            final com.braze.managers.a aVar = new com.braze.managers.a(activity.getClass());
            run$android_sdk_base_release$default(this, new Ka.a() { // from class: C2.T
                public final Object invoke() {
                    return Braze.closeSession$lambda$42();
                }
            }, false, false, false, new Ka.a() { // from class: C2.b0
                public final Object invoke() {
                    return Braze.closeSession$lambda$43(this.f455a, aVar);
                }
            }, 14, null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void deleteRegisteredGeofenceCache$android_sdk_base_release() throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Ka.a() { // from class: C2.q1
            public final Object invoke() {
                return Braze.deleteRegisteredGeofenceCache$lambda$183();
            }
        }, false, false, false, new Ka.a() { // from class: C2.r1
            public final Object invoke() {
                return Braze.deleteRegisteredGeofenceCache$lambda$184(this.f512a);
            }
        }, 14, null);
    }

    public final BrazeConfigurationProvider getConfigurationProvider$android_sdk_base_release() {
        BrazeConfigurationProvider brazeConfigurationProvider = this.configurationProvider;
        if (brazeConfigurationProvider != null) {
            return brazeConfigurationProvider;
        }
        kotlin.jvm.internal.t.w("configurationProvider");
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final BrazeConfigurationProvider getConfigurationProviderSafe$android_sdk_base_release(Context context) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(context, "context");
        if (this.configurationProvider != null) {
            return getConfigurationProvider$android_sdk_base_release();
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: C2.G1
            public final Object invoke() {
                return Braze.getConfigurationProviderSafe$lambda$216();
            }
        }, 7, (Object) null);
        return new BrazeConfigurationProvider(context);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void getCurrentUser(IValueCallback<BrazeUser> completionCallback) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(completionCallback, "completionCallback");
        try {
            g.d(com.braze.coroutine.f.f14328a, (Ca.i) null, (L) null, new i(completionCallback, this, null), 3, (Object) null);
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e5, false, new Ka.a() { // from class: C2.x1
                public final Object invoke() {
                    return Braze.getCurrentUser$lambda$138();
                }
            }, 4, (Object) null);
            completionCallback.onError();
            publishError(e5);
        }
    }

    public final o0 getDeviceIdProvider$android_sdk_base_release() {
        o0 o0Var = this.deviceIdProvider;
        if (o0Var != null) {
            return o0Var;
        }
        kotlin.jvm.internal.t.w("deviceIdProvider");
        return null;
    }

    public IBrazeImageLoader getImageLoader() {
        return this.imageLoader;
    }

    public final v0 getPushDeliveryManager$android_sdk_base_release() {
        v0 v0Var = this.pushDeliveryManager;
        if (v0Var != null) {
            return v0Var;
        }
        kotlin.jvm.internal.t.w("pushDeliveryManager");
        return null;
    }

    public final q0 getRegistrationDataProvider$android_sdk_base_release() {
        q0 q0Var = this.registrationDataProvider;
        if (q0Var != null) {
            return q0Var;
        }
        kotlin.jvm.internal.t.w("registrationDataProvider");
        return null;
    }

    public final r0 getUdm$android_sdk_base_release() {
        r0 r0Var = this.udm;
        if (r0Var != null) {
            return r0Var;
        }
        kotlin.jvm.internal.t.w("udm");
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final /* synthetic */ void handleInAppMessageTestPush$android_sdk_base_release(final Intent intent) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(intent, "intent");
        run$android_sdk_base_release$default(this, new Ka.a() { // from class: C2.H1
            public final Object invoke() {
                return Braze.handleInAppMessageTestPush$lambda$179();
            }
        }, false, false, false, new Ka.a() { // from class: C2.I1
            public final Object invoke() {
                return Braze.handleInAppMessageTestPush$lambda$180(intent, this);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final /* synthetic */ void handleInternalBannerRefresh$android_sdk_base_release() throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Ka.a() { // from class: C2.D
            public final Object invoke() {
                return Braze.handleInternalBannerRefresh$lambda$181();
            }
        }, false, false, false, new Ka.a() { // from class: C2.E
            public final Object invoke() {
                return Braze.handleInternalBannerRefresh$lambda$182(this.f384a);
            }
        }, 14, null);
    }

    /* JADX INFO: renamed from: isApiKeyPresent$android_sdk_base_release, reason: from getter */
    public final Boolean getIsApiKeyPresent() {
        return this.isApiKeyPresent;
    }

    public boolean logBannerImpression(final String placementId) {
        kotlin.jvm.internal.t.f(placementId, "placementId");
        return ((Boolean) runForResult$android_sdk_base_release$default(this, Boolean.FALSE, new Ka.a() { // from class: C2.a
            public final Object invoke() {
                return Braze.logBannerImpression$lambda$96(placementId);
            }
        }, false, false, false, new m(this, placementId, null), 28, null)).booleanValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void logCustomEvent(String eventName) throws NoWhenBranchMatchedException {
        logCustomEvent(eventName, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final /* synthetic */ void logLocationRecordedEventFromLocationUpdate$android_sdk_base_release(final IBrazeLocation location) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(location, "location");
        run$android_sdk_base_release$default(this, new Ka.a() { // from class: C2.q
            public final Object invoke() {
                return Braze.logLocationRecordedEventFromLocationUpdate$lambda$171();
            }
        }, false, false, false, new Ka.a() { // from class: C2.r
            public final Object invoke() {
                return Braze.logLocationRecordedEventFromLocationUpdate$lambda$174(this.f509a, location);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void logPurchase(final String productId, final String currencyCode, final BigDecimal price, final int quantity, BrazeProperties properties) throws NoWhenBranchMatchedException {
        final BrazeProperties brazePropertiesClone = properties != null ? properties.clone() : null;
        run$android_sdk_base_release$default(this, new Ka.a() { // from class: C2.K
            public final Object invoke() {
                return Braze.logPurchase$lambda$51(productId);
            }
        }, false, false, false, new Ka.a() { // from class: C2.L
            public final Object invoke() {
                return Braze.logPurchase$lambda$54(productId, currencyCode, price, quantity, this, brazePropertiesClone);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final /* synthetic */ void logPushDelivery$android_sdk_base_release(final String campaignId, final long timeInMs) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(campaignId, "campaignId");
        run$android_sdk_base_release$default(this, new Ka.a() { // from class: C2.y1
            public final Object invoke() {
                return Braze.logPushDelivery$lambda$193(campaignId);
            }
        }, false, false, false, new Ka.a() { // from class: C2.z1
            public final Object invoke() {
                return Braze.logPushDelivery$lambda$194(this.f546a, campaignId, timeInMs);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final /* synthetic */ void logPushMaxCampaign$android_sdk_base_release(final String campaign) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(campaign, "campaign");
        run$android_sdk_base_release$default(this, new Ka.a() { // from class: C2.g
            public final Object invoke() {
                return Braze.logPushMaxCampaign$lambda$199();
            }
        }, false, false, false, new Ka.a() { // from class: C2.h
            public final Object invoke() {
                return Braze.logPushMaxCampaign$lambda$200(this.f474a, campaign);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void logPushNotificationActionClicked(final String campaignId, final String actionId, final String actionType) throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Ka.a() { // from class: C2.e
            public final Object invoke() {
                return Braze.logPushNotificationActionClicked$lambda$63();
            }
        }, false, false, false, new Ka.a() { // from class: C2.f
            public final Object invoke() {
                return Braze.logPushNotificationActionClicked$lambda$67(campaignId, this, actionId, actionType);
            }
        }, 10, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void logPushNotificationOpened(final Intent intent) throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Ka.a() { // from class: C2.P1
            public final Object invoke() {
                return Braze.logPushNotificationOpened$lambda$58(intent);
            }
        }, false, false, false, new Ka.a() { // from class: C2.Q1
            public final Object invoke() {
                return Braze.logPushNotificationOpened$lambda$62(intent, this);
            }
        }, 10, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void logPushStoryPageClicked(final String campaignId, final String pageId) throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Ka.a() { // from class: C2.N1
            public final Object invoke() {
                return Braze.logPushStoryPageClicked$lambda$68(pageId, campaignId);
            }
        }, false, false, false, new Ka.a() { // from class: C2.O1
            public final Object invoke() {
                return Braze.logPushStoryPageClicked$lambda$71(campaignId, pageId, this);
            }
        }, 10, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void openSession(Activity activity) throws NoWhenBranchMatchedException {
        if (activity == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: C2.d0
                public final Object invoke() {
                    return Braze.openSession$lambda$38();
                }
            }, 6, (Object) null);
        } else {
            final com.braze.managers.a aVar = new com.braze.managers.a(activity.getClass());
            run$android_sdk_base_release$default(this, new Ka.a() { // from class: C2.e0
                public final Object invoke() {
                    return Braze.openSession$lambda$39();
                }
            }, false, false, false, new Ka.a() { // from class: C2.f0
                public final Object invoke() {
                    return Braze.openSession$lambda$40(this.f467a, aVar);
                }
            }, 14, null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final /* synthetic */ void performPushDeliveryFlush$android_sdk_base_release() throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Ka.a() { // from class: C2.q0
            public final Object invoke() {
                return Braze.performPushDeliveryFlush$lambda$197();
            }
        }, false, false, false, new Ka.a() { // from class: C2.r0
            public final Object invoke() {
                return Braze.performPushDeliveryFlush$lambda$198(this.f511a);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final /* synthetic */ void publishBrazePushAction$android_sdk_base_release(BrazePushEventType pushActionType, BrazeNotificationPayload payload) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(pushActionType, "pushActionType");
        kotlin.jvm.internal.t.f(payload, "payload");
        ((d) this.externalIEventMessenger).b(new BrazePushEvent(pushActionType, payload), BrazePushEvent.class);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final /* synthetic */ void recordGeofenceTransition$android_sdk_base_release(final String geofenceId, final GeofenceTransitionType transitionType) throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Ka.a() { // from class: C2.M
            public final Object invoke() {
                return Braze.recordGeofenceTransition$lambda$161();
            }
        }, false, false, false, new Ka.a() { // from class: C2.N
            public final Object invoke() {
                return Braze.recordGeofenceTransition$lambda$162(geofenceId, transitionType, this);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void reenqueueInAppMessage$android_sdk_base_release(final InAppMessageEvent event) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(event, "event");
        run$android_sdk_base_release$default(this, new Ka.a() { // from class: C2.o1
            public final Object invoke() {
                return Braze.reenqueueInAppMessage$lambda$191(event);
            }
        }, false, false, false, new Ka.a() { // from class: C2.p1
            public final Object invoke() {
                return Braze.reenqueueInAppMessage$lambda$192(this.f504a, event);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void refreshFeatureFlags() throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Ka.a() { // from class: C2.F
            public final Object invoke() {
                return Braze.refreshFeatureFlags$lambda$78();
            }
        }, false, false, false, new Ka.a() { // from class: C2.G
            public final Object invoke() {
                return Braze.refreshFeatureFlags$lambda$80(this.f389a);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public <T> void removeSingleSubscription(final IEventSubscriber<T> subscriber, final Class<T> eventClass) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(eventClass, "eventClass");
        if (subscriber != null) {
            try {
                final boolean zA = ((d) this.externalIEventMessenger).a((Class) eventClass, (IEventSubscriber) subscriber);
                BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
                BrazeLogger.Priority priority = BrazeLogger.Priority.V;
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: C2.g0
                    public final Object invoke() {
                        return Braze.removeSingleSubscription$lambda$128$lambda$126(eventClass, subscriber, zA);
                    }
                }, 6, (Object) null);
                final boolean zB = ((d) this.externalIEventMessenger).b((Class) eventClass, (IEventSubscriber) subscriber);
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: C2.i0
                    public final Object invoke() {
                        return Braze.removeSingleSubscription$lambda$128$lambda$127(eventClass, subscriber, zB);
                    }
                }, 6, (Object) null);
            } catch (Exception e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e5, false, new Ka.a() { // from class: C2.j0
                    public final Object invoke() {
                        return Braze.removeSingleSubscription$lambda$129(eventClass);
                    }
                }, 4, (Object) null);
                publishError(e5);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void requestContentCardsRefresh() throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Ka.a() { // from class: C2.l0
            public final Object invoke() {
                return Braze.requestContentCardsRefresh$lambda$72();
            }
        }, false, false, false, new Ka.a() { // from class: C2.m0
            public final Object invoke() {
                return Braze.requestContentCardsRefresh$lambda$75(this.f496a);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void requestContentCardsRefreshFromCache() throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Ka.a() { // from class: C2.o0
            public final Object invoke() {
                return Braze.requestContentCardsRefreshFromCache$lambda$76();
            }
        }, false, false, false, new Ka.a() { // from class: C2.p0
            public final Object invoke() {
                return Braze.requestContentCardsRefreshFromCache$lambda$77(this.f503a);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final /* synthetic */ void requestGeofenceRefresh$android_sdk_base_release(final boolean ignoreRateLimit) throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Ka.a() { // from class: C2.Z
            public final Object invoke() {
                return Braze.requestGeofenceRefresh$lambda$166(ignoreRateLimit);
            }
        }, false, false, false, new Ka.a() { // from class: C2.a0
            public final Object invoke() {
                return Braze.requestGeofenceRefresh$lambda$167(this.f450a, ignoreRateLimit);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final /* synthetic */ void requestGeofencesInitialization$android_sdk_base_release() throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Ka.a() { // from class: C2.E0
            public final Object invoke() {
                return Braze.requestGeofencesInitialization$lambda$175();
            }
        }, false, false, false, new Ka.a() { // from class: C2.F0
            public final Object invoke() {
                return Braze.requestGeofencesInitialization$lambda$176(this.f388a);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void requestImmediateDataFlush() throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Ka.a() { // from class: C2.i
            public final Object invoke() {
                return Braze.requestImmediateDataFlush$lambda$99();
            }
        }, false, false, false, new Ka.a() { // from class: C2.j
            public final Object invoke() {
                return Braze.requestImmediateDataFlush$lambda$101(this.f481a);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void requestLocationInitialization() throws NoWhenBranchMatchedException {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: C2.c0
            public final Object invoke() {
                return Braze.requestLocationInitialization$lambda$153();
            }
        }, 7, (Object) null);
        requestGeofencesInitialization$android_sdk_base_release();
        requestSingleLocationUpdate$android_sdk_base_release();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final /* synthetic */ void requestSingleLocationUpdate$android_sdk_base_release() throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Ka.a() { // from class: C2.s1
            public final Object invoke() {
                return Braze.requestSingleLocationUpdate$lambda$177();
            }
        }, false, false, false, new Ka.a() { // from class: C2.t1
            public final Object invoke() {
                return Braze.requestSingleLocationUpdate$lambda$178(this.f517a);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final /* synthetic */ void retryInAppMessage$android_sdk_base_release(final InAppMessageEvent event) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(event, "event");
        run$android_sdk_base_release$default(this, new Ka.a() { // from class: C2.u1
            public final Object invoke() {
                return Braze.retryInAppMessage$lambda$189(event);
            }
        }, false, false, false, new Ka.a() { // from class: C2.w1
            public final Object invoke() {
                return Braze.retryInAppMessage$lambda$190(this.f535a, event);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final /* synthetic */ void run$android_sdk_base_release(Ka.a errorLog, boolean earlyReturnIfDisabled, boolean earlyReturnIfDelayedInitEnabled, boolean earlyReturnIfUdmUninitialized, Ka.a block) throws NoWhenBranchMatchedException {
        Ka.a aVar;
        kotlin.jvm.internal.t.f(errorLog, "errorLog");
        kotlin.jvm.internal.t.f(block, "block");
        Braze braze = this;
        try {
            com.braze.coroutine.f fVar = com.braze.coroutine.f.f14328a;
            try {
                p pVar = new p(earlyReturnIfDisabled, earlyReturnIfDelayedInitEnabled, earlyReturnIfUdmUninitialized, braze, block, errorLog, null);
                braze = braze;
                aVar = errorLog;
                try {
                    g.d(fVar, (Ca.i) null, (L) null, pVar, 3, (Object) null);
                } catch (Exception e5) {
                    e = e5;
                    Exception exc = e;
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) braze, BrazeLogger.Priority.W, (Throwable) exc, false, aVar, 4, (Object) null);
                    braze.publishError(exc);
                }
            } catch (Exception e6) {
                e = e6;
                braze = braze;
                aVar = errorLog;
            }
        } catch (Exception e7) {
            e = e7;
            aVar = errorLog;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final <T> T runForResult$android_sdk_base_release(T defaultValueOnException, Ka.a<String> errorLog, boolean earlyReturnIfDisabled, boolean earlyReturnIfDelayedInitEnabled, boolean earlyReturnIfUdmUninitialized, Ka.p<? super J, ? super Ca.e<? super T>, ? extends Object> block) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(errorLog, "errorLog");
        kotlin.jvm.internal.t.f(block, "block");
        try {
            return (T) g.f((Ca.i) null, new t(earlyReturnIfDisabled, defaultValueOnException, earlyReturnIfDelayedInitEnabled, earlyReturnIfUdmUninitialized, this, block, errorLog, null), 1, (Object) null);
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e5, false, (Ka.a) errorLog, 4, (Object) null);
            publishError(e5);
            return defaultValueOnException;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final /* synthetic */ void schedulePushDelivery$android_sdk_base_release(final long timeInMs) throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Ka.a() { // from class: C2.I
            public final Object invoke() {
                return Braze.schedulePushDelivery$lambda$195();
            }
        }, false, false, false, new Ka.a() { // from class: C2.J
            public final Object invoke() {
                return Braze.schedulePushDelivery$lambda$196(this.f398a, timeInMs);
            }
        }, 14, null);
    }

    public final void setConfigurationProvider$android_sdk_base_release(BrazeConfigurationProvider brazeConfigurationProvider) {
        kotlin.jvm.internal.t.f(brazeConfigurationProvider, "<set-?>");
        this.configurationProvider = brazeConfigurationProvider;
    }

    public final void setDeviceIdProvider$android_sdk_base_release(o0 o0Var) {
        kotlin.jvm.internal.t.f(o0Var, "<set-?>");
        this.deviceIdProvider = o0Var;
    }

    public void setImageLoader(IBrazeImageLoader iBrazeImageLoader) {
        kotlin.jvm.internal.t.f(iBrazeImageLoader, "value");
        this.imageLoader.shutdown();
        this.imageLoader = iBrazeImageLoader;
    }

    public final void setPushDeliveryManager$android_sdk_base_release(v0 v0Var) {
        kotlin.jvm.internal.t.f(v0Var, "<set-?>");
        this.pushDeliveryManager = v0Var;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void setRegisteredPushToken(final String str) throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Ka.a() { // from class: C2.k
            public final Object invoke() {
                return Braze._set_registeredPushToken_$lambda$32(str);
            }
        }, false, false, false, new Ka.a() { // from class: C2.m
            public final Object invoke() {
                return Braze._set_registeredPushToken_$lambda$36(this.f494a, str);
            }
        }, 14, null);
    }

    public final void setRegistrationDataProvider$android_sdk_base_release(q0 q0Var) {
        kotlin.jvm.internal.t.f(q0Var, "<set-?>");
        this.registrationDataProvider = q0Var;
    }

    public final void setUdm$android_sdk_base_release(r0 r0Var) {
        kotlin.jvm.internal.t.f(r0Var, "<set-?>");
        this.udm = r0Var;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void subscribeToChangeUserEvents(IEventSubscriber<BrazeUserChangeEvent> subscriber) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(subscriber, "subscriber");
        try {
            ((d) this.externalIEventMessenger).c(BrazeUserChangeEvent.class, subscriber);
            run$android_sdk_base_release$default(this, new Ka.a() { // from class: C2.x0
                public final Object invoke() {
                    return Braze.subscribeToChangeUserEvents$lambda$121();
                }
            }, false, false, false, new Ka.a() { // from class: C2.y0
                public final Object invoke() {
                    return Braze.subscribeToChangeUserEvents$lambda$123(this.f544a);
                }
            }, 14, null);
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e5, false, new Ka.a() { // from class: C2.z0
                public final Object invoke() {
                    return Braze.subscribeToChangeUserEvents$lambda$124();
                }
            }, 4, (Object) null);
            publishError(e5);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void subscribeToContentCardsUpdates(IEventSubscriber<ContentCardsUpdatedEvent> subscriber) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(subscriber, "subscriber");
        try {
            ((d) this.externalIEventMessenger).d(ContentCardsUpdatedEvent.class, subscriber);
            run$android_sdk_base_release$default(this, new Ka.a() { // from class: C2.R1
                public final Object invoke() {
                    return Braze.subscribeToContentCardsUpdates$lambda$104();
                }
            }, false, false, false, new Ka.a() { // from class: C2.l
                public final Object invoke() {
                    return Braze.subscribeToContentCardsUpdates$lambda$106(this.f491a);
                }
            }, 14, null);
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e5, false, new Ka.a() { // from class: C2.w
                public final Object invoke() {
                    return Braze.subscribeToContentCardsUpdates$lambda$107();
                }
            }, 4, (Object) null);
            publishError(e5);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void subscribeToNewInAppMessages(IEventSubscriber<InAppMessageEvent> subscriber) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(subscriber, "subscriber");
        try {
            ((d) this.externalIEventMessenger).d(InAppMessageEvent.class, subscriber);
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e5, false, new Ka.a() { // from class: C2.t0
                public final Object invoke() {
                    return Braze.subscribeToNewInAppMessages$lambda$102();
                }
            }, 4, (Object) null);
            publishError(e5);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void subscribeToPushNotificationEvents(IEventSubscriber<BrazePushEvent> subscriber) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(subscriber, "subscriber");
        try {
            ((d) this.externalIEventMessenger).d(BrazePushEvent.class, subscriber);
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e5, false, new Ka.a() { // from class: C2.n0
                public final Object invoke() {
                    return Braze.subscribeToPushNotificationEvents$lambda$120();
                }
            }, 4, (Object) null);
            publishError(e5);
        }
    }

    public final /* synthetic */ boolean validateAndStorePushId$android_sdk_base_release(String pushId) {
        kotlin.jvm.internal.t.f(pushId, "pushId");
        return ((Boolean) runForResult$android_sdk_base_release$default(this, Boolean.TRUE, new Ka.a() { // from class: C2.b
            public final Object invoke() {
                return Braze.validateAndStorePushId$lambda$201();
            }
        }, false, false, false, new u(this, pushId, null), 28, null)).booleanValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void changeUser(final String userId, final String sdkAuthSignature) throws NoWhenBranchMatchedException {
        run$android_sdk_base_release$default(this, new Ka.a() { // from class: C2.v0
            public final Object invoke() {
                return Braze.changeUser$lambda$130(userId);
            }
        }, false, false, false, new Ka.a() { // from class: C2.w0
            public final Object invoke() {
                return Braze.changeUser$lambda$137(userId, this, sdkAuthSignature);
            }
        }, 14, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void logCustomEvent(final String eventName, final BrazeProperties properties) throws NoWhenBranchMatchedException {
        final BrazeProperties brazePropertiesClone = properties != null ? properties.clone() : null;
        run$android_sdk_base_release$default(this, new Ka.a() { // from class: C2.k1
            public final Object invoke() {
                return Braze.logCustomEvent$lambda$44(eventName);
            }
        }, false, false, false, new Ka.a() { // from class: C2.v1
            public final Object invoke() {
                return Braze.logCustomEvent$lambda$50(this.f527a, eventName, brazePropertiesClone, properties);
            }
        }, 14, null);
    }
}
