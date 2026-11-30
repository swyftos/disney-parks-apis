package com.disney.id.android;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.disney.id.android.bridge.BridgeResult;
import com.disney.id.android.dagger.OneIDDagger;
import com.disney.id.android.extensions.StringExtensionsKt;
import com.disney.id.android.lightbox.LightboxActivity;
import com.disney.id.android.localdata.ExposedStorage;
import com.disney.id.android.localdata.LocalStorage;
import com.disney.id.android.logging.Logger;
import com.disney.id.android.services.BaseGCResponse;
import com.disney.id.android.services.GCError;
import com.disney.id.android.services.GCErrorContent;
import com.disney.id.android.services.GCErrorHandlingAdapter;
import com.disney.id.android.services.GCResponseError;
import com.disney.id.android.services.GCService;
import com.disney.id.android.tracker.EventAction;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.tracker.Tracker;
import com.disney.id.android.tracker.TrackerEventKey;
import com.disney.id.android.utils.GsonUtils;
import com.disney.id.android.utils.StringPatterns;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import okhttp3.Headers;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Response;

/* JADX INFO: compiled from: OneIDSession.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000ù\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001`\b\u0000\u0018\u0000 æ\u00012\u00020\u0001:\u0004æ\u0001ç\u0001B\u0005¢\u0006\u0002\u0010\u0002J2\u0010l\u001a\u00020m2\u0006\u0010n\u001a\u00020o2\b\u0010p\u001a\u0004\u0018\u00010q2\b\u0010r\u001a\u0004\u0018\u00010s2\f\u0010t\u001a\b\u0012\u0004\u0012\u00020v0uH\u0016J$\u0010w\u001a\u00020x2\u0006\u0010y\u001a\u00020z2\u0006\u0010{\u001a\u00020|2\n\b\u0002\u0010}\u001a\u0004\u0018\u00010qH\u0002J\u0019\u0010~\u001a\u00020x2\u0006\u0010y\u001a\u00020z2\u0007\u0010\u007f\u001a\u00030\u0080\u0001H\u0002J+\u0010\u0081\u0001\u001a\u00020x2\u0006\u0010y\u001a\u00020z2\f\u0010\u0082\u0001\u001a\u0007\u0012\u0002\b\u00030\u0083\u00012\n\b\u0002\u0010}\u001a\u0004\u0018\u00010qH\u0002J\u001f\u0010\u0084\u0001\u001a\u00020x2\u0006\u0010y\u001a\u00020z2\f\u0010\u0082\u0001\u001a\u0007\u0012\u0002\b\u00030\u0083\u0001H\u0002J?\u0010\u0085\u0001\u001a\u00030\u0086\u00012\b\u0010\u0087\u0001\u001a\u00030\u0088\u00012\u0006\u0010y\u001a\u00020z2\t\u0010\u0089\u0001\u001a\u0004\u0018\u00010x2\u0016\u0010\u0082\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0088\u00010\u008a\u00010\u0083\u0001H\u0002J\u0014\u0010\u008b\u0001\u001a\u00030\u008c\u00012\b\u0010\u008d\u0001\u001a\u00030\u008e\u0001H\u0002J\u001b\u0010\u008f\u0001\u001a\n\u0012\u0005\u0012\u00030\u0091\u00010\u0090\u00012\b\u0010\u0092\u0001\u001a\u00030\u0080\u0001H\u0002J\u001b\u0010\u0093\u0001\u001a\n\u0012\u0005\u0012\u00030\u0094\u00010\u0090\u00012\b\u0010\u0095\u0001\u001a\u00030\u0096\u0001H\u0002J\u0012\u0010\u0097\u0001\u001a\u00020\"2\u0007\u0010\u0098\u0001\u001a\u00020cH\u0002J\u001b\u0010\u0099\u0001\u001a\u00020\"2\u0007\u0010\u0098\u0001\u001a\u00020c2\u0007\u0010\u009a\u0001\u001a\u00020\"H\u0002J?\u0010\u009b\u0001\u001a\u00020m2\u0007\u0010\u009c\u0001\u001a\u00020q2\b\u0010\u009d\u0001\u001a\u00030\u0086\u00012\r\u0010t\u001a\t\u0012\u0005\u0012\u00030\u0086\u00010u2\b\u0010p\u001a\u0004\u0018\u00010q2\b\u0010r\u001a\u0004\u0018\u00010sH\u0002J!\u0010\u009e\u0001\u001a\u00020m2\n\b\u0002\u0010p\u001a\u0004\u0018\u00010q2\n\b\u0002\u0010r\u001a\u0004\u0018\u00010sH\u0002J7\u0010\u009f\u0001\u001a\u00020m2\t\u0010\u009c\u0001\u001a\u0004\u0018\u00010q2\r\u0010t\u001a\t\u0012\u0005\u0012\u00030\u0086\u00010u2\b\u0010p\u001a\u0004\u0018\u00010q2\b\u0010r\u001a\u0004\u0018\u00010sH\u0016J\u001d\u0010 \u0001\u001a\u00020m2\b\u0010r\u001a\u0004\u0018\u00010s2\b\u0010p\u001a\u0004\u0018\u00010qH\u0016J\u001b\u0010¡\u0001\u001a\u00030¢\u00012\u000f\u0010£\u0001\u001a\n\u0012\u0005\u0012\u00030¤\u00010\u0090\u0001H\u0002J\u000b\u0010¥\u0001\u001a\u0004\u0018\u00010qH\u0016J5\u0010¦\u0001\u001a\u00020m2\u0007\u0010§\u0001\u001a\u00020q2\r\u0010t\u001a\t\u0012\u0005\u0012\u00030¨\u00010u2\b\u0010p\u001a\u0004\u0018\u00010q2\b\u0010r\u001a\u0004\u0018\u00010sH\u0016J\u0016\u0010©\u0001\u001a\u0005\u0018\u00010ª\u00012\b\u0010y\u001a\u0004\u0018\u00010zH\u0002J%\u0010«\u0001\u001a\u00030\u008e\u00012\b\u0010¬\u0001\u001a\u00030\u00ad\u00012\t\u0010®\u0001\u001a\u0004\u0018\u00010sH\u0000¢\u0006\u0003\b¯\u0001JL\u0010°\u0001\u001a\u00030\u008e\u00012\u000f\u0010£\u0001\u001a\n\u0012\u0005\u0012\u00030¤\u00010\u0090\u00012\u0011\u0010±\u0001\u001a\f\u0012\u0005\u0012\u00030²\u0001\u0018\u00010\u0090\u00012\u0011\u0010³\u0001\u001a\f\u0012\u0005\u0012\u00030\u008c\u0001\u0018\u00010\u0090\u00012\t\u0010®\u0001\u001a\u0004\u0018\u00010sH\u0002J_\u0010´\u0001\u001a\u00020m2\u000b\b\u0002\u0010µ\u0001\u001a\u0004\u0018\u00010x2\f\b\u0002\u0010¶\u0001\u001a\u0005\u0018\u00010·\u00012\n\b\u0002\u0010p\u001a\u0004\u0018\u00010q2\u0013\b\u0002\u0010¸\u0001\u001a\f\u0012\u0005\u0012\u00030\u0091\u0001\u0018\u00010\u0090\u00012\u0012\b\u0002\u0010¹\u0001\u001a\u000b\u0012\u0004\u0012\u00020m\u0018\u00010º\u0001H\u0000¢\u0006\u0003\b»\u0001J-\u0010¼\u0001\u001a\u0004\u0018\u00010x2\t\u0010\u007f\u001a\u0005\u0018\u00010\u0080\u00012\u0006\u0010y\u001a\u00020z2\r\u0010t\u001a\t\u0012\u0005\u0012\u00030\u0086\u00010uH\u0002J\n\u0010½\u0001\u001a\u00030¢\u0001H\u0016J \u0010¾\u0001\u001a\u00020m2\b\u0010¿\u0001\u001a\u00030ª\u00012\u000b\b\u0002\u0010À\u0001\u001a\u0004\u0018\u00010qH\u0002J\n\u0010Á\u0001\u001a\u00030¢\u0001H\u0016J\u0013\u0010Â\u0001\u001a\u00020m2\b\u0010y\u001a\u0004\u0018\u00010zH\u0016J>\u0010Ã\u0001\u001a\u00020m2\u0007\u0010§\u0001\u001a\u00020q2\u0007\u0010\u009c\u0001\u001a\u00020q2\r\u0010t\u001a\t\u0012\u0005\u0012\u00030\u0086\u00010u2\b\u0010p\u001a\u0004\u0018\u00010q2\b\u0010r\u001a\u0004\u0018\u00010sH\u0016J\u0018\u0010Ä\u0001\u001a\u00020\"2\u0007\u0010\u0098\u0001\u001a\u00020cH\u0000¢\u0006\u0003\bÅ\u0001J\t\u0010Æ\u0001\u001a\u00020mH\u0016J$\u0010Ç\u0001\u001a\u0005\u0018\u00010\u008e\u00012\b\u0010\u0087\u0001\u001a\u00030\u0088\u00012\u0006\u0010y\u001a\u00020zH\u0000¢\u0006\u0003\bÈ\u0001J&\u0010É\u0001\u001a\u00020m2\u0007\u0010t\u001a\u00030Ê\u00012\b\u0010r\u001a\u0004\u0018\u00010s2\b\u0010p\u001a\u0004\u0018\u00010qH\u0016J(\u0010Ë\u0001\u001a\u00020m2\n\b\u0002\u0010p\u001a\u0004\u0018\u00010q2\u000b\b\u0002\u0010À\u0001\u001a\u0004\u0018\u00010qH\u0000¢\u0006\u0003\bÌ\u0001J\u0014\u0010Í\u0001\u001a\u00030¢\u00012\b\u0010y\u001a\u0004\u0018\u00010zH\u0016Jc\u0010Î\u0001\u001a\u00020m2\u000f\u0010£\u0001\u001a\n\u0012\u0005\u0012\u00030¤\u00010\u0090\u00012\u0011\u0010±\u0001\u001a\f\u0012\u0005\u0012\u00030²\u0001\u0018\u00010\u0090\u00012\u0011\u0010³\u0001\u001a\f\u0012\u0005\u0012\u00030\u008c\u0001\u0018\u00010\u0090\u00012\r\u0010t\u001a\t\u0012\u0005\u0012\u00030\u0086\u00010u2\b\u0010p\u001a\u0004\u0018\u00010q2\b\u0010r\u001a\u0004\u0018\u00010sH\u0016J!\u0010Ï\u0001\u001a\u00020m2\n\b\u0002\u0010r\u001a\u0004\u0018\u00010s2\n\b\u0002\u0010p\u001a\u0004\u0018\u00010qH\u0002J'\u0010Ð\u0001\u001a\u00020m2\n\u0010Ñ\u0001\u001a\u0005\u0018\u00010\u0088\u00012\n\u0010Ò\u0001\u001a\u0005\u0018\u00010\u0088\u0001H\u0000¢\u0006\u0003\bÓ\u0001J'\u0010Ô\u0001\u001a\u00020m2\u0007\u0010Õ\u0001\u001a\u00020\"2\b\u0010p\u001a\u0004\u0018\u00010q2\t\u0010À\u0001\u001a\u0004\u0018\u00010qH\u0016J\u001a\u0010Ö\u0001\u001a\u00020\"2\t\u0010×\u0001\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0003\u0010Ø\u0001J\u0013\u0010Ù\u0001\u001a\u00020m2\b\u0010¿\u0001\u001a\u00030ª\u0001H\u0002J\t\u0010Ú\u0001\u001a\u00020mH\u0002J\u0014\u0010Û\u0001\u001a\u00030¢\u00012\b\u0010y\u001a\u0004\u0018\u00010zH\u0016J5\u0010Ü\u0001\u001a\u00020m2\b\u0010Ý\u0001\u001a\u00030\u008e\u00012\b\u0010r\u001a\u0004\u0018\u00010s2\b\u0010p\u001a\u0004\u0018\u00010q2\f\u0010t\u001a\b\u0012\u0004\u0012\u00020v0uH\u0016J5\u0010Þ\u0001\u001a\u00020m2\b\u0010ß\u0001\u001a\u00030\u00ad\u00012\b\u0010r\u001a\u0004\u0018\u00010s2\b\u0010p\u001a\u0004\u0018\u00010q2\f\u0010t\u001a\b\u0012\u0004\u0012\u00020v0uH\u0016J4\u0010à\u0001\u001a\u00020m2\u0007\u0010á\u0001\u001a\u00020q2\f\u0010t\u001a\b\u0012\u0004\u0012\u00020v0u2\b\u0010p\u001a\u0004\u0018\u00010q2\b\u0010r\u001a\u0004\u0018\u00010sH\u0016J\"\u0010â\u0001\u001a\u00030ã\u0001*\u00030ã\u00012\u000b\b\u0002\u0010ä\u0001\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0003\u0010å\u0001R\u001e\u0010\u0003\u001a\u00020\u00048\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\n8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00108\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u00020\u00168\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001b\u001a\u00020\u001c8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010#\u001a\u00020$8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001e\u0010)\u001a\u00020*8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001e\u0010/\u001a\u0002008\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R(\u00107\u001a\u0004\u0018\u0001062\b\u00105\u001a\u0004\u0018\u0001068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001e\u0010<\u001a\u00020=8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001c\u0010B\u001a\u00020C8\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bD\u0010\u0002\u001a\u0004\bE\u0010FR\u0012\u0010G\u001a\u00060HR\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020JX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020LX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010M\u001a\u00020N8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u001e\u0010S\u001a\u00020T8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u001e\u0010Y\u001a\u00020Z8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u0010\u0010_\u001a\u00020`X\u0082\u0004¢\u0006\u0004\n\u0002\u0010aR\u000e\u0010b\u001a\u00020cX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010d\u001a\u00020e8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\u0016\u0010j\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010kX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006è\u0001"}, d2 = {"Lcom/disney/id/android/OneIDSession;", "Lcom/disney/id/android/Session;", "()V", "appContext", "Landroid/content/Context;", "getAppContext$OneID_release", "()Landroid/content/Context;", "setAppContext$OneID_release", "(Landroid/content/Context;)V", "configHandler", "Lcom/disney/id/android/ConfigHandler;", "getConfigHandler$OneID_release", "()Lcom/disney/id/android/ConfigHandler;", "setConfigHandler$OneID_release", "(Lcom/disney/id/android/ConfigHandler;)V", "connectivity", "Lcom/disney/id/android/Connectivity;", "getConnectivity$OneID_release", "()Lcom/disney/id/android/Connectivity;", "setConnectivity$OneID_release", "(Lcom/disney/id/android/Connectivity;)V", "gcService", "Lcom/disney/id/android/services/GCService;", "getGcService$OneID_release", "()Lcom/disney/id/android/services/GCService;", "setGcService$OneID_release", "(Lcom/disney/id/android/services/GCService;)V", "guestHandler", "Lcom/disney/id/android/GuestHandler;", "getGuestHandler$OneID_release", "()Lcom/disney/id/android/GuestHandler;", "setGuestHandler$OneID_release", "(Lcom/disney/id/android/GuestHandler;)V", "guestStalenessTTLInMilliseconds", "", "headlessListenerHolder", "Lcom/disney/id/android/HeadlessListenerHolder;", "getHeadlessListenerHolder$OneID_release", "()Lcom/disney/id/android/HeadlessListenerHolder;", "setHeadlessListenerHolder$OneID_release", "(Lcom/disney/id/android/HeadlessListenerHolder;)V", "logger", "Lcom/disney/id/android/logging/Logger;", "getLogger$OneID_release", "()Lcom/disney/id/android/logging/Logger;", "setLogger$OneID_release", "(Lcom/disney/id/android/logging/Logger;)V", "oneIdStorage", "Lcom/disney/id/android/localdata/ExposedStorage;", "getOneIdStorage$OneID_release", "()Lcom/disney/id/android/localdata/ExposedStorage;", "setOneIdStorage$OneID_release", "(Lcom/disney/id/android/localdata/ExposedStorage;)V", "value", "Lcom/disney/id/android/Session$Owner;", "owner", "getOwner", "()Lcom/disney/id/android/Session$Owner;", "setOwner", "(Lcom/disney/id/android/Session$Owner;)V", OneIDRecoveryContext.RECOVERY_CONTEXT, "Lcom/disney/id/android/RecoveryContext;", "getRecoveryContext$OneID_release", "()Lcom/disney/id/android/RecoveryContext;", "setRecoveryContext$OneID_release", "(Lcom/disney/id/android/RecoveryContext;)V", "refreshHandler", "Landroid/os/Handler;", "getRefreshHandler$OneID_release$annotations", "getRefreshHandler$OneID_release", "()Landroid/os/Handler;", "refreshRunner", "Lcom/disney/id/android/OneIDSession$RefreshRunner;", "refreshThread", "Landroid/os/HandlerThread;", "refreshingToken", "Ljava/util/concurrent/atomic/AtomicBoolean;", "scalpController", "Lcom/disney/id/android/SCALPController;", "getScalpController$OneID_release", "()Lcom/disney/id/android/SCALPController;", "setScalpController$OneID_release", "(Lcom/disney/id/android/SCALPController;)V", "storage", "Lcom/disney/id/android/localdata/LocalStorage;", "getStorage$OneID_release", "()Lcom/disney/id/android/localdata/LocalStorage;", "setStorage$OneID_release", "(Lcom/disney/id/android/localdata/LocalStorage;)V", "swid", "Lcom/disney/id/android/SWID;", "getSwid$OneID_release", "()Lcom/disney/id/android/SWID;", "setSwid$OneID_release", "(Lcom/disney/id/android/SWID;)V", "tokenConnectivityListener", "com/disney/id/android/OneIDSession$tokenConnectivityListener$1", "Lcom/disney/id/android/OneIDSession$tokenConnectivityListener$1;", "tokenRefreshRetryAttempts", "", "tracker", "Lcom/disney/id/android/tracker/Tracker;", "getTracker$OneID_release", "()Lcom/disney/id/android/tracker/Tracker;", "setTracker$OneID_release", "(Lcom/disney/id/android/tracker/Tracker;)V", "weakOwner", "Ljava/lang/ref/WeakReference;", "beginRecovery", "", "lookupValue", "Lcom/disney/id/android/LookupValue;", "conversationId", "", LightboxActivity.CONFIGS_EXTRA, "Lcom/disney/id/android/OptionalConfigs;", "callback", "Lcom/disney/id/android/OneIDCallback;", "Lcom/disney/id/android/OneIDCallbackData;", "buildErrorFromOnError", "Lcom/disney/id/android/OneIDError;", "trackerEventKey", "Lcom/disney/id/android/tracker/TrackerEventKey;", "throwable", "", "loggerMessage", "buildErrorFromResponse", "errorBody", "Lcom/disney/id/android/services/GCResponseError;", "buildErrorFromResponseFailure", "response", "Lretrofit2/Response;", "buildErrorInvalidJson", "buildGuestCallbackData", "Lcom/disney/id/android/GuestCallbackData;", Guest.DATA, "Lcom/google/gson/JsonElement;", "ppuError", "Lcom/disney/id/android/services/BaseGCResponse;", "buildLegalDetail", "Lcom/disney/id/android/LegalDetail;", "disclosure", "Lcom/google/gson/JsonObject;", "buildPPUList", "", "Lcom/disney/id/android/PPU;", "responseError", "buildPlainTextLinks", "Lcom/disney/id/android/PlainTextLink;", "linkElements", "Lcom/google/gson/JsonArray;", "calculateRefreshIntervalForExpiredToken", "attemptCount", "calculateRefreshIntervalForValidToken", "tokenTTL", "changePassword", "password", "guestData", "clearLocalStorage", "completeRecovery", "end", "getAutogenerateUsernameQuery", "", "fields", "Lcom/disney/id/android/Field;", "getCountryCode", "getGuestFlow", "loginValue", "Lcom/disney/id/android/GuestFlowCallbackData;", "getGuestObject", "Lcom/disney/id/android/Guest;", "getNewsletterBodyForLoggedOutUser", "buDetails", "Lcom/disney/id/android/NewsletterDetails;", "options", "getNewsletterBodyForLoggedOutUser$OneID_release", "getRegisterBody", "marketing", "Lcom/disney/id/android/MarketingDetail;", "legal", "handleCompletions", "error", "ppuData", "Lorg/json/JSONObject;", "ppus", "onCompletion", "Lkotlin/Function0;", "handleCompletions$OneID_release", "handleGuestError", "highTrust", "initiateScheduledRefresh", "guest", "sourceEventInfo", "isLoggedIn", "loadGuestFromStorage", BridgeResult.LOGIN, "nextTokenRefreshInterval", "nextTokenRefreshInterval$OneID_release", "notifyOwnerOfLogout", "processNewToken", "processNewToken$OneID_release", "refreshGuest", "Lcom/disney/id/android/Session$ResultCallback;", "refreshToken", "refreshToken$OneID_release", "refreshTokenExpired", BridgeResult.REGISTER, "remoteLogout", "saveGuestOrTokenToStorage", "guestJsonElement", "tokenJsonElement", "saveGuestOrTokenToStorage$OneID_release", "scheduleTokenRefresh", "delayUntilRefresh", "secondsUntilExpiration", "timestamp", "(Ljava/lang/Long;)J", "setExpiration", "setGuestFreshnessTimestamp", "shouldGuestBeRefreshed", "updateGuest", "updateBody", "updateMarketing", "newsletterDetails", "validateOTP", "otp", "setAccessTokenExpiration", "Lcom/disney/id/android/Token;", "exp", "(Lcom/disney/id/android/Token;Ljava/lang/Long;)Lcom/disney/id/android/Token;", "Companion", "RefreshRunner", "OneID_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class OneIDSession implements Session {
    private static final String EXPIRED_TOKEN_KEY = "expireToken";
    private static final String JWTENABLED_KEY = "JWTEnabled";
    private static final long MINIMUM_REFRESH_TIME = 30;
    private static final long RAPID_REFRESH_THRESHOLD = 480;
    public static final String lastDateRetrievedKey = "lastDateRetrieved";

    @Inject
    public Context appContext;

    @Inject
    public ConfigHandler configHandler;

    @Inject
    public Connectivity connectivity;

    @Inject
    public GCService gcService;

    @Inject
    public GuestHandler guestHandler;

    @Inject
    public HeadlessListenerHolder headlessListenerHolder;

    @Inject
    public Logger logger;

    @Inject
    public ExposedStorage oneIdStorage;

    @Inject
    public RecoveryContext recoveryContext;
    private final Handler refreshHandler;
    private final RefreshRunner refreshRunner;
    private final HandlerThread refreshThread;

    @Inject
    public SCALPController scalpController;

    @Inject
    public LocalStorage storage;

    @Inject
    public SWID swid;
    private final OneIDSession$tokenConnectivityListener$1 tokenConnectivityListener;
    private int tokenRefreshRetryAttempts;

    @Inject
    public Tracker tracker;
    private WeakReference<Session.Owner> weakOwner;
    private static final String TAG = "OneIDSession";
    private long guestStalenessTTLInMilliseconds = 86400000;
    private AtomicBoolean refreshingToken = new AtomicBoolean(false);

    public static /* synthetic */ void getRefreshHandler$OneID_release$annotations() {
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [com.disney.id.android.OneIDSession$tokenConnectivityListener$1] */
    public OneIDSession() {
        OneIDDagger.getComponent().inject(this);
        HandlerThread handlerThread = new HandlerThread("OneID Token Refresh");
        this.refreshThread = handlerThread;
        handlerThread.start();
        this.refreshHandler = new Handler(handlerThread.getLooper());
        this.refreshRunner = new RefreshRunner();
        this.tokenConnectivityListener = new Connectivity.Listener() { // from class: com.disney.id.android.OneIDSession$tokenConnectivityListener$1
            @Override // com.disney.id.android.Connectivity.Listener
            public void onConnected() {
                Logger logger$OneID_release = this.this$0.getLogger$OneID_release();
                String str = OneIDSession.TAG;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
                Logger.DefaultImpls.d$default(logger$OneID_release, str, "Received onConnect", null, 4, null);
                Guest guest = this.this$0.getGuestHandler$OneID_release().get();
                if (guest != null) {
                    this.this$0.initiateScheduledRefresh(guest, "source(onConnected)");
                }
            }

            @Override // com.disney.id.android.Connectivity.Listener
            public void onDisconnected() {
                Logger logger$OneID_release = this.this$0.getLogger$OneID_release();
                String str = OneIDSession.TAG;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
                Logger.DefaultImpls.d$default(logger$OneID_release, str, "Received onDisconnect", null, 4, null);
                this.this$0.getRefreshHandler().removeCallbacks(this.this$0.refreshRunner);
            }
        };
    }

    public final Context getAppContext$OneID_release() {
        Context context = this.appContext;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appContext");
        return null;
    }

    public final void setAppContext$OneID_release(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.appContext = context;
    }

    public final Logger getLogger$OneID_release() {
        Logger logger = this.logger;
        if (logger != null) {
            return logger;
        }
        Intrinsics.throwUninitializedPropertyAccessException("logger");
        return null;
    }

    public final void setLogger$OneID_release(Logger logger) {
        Intrinsics.checkNotNullParameter(logger, "<set-?>");
        this.logger = logger;
    }

    public final Connectivity getConnectivity$OneID_release() {
        Connectivity connectivity = this.connectivity;
        if (connectivity != null) {
            return connectivity;
        }
        Intrinsics.throwUninitializedPropertyAccessException("connectivity");
        return null;
    }

    public final void setConnectivity$OneID_release(Connectivity connectivity) {
        Intrinsics.checkNotNullParameter(connectivity, "<set-?>");
        this.connectivity = connectivity;
    }

    public final LocalStorage getStorage$OneID_release() {
        LocalStorage localStorage = this.storage;
        if (localStorage != null) {
            return localStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("storage");
        return null;
    }

    public final void setStorage$OneID_release(LocalStorage localStorage) {
        Intrinsics.checkNotNullParameter(localStorage, "<set-?>");
        this.storage = localStorage;
    }

    public final ExposedStorage getOneIdStorage$OneID_release() {
        ExposedStorage exposedStorage = this.oneIdStorage;
        if (exposedStorage != null) {
            return exposedStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("oneIdStorage");
        return null;
    }

    public final void setOneIdStorage$OneID_release(ExposedStorage exposedStorage) {
        Intrinsics.checkNotNullParameter(exposedStorage, "<set-?>");
        this.oneIdStorage = exposedStorage;
    }

    public final ConfigHandler getConfigHandler$OneID_release() {
        ConfigHandler configHandler = this.configHandler;
        if (configHandler != null) {
            return configHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("configHandler");
        return null;
    }

    public final void setConfigHandler$OneID_release(ConfigHandler configHandler) {
        Intrinsics.checkNotNullParameter(configHandler, "<set-?>");
        this.configHandler = configHandler;
    }

    public final SWID getSwid$OneID_release() {
        SWID swid = this.swid;
        if (swid != null) {
            return swid;
        }
        Intrinsics.throwUninitializedPropertyAccessException("swid");
        return null;
    }

    public final void setSwid$OneID_release(SWID swid) {
        Intrinsics.checkNotNullParameter(swid, "<set-?>");
        this.swid = swid;
    }

    public final GuestHandler getGuestHandler$OneID_release() {
        GuestHandler guestHandler = this.guestHandler;
        if (guestHandler != null) {
            return guestHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("guestHandler");
        return null;
    }

    public final void setGuestHandler$OneID_release(GuestHandler guestHandler) {
        Intrinsics.checkNotNullParameter(guestHandler, "<set-?>");
        this.guestHandler = guestHandler;
    }

    public final Tracker getTracker$OneID_release() {
        Tracker tracker = this.tracker;
        if (tracker != null) {
            return tracker;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tracker");
        return null;
    }

    public final void setTracker$OneID_release(Tracker tracker) {
        Intrinsics.checkNotNullParameter(tracker, "<set-?>");
        this.tracker = tracker;
    }

    public final GCService getGcService$OneID_release() {
        GCService gCService = this.gcService;
        if (gCService != null) {
            return gCService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("gcService");
        return null;
    }

    public final void setGcService$OneID_release(GCService gCService) {
        Intrinsics.checkNotNullParameter(gCService, "<set-?>");
        this.gcService = gCService;
    }

    public final SCALPController getScalpController$OneID_release() {
        SCALPController sCALPController = this.scalpController;
        if (sCALPController != null) {
            return sCALPController;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scalpController");
        return null;
    }

    public final void setScalpController$OneID_release(SCALPController sCALPController) {
        Intrinsics.checkNotNullParameter(sCALPController, "<set-?>");
        this.scalpController = sCALPController;
    }

    public final RecoveryContext getRecoveryContext$OneID_release() {
        RecoveryContext recoveryContext = this.recoveryContext;
        if (recoveryContext != null) {
            return recoveryContext;
        }
        Intrinsics.throwUninitializedPropertyAccessException(OneIDRecoveryContext.RECOVERY_CONTEXT);
        return null;
    }

    public final void setRecoveryContext$OneID_release(RecoveryContext recoveryContext) {
        Intrinsics.checkNotNullParameter(recoveryContext, "<set-?>");
        this.recoveryContext = recoveryContext;
    }

    public final HeadlessListenerHolder getHeadlessListenerHolder$OneID_release() {
        HeadlessListenerHolder headlessListenerHolder = this.headlessListenerHolder;
        if (headlessListenerHolder != null) {
            return headlessListenerHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headlessListenerHolder");
        return null;
    }

    public final void setHeadlessListenerHolder$OneID_release(HeadlessListenerHolder headlessListenerHolder) {
        Intrinsics.checkNotNullParameter(headlessListenerHolder, "<set-?>");
        this.headlessListenerHolder = headlessListenerHolder;
    }

    /* JADX INFO: renamed from: getRefreshHandler$OneID_release, reason: from getter */
    public final Handler getRefreshHandler() {
        return this.refreshHandler;
    }

    /* JADX INFO: compiled from: OneIDSession.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\r\u001a\u00020\u000eH\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/disney/id/android/OneIDSession$RefreshRunner;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "(Lcom/disney/id/android/OneIDSession;)V", "conversationId", "", "getConversationId", "()Ljava/lang/String;", "setConversationId", "(Ljava/lang/String;)V", "sourceEventInfo", "getSourceEventInfo", "setSourceEventInfo", "run", "", "OneID_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public final class RefreshRunner implements Runnable {
        private String conversationId;
        private String sourceEventInfo;

        public RefreshRunner() {
        }

        public final String getConversationId() {
            return this.conversationId;
        }

        public final void setConversationId(String str) {
            this.conversationId = str;
        }

        public final String getSourceEventInfo() {
            return this.sourceEventInfo;
        }

        public final void setSourceEventInfo(String str) {
            this.sourceEventInfo = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            OneIDSession.this.refreshToken$OneID_release(this.conversationId, this.sourceEventInfo);
            this.conversationId = null;
            this.sourceEventInfo = null;
        }
    }

    @Override // com.disney.id.android.Session
    public Session.Owner getOwner() {
        WeakReference<Session.Owner> weakReference = this.weakOwner;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // com.disney.id.android.Session
    public void setOwner(Session.Owner owner) {
        this.weakOwner = owner != null ? new WeakReference<>(owner) : null;
    }

    @Override // com.disney.id.android.Session
    public boolean refreshTokenExpired(TrackerEventKey trackerEventKey) {
        Token token$OneID_release;
        Long refreshExp;
        Guest guestObject = getGuestObject(trackerEventKey);
        if (guestObject == null || (token$OneID_release = guestObject.getToken$OneID_release()) == null || (refreshExp = token$OneID_release.getRefreshExp()) == null) {
            return true;
        }
        return new Date(refreshExp.longValue()).before(new Date());
    }

    private final Guest getGuestObject(TrackerEventKey trackerEventKey) {
        JsonElement jsonElement;
        Object objFromJson;
        Object objFromJson2;
        String str = getStorage$OneID_release().get(getConfigHandler$OneID_release().get().getClientId() + ".guest");
        Guest guest = null;
        if (str != null) {
            Gson gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
            try {
                if (!(gsonCreateStandardGson$default instanceof Gson)) {
                    objFromJson2 = gsonCreateStandardGson$default.fromJson(str, JsonElement.class);
                } else {
                    Gson gson = gsonCreateStandardGson$default;
                    objFromJson2 = GsonInstrumentation.fromJson(gsonCreateStandardGson$default, str, JsonElement.class);
                }
                jsonElement = (JsonElement) objFromJson2;
            } catch (Exception e) {
                OneIDTrackerEvent event = getTracker$OneID_release().getEvent(trackerEventKey);
                if (event != null) {
                    event.appendCodes$OneID_release("INVALID_JSON", OneIDTrackerEvent.ERROR_CATEGORY_CLIENT_FAILURE, "error(rawguestloadfailure)");
                }
                Logger logger$OneID_release = getLogger$OneID_release();
                String str2 = TAG;
                Intrinsics.checkNotNullExpressionValue(str2, "TAG");
                logger$OneID_release.e(str2, "Invalid guest or token object found in storage", e);
                jsonElement = null;
            }
            try {
                if (!(gsonCreateStandardGson$default instanceof Gson)) {
                    objFromJson = gsonCreateStandardGson$default.fromJson(str, Guest.class);
                } else {
                    Gson gson2 = gsonCreateStandardGson$default;
                    objFromJson = GsonInstrumentation.fromJson(gsonCreateStandardGson$default, str, Guest.class);
                }
                guest = (Guest) objFromJson;
            } catch (Exception e2) {
                OneIDTrackerEvent event2 = getTracker$OneID_release().getEvent(trackerEventKey);
                if (event2 != null) {
                    event2.appendCodes$OneID_release("INVALID_JSON", OneIDTrackerEvent.ERROR_CATEGORY_CLIENT_FAILURE, "error(guestloadfailure)");
                }
                Logger logger$OneID_release2 = getLogger$OneID_release();
                String str3 = TAG;
                Intrinsics.checkNotNullExpressionValue(str3, "TAG");
                logger$OneID_release2.e(str3, "Invalid guest object found in storage.  Guest not loaded", e2);
            }
            if (guest != null) {
                setExpiration(guest);
                guest.setRawGuest$OneID_release(jsonElement);
            }
        }
        return guest;
    }

    @Override // com.disney.id.android.Session
    public boolean shouldGuestBeRefreshed(TrackerEventKey trackerEventKey) {
        OneIDTrackerEvent event;
        Object objFromJson;
        String str = getStorage$OneID_release().get(getConfigHandler$OneID_release().get().getClientId() + ".lastDateRetrieved");
        long guestLastRetrieved = 0;
        if (str != null) {
            Gson gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
            try {
                if (!(gsonCreateStandardGson$default instanceof Gson)) {
                    objFromJson = gsonCreateStandardGson$default.fromJson(str, GuestFreshnessTimestamp.class);
                } else {
                    Gson gson = gsonCreateStandardGson$default;
                    objFromJson = GsonInstrumentation.fromJson(gsonCreateStandardGson$default, str, GuestFreshnessTimestamp.class);
                }
                guestLastRetrieved = ((GuestFreshnessTimestamp) objFromJson).getGuestLastRetrieved();
            } catch (Exception e) {
                if (trackerEventKey != null && (event = getTracker$OneID_release().getEvent(trackerEventKey)) != null) {
                    event.appendCodes$OneID_release("INVALID_JSON", OneIDTrackerEvent.ERROR_CATEGORY_CLIENT_FAILURE, "error(lastDateRetrieved)");
                }
                Logger logger$OneID_release = getLogger$OneID_release();
                String str2 = TAG;
                Intrinsics.checkNotNullExpressionValue(str2, "TAG");
                logger$OneID_release.e(str2, "Invalid last retrieved date found in storage.  date not loaded", e);
            }
        }
        return new Date().getTime() - guestLastRetrieved > this.guestStalenessTTLInMilliseconds;
    }

    @Override // com.disney.id.android.Session
    public void loadGuestFromStorage(TrackerEventKey trackerEventKey) {
        String swid;
        Logger logger$OneID_release = getLogger$OneID_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, str, "Loading guest from storage", null, 4, null);
        Guest guestObject = getGuestObject(trackerEventKey);
        getGuestHandler$OneID_release().set(guestObject);
        if (guestObject != null) {
            if (isLoggedIn()) {
                getConnectivity$OneID_release().addListener(this.tokenConnectivityListener);
                initiateScheduledRefresh(guestObject, "source(loadGuestFromStorage)");
            }
            Token token$OneID_release = guestObject.getToken$OneID_release();
            if (token$OneID_release == null || (swid = token$OneID_release.getSwid()) == null) {
                return;
            }
            getSwid$OneID_release().set(swid);
            Logger logger$OneID_release2 = getLogger$OneID_release();
            Intrinsics.checkNotNullExpressionValue(str, "TAG");
            Logger.DefaultImpls.d$default(logger$OneID_release2, str, "Guest loaded // " + swid, null, 4, null);
        }
    }

    private final void setExpiration(Guest guest) {
        if (guest.getToken$OneID_release() == null || !getOneIdStorage$OneID_release().getBoolean(EXPIRED_TOKEN_KEY, false)) {
            return;
        }
        long time = new Date().getTime() - ((long) 600);
        Token token$OneID_release = guest.getToken$OneID_release();
        guest.setToken$OneID_release(token$OneID_release != null ? setAccessTokenExpiration(token$OneID_release, Long.valueOf(time)) : null);
    }

    static /* synthetic */ Token setAccessTokenExpiration$default(OneIDSession oneIDSession, Token token, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            l = token.getAccessExp();
        }
        return oneIDSession.setAccessTokenExpiration(token, l);
    }

    private final Token setAccessTokenExpiration(Token token, Long l) {
        return Token.copy$default(token, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, l, null, null, 229375, null);
    }

    static /* synthetic */ void initiateScheduledRefresh$default(OneIDSession oneIDSession, Guest guest, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        oneIDSession.initiateScheduledRefresh(guest, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initiateScheduledRefresh(Guest guest, String sourceEventInfo) {
        Token token$OneID_release;
        Logger logger$OneID_release = getLogger$OneID_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, str, "Initiating scheduled refresh sequence", null, 4, null);
        this.refreshHandler.removeCallbacks(this.refreshRunner);
        this.tokenRefreshRetryAttempts = 0;
        if (!getConnectivity$OneID_release().isConnected() || (token$OneID_release = guest.getToken$OneID_release()) == null) {
            return;
        }
        long jSecondsUntilExpiration = secondsUntilExpiration(token$OneID_release.getAccessExp());
        long jRoundToLong = jSecondsUntilExpiration < 30 ? 0L : MathKt.roundToLong(jSecondsUntilExpiration * 0.9d);
        Logger logger$OneID_release2 = getLogger$OneID_release();
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release2, str, "Scheduling initial refresh of token in " + jRoundToLong + " seconds", null, 4, null);
        scheduleTokenRefresh(jRoundToLong, null, sourceEventInfo);
    }

    private final long secondsUntilExpiration(Long timestamp) {
        return ((timestamp != null ? new Date(timestamp.longValue()) : new Date()).getTime() - new Date().getTime()) / 1000;
    }

    private static final void scheduleTokenRefresh$scheduleRefresh(OneIDSession oneIDSession, long j, long j2, String str, String str2) {
        Logger logger$OneID_release = oneIDSession.getLogger$OneID_release();
        String str3 = TAG;
        Intrinsics.checkNotNullExpressionValue(str3, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, str3, "Clearing refresh runner before reschedule", null, 4, null);
        oneIDSession.refreshHandler.removeCallbacks(oneIDSession.refreshRunner);
        if (j >= 0) {
            Logger logger$OneID_release2 = oneIDSession.getLogger$OneID_release();
            Intrinsics.checkNotNullExpressionValue(str3, "TAG");
            Logger.DefaultImpls.d$default(logger$OneID_release2, str3, "Posting refresh runner with " + j2 + "ms delay", null, 4, null);
            oneIDSession.refreshRunner.setConversationId(str);
            oneIDSession.refreshRunner.setSourceEventInfo(str2);
            oneIDSession.refreshHandler.postDelayed(oneIDSession.refreshRunner, j2);
        }
    }

    @Override // com.disney.id.android.Session
    public void scheduleTokenRefresh(long delayUntilRefresh, String conversationId, String sourceEventInfo) {
        long j = delayUntilRefresh * 1000;
        if (this.refreshingToken.get()) {
            Logger logger$OneID_release = getLogger$OneID_release();
            String str = TAG;
            Intrinsics.checkNotNullExpressionValue(str, "TAG");
            Logger.DefaultImpls.w$default(logger$OneID_release, str, "Token refresh happening already, consolidating requests", null, 4, null);
            return;
        }
        scheduleTokenRefresh$scheduleRefresh(this, delayUntilRefresh, j, conversationId, sourceEventInfo);
    }

    private final long calculateRefreshIntervalForExpiredToken(int attemptCount) {
        if (attemptCount == 0) {
            return 30L;
        }
        if (attemptCount > 12) {
            return 3600L;
        }
        return Math.min((long) (calculateRefreshIntervalForExpiredToken(attemptCount - 1) * 1.5d), 3600L);
    }

    private final long calculateRefreshIntervalForValidToken(int attemptCount, long tokenTTL) {
        long j = (long) (tokenTTL * (attemptCount == 0 ? 0.9d : 0.5d));
        if (tokenTTL < RAPID_REFRESH_THRESHOLD) {
            return Math.max(j, 30L);
        }
        return Math.max(j, 300L);
    }

    public final long nextTokenRefreshInterval$OneID_release(int attemptCount) {
        Token token$OneID_release;
        Logger logger$OneID_release = getLogger$OneID_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, str, "Calculating refresh interval for attempt " + attemptCount, null, 4, null);
        if (!isLoggedIn()) {
            return -1L;
        }
        Guest guest = getGuestHandler$OneID_release().get();
        long jSecondsUntilExpiration = secondsUntilExpiration((guest == null || (token$OneID_release = guest.getToken$OneID_release()) == null) ? null : token$OneID_release.getAccessExp());
        if (jSecondsUntilExpiration <= 0) {
            return calculateRefreshIntervalForExpiredToken(attemptCount);
        }
        return calculateRefreshIntervalForValidToken(attemptCount, jSecondsUntilExpiration);
    }

    public final JsonObject processNewToken$OneID_release(JsonElement data, TrackerEventKey trackerEventKey) {
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(data, Guest.DATA);
        Intrinsics.checkNotNullParameter(trackerEventKey, "trackerEventKey");
        JsonObject asJsonObject = null;
        try {
            JsonObject asJsonObject2 = data.getAsJsonObject();
            if (asJsonObject2 != null && (jsonElement = asJsonObject2.get("token")) != null) {
                asJsonObject = jsonElement.getAsJsonObject();
            }
        } catch (Exception e) {
            Logger logger$OneID_release = getLogger$OneID_release();
            String str = TAG;
            Intrinsics.checkNotNullExpressionValue(str, "TAG");
            logger$OneID_release.e(str, "Invalid token json", e);
            OneIDTrackerEvent event = getTracker$OneID_release().getEvent(trackerEventKey);
            if (event != null) {
                event.appendCodes$OneID_release("INVALID_JSON", "UNKNOWN_ERROR", "exception(" + e.getMessage() + ")");
            }
        }
        if (asJsonObject != null) {
            asJsonObject.addProperty("created", new SimpleDateFormat(StringPatterns.dateFormatPattern, Locale.US).format(new Date()));
        }
        return asJsonObject;
    }

    public static /* synthetic */ void refreshToken$OneID_release$default(OneIDSession oneIDSession, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        oneIDSession.refreshToken$OneID_release(str, str2);
    }

    public final void refreshToken$OneID_release(final String conversationId, String sourceEventInfo) {
        Token token$OneID_release;
        String str = sourceEventInfo;
        if (!this.refreshingToken.compareAndSet(false, true)) {
            Logger logger$OneID_release = getLogger$OneID_release();
            String str2 = TAG;
            Intrinsics.checkNotNullExpressionValue(str2, "TAG");
            Logger.DefaultImpls.wtf$default(logger$OneID_release, str2, "Attempting to refresh token while already refreshing", null, 4, null);
            return;
        }
        Logger logger$OneID_release2 = getLogger$OneID_release();
        String str3 = TAG;
        Intrinsics.checkNotNullExpressionValue(str3, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release2, str3, "Attempting to refresh token", null, 4, null);
        if (Thread.currentThread().getId() != this.refreshThread.getId()) {
            Logger logger$OneID_release3 = getLogger$OneID_release();
            Intrinsics.checkNotNullExpressionValue(str3, "TAG");
            Logger.DefaultImpls.w$default(logger$OneID_release3, str3, "Refresh token should only occur via the refresh handler thread", null, 4, null);
            if (str == null) {
                str = "incorrect(thread)";
            } else {
                String str4 = ((Object) str) + ",incorrect(thread)";
            }
        }
        String externalRefreshToken = getGuestHandler$OneID_release().getExternalRefreshToken();
        if (externalRefreshToken != null) {
            String str5 = "externaltoken(" + StringExtensionsKt.truncateFromStart$default(externalRefreshToken, 0, false, 3, null) + ")";
            if (str == null) {
                str = str5;
            } else {
                String str6 = ((Object) str) + "," + str5;
            }
        }
        final TrackerEventKey trackerEventKeyStartTransactionEvent$default = Tracker.DefaultImpls.startTransactionEvent$default(getTracker$OneID_release(), conversationId, EventAction.SERVICE_REFRESH_TOKEN, getSwid$OneID_release().get(), str, null, 16, null);
        if (!getConnectivity$OneID_release().isConnected()) {
            Logger logger$OneID_release4 = getLogger$OneID_release();
            Intrinsics.checkNotNullExpressionValue(str3, "TAG");
            Logger.DefaultImpls.d$default(logger$OneID_release4, str3, "No connection.  Not attempting token refresh.", null, 4, null);
            Tracker tracker$OneID_release = getTracker$OneID_release();
            OneIDTrackerEvent event = tracker$OneID_release.getEvent(trackerEventKeyStartTransactionEvent$default);
            if (event != null) {
                OneIDTrackerEvent.appendCodes$OneID_release$default(event, "NO_CONNECTION", OneIDTrackerEvent.ERROR_CATEGORY_FAILURE_BY_DESIGN, null, 4, null);
            }
            Tracker.DefaultImpls.finishEvent$default(tracker$OneID_release, trackerEventKeyStartTransactionEvent$default, false, null, null, null, false, 62, null);
            handleCompletions$OneID_release$default(this, new OneIDError("NO_CONNECTION", null, null, 6, null), null, null, null, null, 30, null);
            return;
        }
        final boolean z = externalRefreshToken != null;
        if (externalRefreshToken == null) {
            Guest guest = getGuestHandler$OneID_release().get();
            externalRefreshToken = (guest == null || (token$OneID_release = guest.getToken$OneID_release()) == null) ? null : token$OneID_release.getRefreshToken();
        }
        if (externalRefreshToken != null) {
            Logger logger$OneID_release5 = getLogger$OneID_release();
            Intrinsics.checkNotNullExpressionValue(str3, "TAG");
            Logger.DefaultImpls.d$default(logger$OneID_release5, str3, "Enqueueing refresh call", null, 4, null);
            Boolean optionalBoolean = getOneIdStorage$OneID_release().getOptionalBoolean(JWTENABLED_KEY, null);
            (optionalBoolean != null ? getGcService$OneID_release().refreshAuth(trackerEventKeyStartTransactionEvent$default.getId(), trackerEventKeyStartTransactionEvent$default.getActionName(), optionalBoolean, MapsKt.mapOf(TuplesKt.to("refreshToken", externalRefreshToken))) : getGcService$OneID_release().refreshAuth(trackerEventKeyStartTransactionEvent$default.getId(), trackerEventKeyStartTransactionEvent$default.getActionName(), MapsKt.mapOf(TuplesKt.to("refreshToken", externalRefreshToken)))).enqueue(new TypeToken<BaseGCResponse<JsonElement>>() { // from class: com.disney.id.android.OneIDSession$refreshToken$3$typeToken$1
            }, new GCErrorHandlingAdapter.GCCallback<BaseGCResponse<JsonElement>>() { // from class: com.disney.id.android.OneIDSession$refreshToken$3$1
                /* JADX WARN: Code duplicated, block: B:71:0x0287 A[RETURN] */
                @Override // com.disney.id.android.services.GCErrorHandlingAdapter.GCCallback
                public void onResponseSuccess(Response<BaseGCResponse<JsonElement>> response, Response<BaseGCResponse<JsonElement>> unconvertedResponse) throws JSONException {
                    String keyErrorCode;
                    List list;
                    String str7;
                    JsonElement jsonElement;
                    TrackerEventKey trackerEventKey;
                    String str8;
                    List listBuildPPUList;
                    Intrinsics.checkNotNullParameter(response, "response");
                    Intrinsics.checkNotNullParameter(unconvertedResponse, "unconvertedResponse");
                    Logger logger$OneID_release6 = this.this$0.getLogger$OneID_release();
                    String str9 = OneIDSession.TAG;
                    Intrinsics.checkNotNullExpressionValue(str9, "access$getTAG$cp(...)");
                    Logger.DefaultImpls.d$default(logger$OneID_release6, str9, "refreshToken // onResponseSuccess", null, 4, null);
                    OneIDTrackerEvent event2 = this.this$0.getTracker$OneID_release().getEvent(trackerEventKeyStartTransactionEvent$default);
                    if (event2 != null) {
                        OneIDTrackerEvent.appendCodes$OneID_release$default(event2, null, null, "httpstatus(" + response.code() + ")", 3, null);
                    }
                    boolean z2 = conversationId != null || this.this$0.getHeadlessListenerHolder$OneID_release().getHeadlessListener() == null;
                    BaseGCResponse baseGCResponse = (BaseGCResponse) response.body();
                    GCResponseError error = baseGCResponse != null ? baseGCResponse.getError() : null;
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    if (error != null) {
                        OneIDSession oneIDSession = this.this$0;
                        TrackerEventKey trackerEventKey2 = trackerEventKeyStartTransactionEvent$default;
                        Logger logger$OneID_release7 = oneIDSession.getLogger$OneID_release();
                        String str10 = OneIDSession.TAG;
                        Intrinsics.checkNotNullExpressionValue(str10, "access$getTAG$cp(...)");
                        Logger.DefaultImpls.d$default(logger$OneID_release7, str10, "refreshToken // have error body // " + error, null, 4, null);
                        keyErrorCode = error.getKeyErrorCode();
                        String keyCategory = error.getKeyCategory();
                        if (StringsKt.equals$default(keyCategory, OneIDTrackerEvent.ERROR_CATEGORY_GUEST_BLOCKED, false, 2, (Object) null) || Intrinsics.areEqual(keyErrorCode, OneIDTrackerEvent.ERROR_CODE_AUTHORIZATION_INVALID_REFRESH_TOKEN)) {
                            OneIDTrackerEvent event3 = oneIDSession.getTracker$OneID_release().getEvent(trackerEventKey2);
                            String conversationId$OneID_release = event3 != null ? event3.getConversationId$OneID_release() : null;
                            Tracker tracker$OneID_release2 = oneIDSession.getTracker$OneID_release();
                            OneIDTrackerEvent event4 = tracker$OneID_release2.getEvent(trackerEventKey2);
                            if (event4 != null) {
                                OneIDTrackerEvent.appendCodes$OneID_release$default(event4, keyErrorCode, keyCategory, null, 4, null);
                                str8 = keyErrorCode;
                            } else {
                                str8 = keyErrorCode;
                            }
                            Tracker.DefaultImpls.finishEvent$default(tracker$OneID_release2, trackerEventKey2, false, null, null, null, false, 62, null);
                            Session.DefaultImpls.end$default(oneIDSession, null, conversationId$OneID_release, 1, null);
                            OneIDSession.handleCompletions$OneID_release$default(oneIDSession, new OneIDError(str8, keyCategory, new Exception(error.toString())), null, null, null, null, 30, null);
                            return;
                        }
                        if (!Intrinsics.areEqual(keyCategory, OneIDTrackerEvent.ERROR_CATEGORY_ADVISORY) && !Intrinsics.areEqual(keyCategory, OneIDTrackerEvent.ERROR_CATEGORY_ACTIONABLE_INPUT) && !Intrinsics.areEqual(keyCategory, OneIDTrackerEvent.ERROR_CATEGORY_PPU_ACTIONABLE_INPUT)) {
                            listBuildPPUList = null;
                        } else if (!z2) {
                            listBuildPPUList = oneIDSession.buildPPUList(error);
                        } else {
                            Headers headers = unconvertedResponse.headers();
                            JSONObject jSONObject = new JSONObject();
                            int size = headers.size();
                            for (int i = 0; i < size; i++) {
                                jSONObject.put(headers.name(i), headers.value(i));
                            }
                            JSONObject jSONObject2 = new JSONObject();
                            Gson gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
                            jSONObject2.put(AnalyticsConstants.EventDataKeys.Analytics.HEADERS_RESPONSE, jSONObject);
                            jSONObject2.put(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, unconvertedResponse.code());
                            Object objBody = response.body();
                            jSONObject2.put("response", new JSONObject(!(gsonCreateStandardGson$default instanceof Gson) ? gsonCreateStandardGson$default.toJson(objBody) : GsonInstrumentation.toJson(gsonCreateStandardGson$default, objBody)));
                            objectRef.element = jSONObject2;
                            listBuildPPUList = null;
                        }
                        list = listBuildPPUList;
                        str7 = keyCategory;
                    } else {
                        keyErrorCode = "UNKNOWN_ERROR";
                        list = null;
                        str7 = null;
                    }
                    String str11 = keyErrorCode;
                    BaseGCResponse baseGCResponse2 = (BaseGCResponse) response.body();
                    if (baseGCResponse2 != null && (jsonElement = (JsonElement) baseGCResponse2.getData()) != null) {
                        final OneIDSession oneIDSession2 = this.this$0;
                        final TrackerEventKey trackerEventKey3 = trackerEventKeyStartTransactionEvent$default;
                        final boolean z3 = z;
                        String str12 = conversationId;
                        JsonObject jsonObjectProcessNewToken$OneID_release = oneIDSession2.processNewToken$OneID_release(jsonElement, trackerEventKey3);
                        if (jsonObjectProcessNewToken$OneID_release != null) {
                            if (list != null) {
                                Logger logger$OneID_release8 = oneIDSession2.getLogger$OneID_release();
                                String str13 = OneIDSession.TAG;
                                Intrinsics.checkNotNullExpressionValue(str13, "access$getTAG$cp(...)");
                                Logger.DefaultImpls.d$default(logger$OneID_release8, str13, "Stashing token and returning PPU", null, 4, null);
                                oneIDSession2.getGuestHandler$OneID_release().setStashed(null, (JsonElement) jsonObjectProcessNewToken$OneID_release);
                                Tracker.DefaultImpls.finishEvent$default(oneIDSession2.getTracker$OneID_release(), trackerEventKey3, false, str11, str7, null, false, 48, null);
                                trackerEventKey = trackerEventKey3;
                                OneIDSession.handleCompletions$OneID_release$default(oneIDSession2, null, null, null, list, null, 23, null);
                                if (list != null) {
                                    trackerEventKey3 = trackerEventKey;
                                }
                                if (jsonObjectProcessNewToken$OneID_release != null) {
                                    return;
                                }
                            } else {
                                trackerEventKey = trackerEventKey3;
                            }
                            Tracker.DefaultImpls.finishEvent$default(oneIDSession2.getTracker$OneID_release(), trackerEventKey, false, null, null, null, false, 62, null);
                            trackerEventKey3 = trackerEventKey;
                            Logger logger$OneID_release9 = oneIDSession2.getLogger$OneID_release();
                            String str14 = OneIDSession.TAG;
                            Intrinsics.checkNotNullExpressionValue(str14, "access$getTAG$cp(...)");
                            Logger.DefaultImpls.d$default(logger$OneID_release9, str14, "refreshToken // have token // " + jsonObjectProcessNewToken$OneID_release, null, 4, null);
                            if (z3) {
                                oneIDSession2.getGuestHandler$OneID_release().setTransientToken((JsonElement) jsonObjectProcessNewToken$OneID_release);
                            } else {
                                oneIDSession2.saveGuestOrTokenToStorage$OneID_release(null, (JsonElement) jsonObjectProcessNewToken$OneID_release);
                            }
                            OneIDSession.handleCompletions$OneID_release$default(oneIDSession2, null, (JSONObject) objectRef.element, str12, null, new Function0<Unit>() { // from class: com.disney.id.android.OneIDSession$refreshToken$3$1$onResponseSuccess$2$1$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m301invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m301invoke() {
                                    if (z3) {
                                        return;
                                    }
                                    oneIDSession2.loadGuestFromStorage(trackerEventKey3);
                                }
                            }, 9, null);
                            Unit unit = Unit.INSTANCE;
                            if (jsonObjectProcessNewToken$OneID_release != null) {
                                return;
                            }
                        }
                        Logger logger$OneID_release10 = oneIDSession2.getLogger$OneID_release();
                        String str15 = OneIDSession.TAG;
                        Intrinsics.checkNotNullExpressionValue(str15, "access$getTAG$cp(...)");
                        Logger.DefaultImpls.wtf$default(logger$OneID_release10, str15, "refreshToken // token is missing // " + response.body(), null, 4, null);
                        Tracker.DefaultImpls.finishEvent$default(oneIDSession2.getTracker$OneID_release(), trackerEventKey3, false, OneIDTrackerEvent.ERROR_CODE_INVALID_RESPONSE, OneIDTrackerEvent.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, "missing(token)", false, 32, null);
                        OneIDSession.handleCompletions$OneID_release$default(oneIDSession2, new OneIDError("MISSING_VALUE", "missing(token)", null, 4, null), null, null, null, null, 30, null);
                        Unit unit2 = Unit.INSTANCE;
                        return;
                    }
                    OneIDSession oneIDSession3 = this.this$0;
                    TrackerEventKey trackerEventKey4 = trackerEventKeyStartTransactionEvent$default;
                    Logger logger$OneID_release11 = oneIDSession3.getLogger$OneID_release();
                    String str16 = OneIDSession.TAG;
                    Intrinsics.checkNotNullExpressionValue(str16, "access$getTAG$cp(...)");
                    Logger.DefaultImpls.wtf$default(logger$OneID_release11, str16, "Lack of data in response, code should have exited before now.", null, 4, null);
                    Tracker.DefaultImpls.finishEvent$default(oneIDSession3.getTracker$OneID_release(), trackerEventKey4, false, OneIDTrackerEvent.ERROR_CODE_INVALID_RESPONSE, OneIDTrackerEvent.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, "missing(data)", false, 32, null);
                }

                @Override // com.disney.id.android.services.GCErrorHandlingAdapter.GCCallback
                public void onResponseFailure(Response<?> response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                    OneIDError oneIDErrorBuildErrorFromResponseFailure = this.this$0.buildErrorFromResponseFailure(trackerEventKeyStartTransactionEvent$default, response, "refreshToken // onResponseFailure");
                    String message = oneIDErrorBuildErrorFromResponseFailure.getMessage();
                    if (message == null) {
                        message = "no message";
                    }
                    final String str7 = "source(refreshTokenResponseFailure),sourceError(" + message + ")";
                    OneIDSession oneIDSession = this.this$0;
                    final OneIDSession oneIDSession2 = this.this$0;
                    final String str8 = conversationId;
                    OneIDSession.handleCompletions$OneID_release$default(oneIDSession, oneIDErrorBuildErrorFromResponseFailure, null, null, null, new Function0<Unit>() { // from class: com.disney.id.android.OneIDSession$refreshToken$3$1$onResponseFailure$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m300invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m300invoke() {
                            OneIDSession oneIDSession3 = oneIDSession2;
                            oneIDSession3.tokenRefreshRetryAttempts++;
                            oneIDSession3.scheduleTokenRefresh(oneIDSession3.nextTokenRefreshInterval$OneID_release(oneIDSession3.tokenRefreshRetryAttempts), str8, str7);
                        }
                    }, 14, null);
                }

                @Override // com.disney.id.android.services.GCErrorHandlingAdapter.GCCallback
                public void onError(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    OneIDError oneIDErrorBuildErrorFromOnError = this.this$0.buildErrorFromOnError(trackerEventKeyStartTransactionEvent$default, throwable, "refreshToken // onError");
                    String message = oneIDErrorBuildErrorFromOnError.getMessage();
                    if (message == null) {
                        message = "no message";
                    }
                    final String str7 = "source(refreshTokenError),sourceError(" + message + ")";
                    OneIDSession oneIDSession = this.this$0;
                    final OneIDSession oneIDSession2 = this.this$0;
                    final String str8 = conversationId;
                    OneIDSession.handleCompletions$OneID_release$default(oneIDSession, oneIDErrorBuildErrorFromOnError, null, null, null, new Function0<Unit>() { // from class: com.disney.id.android.OneIDSession$refreshToken$3$1$onError$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m299invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m299invoke() {
                            OneIDSession oneIDSession3 = oneIDSession2;
                            oneIDSession3.tokenRefreshRetryAttempts++;
                            oneIDSession3.scheduleTokenRefresh(oneIDSession3.nextTokenRefreshInterval$OneID_release(oneIDSession3.tokenRefreshRetryAttempts), str8, str7);
                        }
                    }, 14, null);
                }
            });
            return;
        }
        Logger logger$OneID_release6 = getLogger$OneID_release();
        Intrinsics.checkNotNullExpressionValue(str3, "TAG");
        Logger.DefaultImpls.w$default(logger$OneID_release6, str3, "A refreshToken call was made but we are missing the current refresh token", null, 4, null);
        Tracker.DefaultImpls.finishEvent$default(getTracker$OneID_release(), trackerEventKeyStartTransactionEvent$default, false, "NOT_LOGGED_IN", OneIDTrackerEvent.ERROR_CATEGORY_FAILURE_BY_DESIGN, "missing(refreshToken)", false, 32, null);
        handleCompletions$OneID_release$default(this, new OneIDError("GUEST_MISSING", null, null, 6, null), null, null, null, null, 30, null);
        OneIDSession oneIDSession = this;
        OneIDTrackerEvent event2 = getTracker$OneID_release().getEvent(trackerEventKeyStartTransactionEvent$default);
        Session.DefaultImpls.end$default(oneIDSession, null, event2 != null ? event2.getConversationId$OneID_release() : null, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void handleCompletions$OneID_release$default(OneIDSession oneIDSession, OneIDError oneIDError, JSONObject jSONObject, String str, List list, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            oneIDError = null;
        }
        if ((i & 2) != 0) {
            jSONObject = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            list = null;
        }
        if ((i & 16) != 0) {
            function0 = null;
        }
        oneIDSession.handleCompletions$OneID_release(oneIDError, jSONObject, str, list, function0);
    }

    public final void handleCompletions$OneID_release(OneIDError error, JSONObject ppuData, String conversationId, List<? extends PPU> ppus, Function0<Unit> onCompletion) {
        Logger logger$OneID_release = getLogger$OneID_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, str, "Refreshing token complete", null, 4, null);
        this.refreshingToken.set(false);
        if (onCompletion != null) {
            onCompletion.invoke();
        }
        if (error != null) {
            Session.Owner owner = getOwner();
            if (owner != null) {
                owner.tokenRefreshFailure(error);
                return;
            }
            return;
        }
        if (ppuData != null && conversationId != null) {
            Session.Owner owner2 = getOwner();
            if (owner2 != null) {
                owner2.tokenRefreshSuccess(ppuData, conversationId);
                return;
            }
            return;
        }
        if (ppus != null) {
            Session.Owner owner3 = getOwner();
            if (owner3 != null) {
                owner3.tokenRefreshPPU(ppus);
                return;
            }
            return;
        }
        if (ppuData != null) {
            Session.Owner owner4 = getOwner();
            if (owner4 != null) {
                owner4.tokenRefreshSuccess(ppuData, conversationId);
                return;
            }
            return;
        }
        Session.Owner owner5 = getOwner();
        if (owner5 != null) {
            owner5.tokenRefreshSuccess(null, null);
        }
    }

    @Override // com.disney.id.android.Session
    public void end(OptionalConfigs optionalConfigs, String conversationId) {
        Session.Owner owner;
        Token token$OneID_release;
        Guest guest = getGuestHandler$OneID_release().get();
        Logger logger$OneID_release = getLogger$OneID_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, str, "Ending session // " + ((guest == null || (token$OneID_release = guest.getToken$OneID_release()) == null) ? null : token$OneID_release.getSwid()), null, 4, null);
        this.refreshHandler.removeCallbacks(this.refreshRunner);
        getConnectivity$OneID_release().removeListener(this.tokenConnectivityListener);
        if (isLoggedIn()) {
            remoteLogout(optionalConfigs, conversationId);
        }
        clearLocalStorage(conversationId, optionalConfigs);
        if (guest == null || (owner = getOwner()) == null) {
            return;
        }
        owner.notifyOfLogout();
    }

    @Override // com.disney.id.android.Session
    public void notifyOwnerOfLogout() {
        Session.Owner owner = getOwner();
        if (owner != null) {
            owner.notifyOfLogout();
        }
    }

    static /* synthetic */ void clearLocalStorage$default(OneIDSession oneIDSession, String str, OptionalConfigs optionalConfigs, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            optionalConfigs = null;
        }
        oneIDSession.clearLocalStorage(str, optionalConfigs);
    }

    private final void clearLocalStorage(String conversationId, OptionalConfigs optionalConfigs) {
        TrackerEventKey trackerEventKeyStartTransactionEvent$default = Tracker.DefaultImpls.startTransactionEvent$default(getTracker$OneID_release(), conversationId, EventAction.LOG_CLEAR_STORAGE, getSwid$OneID_release().get(), null, optionalConfigs, 8, null);
        Logger logger$OneID_release = getLogger$OneID_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, str, "Clearing local storage", null, 4, null);
        boolean zIsLoggedIn = isLoggedIn();
        getGuestHandler$OneID_release().set(null);
        Set<String> setKeySet = getStorage$OneID_release().getAll().keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (StringsKt.startsWith$default((String) obj, getConfigHandler$OneID_release().get().getClientId(), false, 2, (Object) null)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        Tracker.DefaultImpls.finishEvent$default(getTracker$OneID_release(), trackerEventKeyStartTransactionEvent$default, false, null, null, "clearResult(" + arrayList2 + ")", false, 44, null);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            getStorage$OneID_release().remove((String) it.next());
        }
        if (zIsLoggedIn) {
            getSwid$OneID_release().reset();
        }
    }

    static /* synthetic */ void remoteLogout$default(OneIDSession oneIDSession, OptionalConfigs optionalConfigs, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            optionalConfigs = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        oneIDSession.remoteLogout(optionalConfigs, str);
    }

    private final void remoteLogout(OptionalConfigs optionalConfigs, String conversationId) {
        Token token$OneID_release;
        String refreshToken;
        Logger logger$OneID_release = getLogger$OneID_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, str, "Calling logout service", null, 4, null);
        final TrackerEventKey trackerEventKeyStartTransactionEvent$default = Tracker.DefaultImpls.startTransactionEvent$default(getTracker$OneID_release(), conversationId, EventAction.SERVICE_LOGOUT, getSwid$OneID_release().get(), null, optionalConfigs, 8, null);
        if (!getConnectivity$OneID_release().isConnected()) {
            Tracker tracker$OneID_release = getTracker$OneID_release();
            OneIDTrackerEvent event = tracker$OneID_release.getEvent(trackerEventKeyStartTransactionEvent$default);
            if (event != null) {
                OneIDTrackerEvent.appendCodes$OneID_release$default(event, "NO_CONNECTION", OneIDTrackerEvent.ERROR_CATEGORY_FAILURE_BY_DESIGN, null, 4, null);
            }
            Tracker.DefaultImpls.finishEvent$default(tracker$OneID_release, trackerEventKeyStartTransactionEvent$default, false, null, null, null, false, 62, null);
            return;
        }
        Guest guest = getGuestHandler$OneID_release().get();
        if (guest != null && (token$OneID_release = guest.getToken$OneID_release()) != null && (refreshToken = token$OneID_release.getRefreshToken()) != null) {
            HashMap map = new HashMap();
            map.put("tokens", new String[]{refreshToken});
            getGcService$OneID_release().logout(trackerEventKeyStartTransactionEvent$default.getId(), trackerEventKeyStartTransactionEvent$default.getActionName(), getSwid$OneID_release().get(), map).enqueue(new TypeToken<BaseGCResponse<String>>() { // from class: com.disney.id.android.OneIDSession$remoteLogout$2$typeToken$1
            }, new GCErrorHandlingAdapter.GCCallback<BaseGCResponse<String>>() { // from class: com.disney.id.android.OneIDSession$remoteLogout$2$1
                @Override // com.disney.id.android.services.GCErrorHandlingAdapter.GCCallback
                public void onResponseSuccess(Response<BaseGCResponse<String>> response, Response<BaseGCResponse<String>> unconvertedResponse) {
                    Intrinsics.checkNotNullParameter(response, "response");
                    Intrinsics.checkNotNullParameter(unconvertedResponse, "unconvertedResponse");
                    Logger logger$OneID_release2 = this.this$0.getLogger$OneID_release();
                    String str2 = OneIDSession.TAG;
                    Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$cp(...)");
                    Logger.DefaultImpls.i$default(logger$OneID_release2, str2, "GuestController service: logout success", null, 4, null);
                    OneIDTrackerEvent event2 = this.this$0.getTracker$OneID_release().getEvent(trackerEventKeyStartTransactionEvent$default);
                    if (event2 != null) {
                        OneIDTrackerEvent.appendCodes$OneID_release$default(event2, null, null, "httpstatus(" + response.code() + ")", 3, null);
                    }
                    Tracker.DefaultImpls.finishEvent$default(this.this$0.getTracker$OneID_release(), trackerEventKeyStartTransactionEvent$default, false, null, null, null, false, 62, null);
                }

                @Override // com.disney.id.android.services.GCErrorHandlingAdapter.GCCallback
                public void onResponseFailure(Response<?> response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                    Logger logger$OneID_release2 = this.this$0.getLogger$OneID_release();
                    String str2 = OneIDSession.TAG;
                    Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$cp(...)");
                    Logger.DefaultImpls.w$default(logger$OneID_release2, str2, "Failed to logout at server", null, 4, null);
                    Tracker.DefaultImpls.finishEvent$default(this.this$0.getTracker$OneID_release(), trackerEventKeyStartTransactionEvent$default, false, OneIDTrackerEvent.ERROR_CODE_UNEXPECTED_RESPONSE, OneIDTrackerEvent.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, "httpstatus(" + response.code() + ")", false, 32, null);
                }

                @Override // com.disney.id.android.services.GCErrorHandlingAdapter.GCCallback
                public void onError(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    this.this$0.buildErrorFromOnError(trackerEventKeyStartTransactionEvent$default, throwable, "Unable to logout at server");
                }
            });
        } else {
            Logger logger$OneID_release2 = getLogger$OneID_release();
            Intrinsics.checkNotNullExpressionValue(str, "TAG");
            Logger.DefaultImpls.wtf$default(logger$OneID_release2, str, "remote logout can't find token.", null, 4, null);
            Tracker.DefaultImpls.finishEvent$default(getTracker$OneID_release(), trackerEventKeyStartTransactionEvent$default, true, OneIDTrackerEvent.ERROR_CODE_GUEST_HANDLER_ERROR, OneIDTrackerEvent.ERROR_CATEGORY_CLIENT_FAILURE, "missing(refreshToken)", false, 32, null);
        }
    }

    @Override // com.disney.id.android.Session
    public boolean isLoggedIn() {
        Token token$OneID_release;
        Logger logger$OneID_release = getLogger$OneID_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, str, "Retrieving the login status", null, 4, null);
        Guest guest = getGuestHandler$OneID_release().get();
        if (guest != null && (token$OneID_release = guest.getToken$OneID_release()) != null) {
            String refreshToken = token$OneID_release.getRefreshToken();
            boolean z = refreshToken != null ? !StringsKt.isBlank(refreshToken) : false;
            boolean z2 = secondsUntilExpiration(token$OneID_release.getRefreshExp()) > 0;
            if (z && z2) {
                return true;
            }
        }
        return false;
    }

    private final void setGuestFreshnessTimestamp() {
        Gson gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
        GuestFreshnessTimestamp guestFreshnessTimestamp = new GuestFreshnessTimestamp(new Date().getTime());
        getStorage$OneID_release().put(getConfigHandler$OneID_release().get().getClientId() + ".lastDateRetrieved", !(gsonCreateStandardGson$default instanceof Gson) ? gsonCreateStandardGson$default.toJson(guestFreshnessTimestamp) : GsonInstrumentation.toJson(gsonCreateStandardGson$default, guestFreshnessTimestamp));
    }

    @Override // com.disney.id.android.Session
    public void refreshGuest(final Session.ResultCallback callback, OptionalConfigs optionalConfigs, String conversationId) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        final TrackerEventKey trackerEventKeyStartTransactionEvent$default = Tracker.DefaultImpls.startTransactionEvent$default(getTracker$OneID_release(), conversationId, EventAction.SERVICE_REFRESH_GUEST, getSwid$OneID_release().get(), null, optionalConfigs, 8, null);
        getGcService$OneID_release().getGuest(trackerEventKeyStartTransactionEvent$default.getId(), trackerEventKeyStartTransactionEvent$default.getActionName(), getSwid$OneID_release().get()).enqueue(new TypeToken<BaseGCResponse<JsonElement>>() { // from class: com.disney.id.android.OneIDSession$refreshGuest$typeToken$1
        }, new GCErrorHandlingAdapter.GCCallback<BaseGCResponse<JsonElement>>() { // from class: com.disney.id.android.OneIDSession.refreshGuest.1
            @Override // com.disney.id.android.services.GCErrorHandlingAdapter.GCCallback
            public void onResponseSuccess(Response<BaseGCResponse<JsonElement>> response, Response<BaseGCResponse<JsonElement>> unconvertedResponse) {
                GCResponseError error;
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(unconvertedResponse, "unconvertedResponse");
                OneIDTrackerEvent event = OneIDSession.this.getTracker$OneID_release().getEvent(trackerEventKeyStartTransactionEvent$default);
                if (event != null) {
                    OneIDTrackerEvent.appendCodes$OneID_release$default(event, null, null, "httpstatus(" + response.code() + ")", 3, null);
                }
                BaseGCResponse baseGCResponse = (BaseGCResponse) response.body();
                if (baseGCResponse != null && (error = baseGCResponse.getError()) != null) {
                    callback.onFailure(OneIDSession.this.buildErrorFromResponse(trackerEventKeyStartTransactionEvent$default, error));
                    return;
                }
                BaseGCResponse baseGCResponse2 = (BaseGCResponse) response.body();
                if ((baseGCResponse2 != null ? (JsonElement) baseGCResponse2.getData() : null) != null) {
                    Logger logger$OneID_release = OneIDSession.this.getLogger$OneID_release();
                    String str = OneIDSession.TAG;
                    Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
                    Logger.DefaultImpls.d$default(logger$OneID_release, str, "Guest successfully returned from GC", null, 4, null);
                    Tracker.DefaultImpls.finishEvent$default(OneIDSession.this.getTracker$OneID_release(), trackerEventKeyStartTransactionEvent$default, false, null, null, null, false, 62, null);
                    OneIDSession oneIDSession = OneIDSession.this;
                    BaseGCResponse baseGCResponse3 = (BaseGCResponse) response.body();
                    oneIDSession.saveGuestOrTokenToStorage$OneID_release(baseGCResponse3 != null ? (JsonElement) baseGCResponse3.getData() : null, OneIDSession.this.getGuestHandler$OneID_release().getTransientToken());
                    OneIDSession.this.loadGuestFromStorage(trackerEventKeyStartTransactionEvent$default);
                    callback.onSuccess();
                    return;
                }
                Tracker.DefaultImpls.finishEvent$default(OneIDSession.this.getTracker$OneID_release(), trackerEventKeyStartTransactionEvent$default, false, OneIDTrackerEvent.ERROR_CODE_INVALID_RESPONSE, OneIDTrackerEvent.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, null, false, 48, null);
                Logger logger$OneID_release2 = OneIDSession.this.getLogger$OneID_release();
                String str2 = OneIDSession.TAG;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$cp(...)");
                Logger.DefaultImpls.w$default(logger$OneID_release2, str2, "Guest returned from GC caused an unexpected error", null, 4, null);
                callback.onFailure(new OneIDError("UNKNOWN_ERROR", "Guest returned from GC caused an unexpected error", new Exception(response.toString())));
            }

            @Override // com.disney.id.android.services.GCErrorHandlingAdapter.GCCallback
            public void onResponseFailure(Response<?> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                callback.onFailure(OneIDSession.this.buildErrorFromResponseFailure(trackerEventKeyStartTransactionEvent$default, response, "Failed getting guest from GC"));
            }

            @Override // com.disney.id.android.services.GCErrorHandlingAdapter.GCCallback
            public void onError(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                callback.onFailure(OneIDSession.this.buildErrorFromOnError(trackerEventKeyStartTransactionEvent$default, throwable, "Error getting guest from GC"));
            }
        });
    }

    public final void saveGuestOrTokenToStorage$OneID_release(JsonElement guestJsonElement, JsonElement tokenJsonElement) {
        JsonObject asJsonObject;
        JsonElement jsonElement;
        Logger logger$OneID_release = getLogger$OneID_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        JsonObject asJsonObject2 = null;
        Logger.DefaultImpls.d$default(logger$OneID_release, str, "Saving guest or token to storage", null, 4, null);
        Gson gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
        Guest guest = getGuestHandler$OneID_release().get();
        JsonElement rawGuest$OneID_release = guest != null ? guest.getRawGuest$OneID_release() : null;
        if (guestJsonElement == null) {
            guestJsonElement = rawGuest$OneID_release;
        }
        if (tokenJsonElement == null) {
            if (rawGuest$OneID_release != null && (asJsonObject = rawGuest$OneID_release.getAsJsonObject()) != null && (jsonElement = asJsonObject.get("token")) != null) {
                asJsonObject2 = jsonElement.getAsJsonObject();
            }
            tokenJsonElement = (JsonElement) asJsonObject2;
        }
        if (guestJsonElement != null && tokenJsonElement != null) {
            guestJsonElement.getAsJsonObject().add("token", tokenJsonElement);
            setGuestFreshnessTimestamp();
            getStorage$OneID_release().put(getConfigHandler$OneID_release().get().getClientId() + ".guest", !(gsonCreateStandardGson$default instanceof Gson) ? gsonCreateStandardGson$default.toJson(guestJsonElement) : GsonInstrumentation.toJson(gsonCreateStandardGson$default, guestJsonElement));
        } else {
            Logger logger$OneID_release2 = getLogger$OneID_release();
            Intrinsics.checkNotNullExpressionValue(str, "TAG");
            Logger.DefaultImpls.wtf$default(logger$OneID_release2, str, "Attempt to save a null guest or token.  Both are required.", null, 4, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005d  */
    @Override // com.disney.id.android.Session
    public void updateGuest(JsonObject updateBody, OptionalConfigs optionalConfigs, String conversationId, final OneIDCallback<OneIDCallbackData> callback) {
        String asString;
        JsonObject asJsonObject;
        JsonObject asJsonObject2;
        JsonObject asJsonObject3;
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(updateBody, "updateBody");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final TrackerEventKey trackerEventKeyStartTransactionEvent$default = Tracker.DefaultImpls.startTransactionEvent$default(getTracker$OneID_release(), conversationId, EventAction.SERVICE_UPDATE_GUEST, getSwid$OneID_release().get(), null, optionalConfigs, 8, null);
        Pair<JsonElement, JsonElement> stashed = getGuestHandler$OneID_release().getStashed();
        if (stashed != null) {
            JsonElement jsonElement2 = (JsonElement) stashed.getFirst();
            asString = (jsonElement2 == null || (asJsonObject = jsonElement2.getAsJsonObject()) == null || (asJsonObject2 = asJsonObject.getAsJsonObject(Guest.DATA)) == null || (asJsonObject3 = asJsonObject2.getAsJsonObject("profile")) == null || (jsonElement = asJsonObject3.get("swid")) == null) ? null : jsonElement.getAsString();
            if (asString == null) {
                asString = getSwid$OneID_release().get();
            }
        } else {
            asString = getSwid$OneID_release().get();
        }
        getGcService$OneID_release().updateGuest(trackerEventKeyStartTransactionEvent$default.getId(), trackerEventKeyStartTransactionEvent$default.getActionName(), asString, updateBody).enqueue(new TypeToken<BaseGCResponse<JsonElement>>() { // from class: com.disney.id.android.OneIDSession$updateGuest$typeToken$1
        }, new GCErrorHandlingAdapter.GCCallback<BaseGCResponse<JsonElement>>() { // from class: com.disney.id.android.OneIDSession.updateGuest.1
            @Override // com.disney.id.android.services.GCErrorHandlingAdapter.GCCallback
            public void onResponseSuccess(Response<BaseGCResponse<JsonElement>> response, Response<BaseGCResponse<JsonElement>> unconvertedResponse) {
                OneIDError oneIDError;
                GCResponseError error;
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(unconvertedResponse, "unconvertedResponse");
                OneIDTrackerEvent event = OneIDSession.this.getTracker$OneID_release().getEvent(trackerEventKeyStartTransactionEvent$default);
                if (event != null) {
                    OneIDTrackerEvent.appendCodes$OneID_release$default(event, null, null, "httpstatus(" + response.code() + ")", 3, null);
                }
                BaseGCResponse baseGCResponse = (BaseGCResponse) response.body();
                Object obj = null;
                if (baseGCResponse == null || (error = baseGCResponse.getError()) == null) {
                    oneIDError = null;
                } else {
                    OneIDSession oneIDSession = OneIDSession.this;
                    TrackerEventKey trackerEventKey = trackerEventKeyStartTransactionEvent$default;
                    OneIDCallback<OneIDCallbackData> oneIDCallback = callback;
                    String keyErrorCode = error.getKeyErrorCode();
                    String keyCategory = error.getKeyCategory();
                    if (Intrinsics.areEqual(keyCategory, OneIDTrackerEvent.ERROR_CATEGORY_ADVISORY)) {
                        oneIDError = new OneIDError(keyErrorCode, keyCategory, new Exception(error.toString()));
                    } else {
                        Tracker.DefaultImpls.finishEvent$default(oneIDSession.getTracker$OneID_release(), trackerEventKey, false, keyErrorCode, keyCategory, null, false, 32, null);
                        oneIDCallback.onFailure(new OneIDCallbackData(false, new OneIDError(keyErrorCode, keyCategory, new Exception(error.toString()))));
                        return;
                    }
                }
                if ((baseGCResponse != null ? (JsonElement) baseGCResponse.getData() : null) != null) {
                    Tracker.DefaultImpls.finishEvent$default(OneIDSession.this.getTracker$OneID_release(), trackerEventKeyStartTransactionEvent$default, false, null, null, null, false, 62, null);
                    Pair<JsonElement, JsonElement> stashed2 = OneIDSession.this.getGuestHandler$OneID_release().getStashed();
                    if (stashed2 != null) {
                        OneIDSession oneIDSession2 = OneIDSession.this;
                        Object second = stashed2.getSecond();
                        oneIDSession2.getGuestHandler$OneID_release().setStashed(null, null);
                        obj = second;
                    }
                    OneIDSession.this.saveGuestOrTokenToStorage$OneID_release((JsonElement) baseGCResponse.getData(), (JsonElement) obj);
                    OneIDSession.this.loadGuestFromStorage(trackerEventKeyStartTransactionEvent$default);
                    callback.onSuccess(new OneIDCallbackData(true, oneIDError));
                    return;
                }
                Tracker.DefaultImpls.finishEvent$default(OneIDSession.this.getTracker$OneID_release(), trackerEventKeyStartTransactionEvent$default, false, "INVALID_JSON", OneIDTrackerEvent.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, null, false, 48, null);
                Logger logger$OneID_release = OneIDSession.this.getLogger$OneID_release();
                String str = OneIDSession.TAG;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
                Logger.DefaultImpls.e$default(logger$OneID_release, str, "Updating guest on GC caused an unexpected error", null, 4, null);
                callback.onFailure(new OneIDCallbackData(false, new OneIDError("UNKNOWN_ERROR", "Updating guest on GC caused an unexpected error", new Exception(response.toString()))));
            }

            @Override // com.disney.id.android.services.GCErrorHandlingAdapter.GCCallback
            public void onResponseFailure(Response<?> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                callback.onFailure(new OneIDCallbackData(false, OneIDSession.this.buildErrorFromResponseFailure(trackerEventKeyStartTransactionEvent$default, response, "Failed updating guest on GC")));
            }

            @Override // com.disney.id.android.services.GCErrorHandlingAdapter.GCCallback
            public void onError(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                callback.onFailure(new OneIDCallbackData(false, OneIDSession.this.buildErrorFromOnError(trackerEventKeyStartTransactionEvent$default, throwable, "Error updating guest on GC")));
            }
        });
    }

    @Override // com.disney.id.android.Session
    public void updateMarketing(NewsletterDetails newsletterDetails, OptionalConfigs optionalConfigs, String conversationId, final OneIDCallback<OneIDCallbackData> callback) {
        Intrinsics.checkNotNullParameter(newsletterDetails, "newsletterDetails");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final TrackerEventKey trackerEventKeyStartTransactionEvent$default = Tracker.DefaultImpls.startTransactionEvent$default(getTracker$OneID_release(), conversationId, EventAction.SERVICE_UPDATE_MARKETING, getSwid$OneID_release().get(), null, optionalConfigs, 8, null);
        getGcService$OneID_release().updateMarketing(trackerEventKeyStartTransactionEvent$default.getId(), trackerEventKeyStartTransactionEvent$default.getActionName(), getNewsletterBodyForLoggedOutUser$OneID_release(newsletterDetails, optionalConfigs)).enqueue(new TypeToken<BaseGCResponse<JsonElement>>() { // from class: com.disney.id.android.OneIDSession$updateMarketing$typeToken$1
        }, new GCErrorHandlingAdapter.GCCallback<BaseGCResponse<JsonElement>>() { // from class: com.disney.id.android.OneIDSession.updateMarketing.1
            @Override // com.disney.id.android.services.GCErrorHandlingAdapter.GCCallback
            public void onResponseSuccess(Response<BaseGCResponse<JsonElement>> response, Response<BaseGCResponse<JsonElement>> unconvertedResponse) {
                OneIDError oneIDError;
                GCResponseError error;
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(unconvertedResponse, "unconvertedResponse");
                OneIDTrackerEvent event = OneIDSession.this.getTracker$OneID_release().getEvent(trackerEventKeyStartTransactionEvent$default);
                if (event != null) {
                    OneIDTrackerEvent.appendCodes$OneID_release$default(event, null, null, "httpstatus(" + response.code() + ")", 3, null);
                }
                BaseGCResponse baseGCResponse = (BaseGCResponse) response.body();
                if (baseGCResponse == null || (error = baseGCResponse.getError()) == null) {
                    oneIDError = null;
                } else {
                    OneIDSession oneIDSession = OneIDSession.this;
                    TrackerEventKey trackerEventKey = trackerEventKeyStartTransactionEvent$default;
                    OneIDCallback<OneIDCallbackData> oneIDCallback = callback;
                    String keyErrorCode = error.getKeyErrorCode();
                    String keyCategory = error.getKeyCategory();
                    if (Intrinsics.areEqual(keyCategory, OneIDTrackerEvent.ERROR_CATEGORY_ADVISORY)) {
                        oneIDError = new OneIDError(keyErrorCode, keyCategory, new Exception(error.toString()));
                    } else {
                        Tracker.DefaultImpls.finishEvent$default(oneIDSession.getTracker$OneID_release(), trackerEventKey, false, keyErrorCode, keyCategory, null, false, 32, null);
                        oneIDCallback.onFailure(new OneIDCallbackData(false, new OneIDError(keyErrorCode, keyCategory, new Exception(error.toString()))));
                        return;
                    }
                }
                Tracker.DefaultImpls.finishEvent$default(OneIDSession.this.getTracker$OneID_release(), trackerEventKeyStartTransactionEvent$default, false, null, null, null, false, 62, null);
                callback.onSuccess(new OneIDCallbackData(true, oneIDError));
            }

            @Override // com.disney.id.android.services.GCErrorHandlingAdapter.GCCallback
            public void onResponseFailure(Response<?> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                callback.onFailure(new OneIDCallbackData(false, OneIDSession.this.buildErrorFromResponseFailure(trackerEventKeyStartTransactionEvent$default, response, "Failed updating marketing on GC")));
            }

            @Override // com.disney.id.android.services.GCErrorHandlingAdapter.GCCallback
            public void onError(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                callback.onFailure(new OneIDCallbackData(false, OneIDSession.this.buildErrorFromOnError(trackerEventKeyStartTransactionEvent$default, throwable, "Error updating marketing on GC")));
            }
        });
    }

    public final JsonObject getNewsletterBodyForLoggedOutUser$OneID_release(NewsletterDetails buDetails, OptionalConfigs options) {
        String reportingSource;
        Intrinsics.checkNotNullParameter(buDetails, "buDetails");
        JsonObject jsonObject = new JsonObject();
        JsonElement jsonObject2 = new JsonObject();
        jsonObject2.addProperty("email", buDetails.getEmail());
        jsonObject2.addProperty("countryCodeDetected", getCountryCode());
        jsonObject.add("profile", jsonObject2);
        JsonElement jsonArray = new JsonArray();
        for (MarketingDetail marketingDetail : buDetails.getMarketing()) {
            JsonElement jsonObject3 = new JsonObject();
            jsonObject3.addProperty("code", marketingDetail.getCode());
            jsonObject3.addProperty("subscribed", Boolean.valueOf(marketingDetail.getSubscribed()));
            jsonObject3.addProperty("textID", marketingDetail.getTextId());
            jsonArray.add(jsonObject3);
        }
        jsonObject.add("marketing", jsonArray);
        JsonElement jsonArray2 = new JsonArray();
        List<LegalDetail> legal = buDetails.getLegal();
        if (legal != null) {
            for (LegalDetail legalDetail : legal) {
                if (legalDetail.getAccepted()) {
                    jsonArray2.add(legalDetail.getCode());
                }
            }
        }
        jsonObject.add("legalAssertions", jsonArray2);
        jsonObject.addProperty("campaign", buDetails.getCampaignId());
        if (options == null || (reportingSource = options.getReportingSource()) == null) {
            reportingSource = "";
        }
        jsonObject.addProperty("marketingSource", reportingSource);
        return jsonObject;
    }

    @Override // com.disney.id.android.Session
    public String getCountryCode() {
        String region;
        Guest guest = getGuestHandler$OneID_release().get();
        Profile profile = guest != null ? guest.getProfile() : null;
        if (profile != null && (region = profile.getRegion()) != null) {
            return region;
        }
        String countryCodeDetected = profile != null ? profile.getCountryCodeDetected() : null;
        return countryCodeDetected == null ? getScalpController$OneID_release().getCountryCode() : countryCodeDetected;
    }

    @Override // com.disney.id.android.Session
    public boolean highTrust() {
        Token token$OneID_release;
        Guest guest = getGuestHandler$OneID_release().get();
        return secondsUntilExpiration((guest == null || (token$OneID_release = guest.getToken$OneID_release()) == null) ? null : token$OneID_release.getHighTrustExp()) > 0;
    }

    @Override // com.disney.id.android.Session
    public void login(String loginValue, String password, final OneIDCallback<GuestCallbackData> callback, String conversationId, OptionalConfigs optionalConfigs) {
        Intrinsics.checkNotNullParameter(loginValue, "loginValue");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final TrackerEventKey trackerEventKeyStartTransactionEvent$default = Tracker.DefaultImpls.startTransactionEvent$default(getTracker$OneID_release(), conversationId, EventAction.SERVICE_LOGIN, getSwid$OneID_release().get(), null, optionalConfigs, 8, null);
        getGcService$OneID_release().login(trackerEventKeyStartTransactionEvent$default.getId(), trackerEventKeyStartTransactionEvent$default.getActionName(), MapsKt.mapOf(new Pair[]{TuplesKt.to("loginValue", loginValue), TuplesKt.to("password", password)})).enqueue(new TypeToken<BaseGCResponse<JsonElement>>() { // from class: com.disney.id.android.OneIDSession$login$typeToken$1
        }, new GCErrorHandlingAdapter.GCCallback<BaseGCResponse<JsonElement>>() { // from class: com.disney.id.android.OneIDSession.login.1
            @Override // com.disney.id.android.services.GCErrorHandlingAdapter.GCCallback
            public void onResponseSuccess(Response<BaseGCResponse<JsonElement>> response, Response<BaseGCResponse<JsonElement>> unconvertedResponse) {
                OneIDError oneIDError;
                String str;
                String str2;
                JsonElement jsonElement;
                OneIDSession oneIDSession;
                OneIDCallback<GuestCallbackData> oneIDCallback;
                String str3;
                TrackerEventKey trackerEventKey;
                OneIDError oneIDError2;
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(unconvertedResponse, "unconvertedResponse");
                OneIDTrackerEvent event = OneIDSession.this.getTracker$OneID_release().getEvent(trackerEventKeyStartTransactionEvent$default);
                if (event != null) {
                    OneIDTrackerEvent.appendCodes$OneID_release$default(event, null, null, "httpstatus(" + response.code() + ")", 3, null);
                }
                BaseGCResponse baseGCResponse = (BaseGCResponse) response.body();
                GCResponseError error = baseGCResponse != null ? baseGCResponse.getError() : null;
                if (error == null) {
                    oneIDError = null;
                    str = null;
                    str2 = "UNKNOWN_ERROR";
                } else {
                    OneIDSession oneIDSession2 = OneIDSession.this;
                    TrackerEventKey trackerEventKey2 = trackerEventKeyStartTransactionEvent$default;
                    OneIDCallback<GuestCallbackData> oneIDCallback2 = callback;
                    String keyErrorCode = error.getKeyErrorCode();
                    String keyCategory = error.getKeyCategory();
                    if (Intrinsics.areEqual(keyCategory, OneIDTrackerEvent.ERROR_CATEGORY_ADVISORY)) {
                        oneIDError2 = new OneIDError(keyErrorCode, keyCategory, new Exception(error.toString()));
                    } else {
                        if (!Intrinsics.areEqual(keyCategory, OneIDTrackerEvent.ERROR_CATEGORY_PPU_ACTIONABLE_INPUT)) {
                            Tracker.DefaultImpls.finishEvent$default(oneIDSession2.getTracker$OneID_release(), trackerEventKey2, false, keyErrorCode, keyCategory, null, false, 32, null);
                            oneIDCallback2.onFailure(new GuestCallbackData(false, new OneIDError(keyErrorCode, keyCategory, new Exception(error.toString())), null, null, null, null, 56, null));
                            return;
                        }
                        oneIDError2 = null;
                    }
                    oneIDError = oneIDError2;
                    str2 = keyErrorCode;
                    str = keyCategory;
                }
                BaseGCResponse baseGCResponse2 = (BaseGCResponse) response.body();
                String str4 = "access$getTAG$cp(...)";
                if (baseGCResponse2 != null && (jsonElement = (JsonElement) baseGCResponse2.getData()) != null) {
                    OneIDSession oneIDSession3 = OneIDSession.this;
                    TrackerEventKey trackerEventKey3 = trackerEventKeyStartTransactionEvent$default;
                    OneIDCallback<GuestCallbackData> oneIDCallback3 = callback;
                    JsonObject jsonObjectProcessNewToken$OneID_release = oneIDSession3.processNewToken$OneID_release(jsonElement, trackerEventKey3);
                    if (jsonObjectProcessNewToken$OneID_release != null) {
                        List listBuildPPUList = error != null ? oneIDSession3.buildPPUList(error) : null;
                        if (listBuildPPUList != null) {
                            Logger logger$OneID_release = oneIDSession3.getLogger$OneID_release();
                            String str5 = OneIDSession.TAG;
                            Intrinsics.checkNotNullExpressionValue(str5, "access$getTAG$cp(...)");
                            Logger.DefaultImpls.d$default(logger$OneID_release, str5, "Stashing guest and returning PPU", null, 4, null);
                            oneIDSession3.getGuestHandler$OneID_release().setStashed(jsonElement, (JsonElement) jsonObjectProcessNewToken$OneID_release);
                            Tracker.DefaultImpls.finishEvent$default(oneIDSession3.getTracker$OneID_release(), trackerEventKey3, false, str2, str, null, false, 48, null);
                            oneIDSession = oneIDSession3;
                            oneIDCallback3.onFailure(new GuestCallbackData(false, new OneIDError(str2, str, null, 4, null), null, null, listBuildPPUList, null, 44, null));
                            str3 = "Guest returned from GC caused an unexpected error";
                            oneIDCallback = oneIDCallback3;
                            trackerEventKey = trackerEventKey3;
                        } else {
                            oneIDSession = oneIDSession3;
                            oneIDSession.getGuestHandler$OneID_release().setStashed(null, null);
                            oneIDSession.saveGuestOrTokenToStorage$OneID_release(jsonElement, (JsonElement) jsonObjectProcessNewToken$OneID_release);
                            oneIDSession.loadGuestFromStorage(trackerEventKey3);
                            Logger logger$OneID_release2 = oneIDSession.getLogger$OneID_release();
                            String str6 = OneIDSession.TAG;
                            Intrinsics.checkNotNullExpressionValue(str6, "access$getTAG$cp(...)");
                            Logger.DefaultImpls.d$default(logger$OneID_release2, str6, "Guest successfully returned from GC", null, 4, null);
                            trackerEventKey = trackerEventKey3;
                            Tracker.DefaultImpls.finishEvent$default(oneIDSession.getTracker$OneID_release(), trackerEventKey, false, null, null, null, false, 62, null);
                            str3 = "Guest returned from GC caused an unexpected error";
                            oneIDCallback = oneIDCallback3;
                            oneIDCallback.onSuccess(new GuestCallbackData(true, oneIDError, oneIDSession.getGuestHandler$OneID_release().get(), null, null, null, 56, null));
                        }
                        if (jsonObjectProcessNewToken$OneID_release != null) {
                            return;
                        }
                    } else {
                        oneIDSession = oneIDSession3;
                        oneIDCallback = oneIDCallback3;
                        str3 = "Guest returned from GC caused an unexpected error";
                        str4 = "access$getTAG$cp(...)";
                        trackerEventKey = trackerEventKey3;
                    }
                    Tracker.DefaultImpls.finishEvent$default(oneIDSession.getTracker$OneID_release(), trackerEventKey, true, OneIDTrackerEvent.ERROR_CODE_INVALID_RESPONSE, OneIDTrackerEvent.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, "missing(token)", false, 32, null);
                    Logger logger$OneID_release3 = oneIDSession.getLogger$OneID_release();
                    String str7 = OneIDSession.TAG;
                    Intrinsics.checkNotNullExpressionValue(str7, str4);
                    Logger.DefaultImpls.w$default(logger$OneID_release3, str7, "Guest returned from GC caused an unexpected error", null, 4, null);
                    oneIDCallback.onFailure(new GuestCallbackData(false, new OneIDError("UNKNOWN_ERROR", str3, new Exception(response.toString())), null, null, null, null, 56, null));
                    Unit unit = Unit.INSTANCE;
                    return;
                }
                OneIDSession oneIDSession4 = OneIDSession.this;
                TrackerEventKey trackerEventKey4 = trackerEventKeyStartTransactionEvent$default;
                OneIDCallback<GuestCallbackData> oneIDCallback4 = callback;
                Tracker.DefaultImpls.finishEvent$default(oneIDSession4.getTracker$OneID_release(), trackerEventKey4, true, OneIDTrackerEvent.ERROR_CODE_INVALID_RESPONSE, OneIDTrackerEvent.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, "missing(data)", false, 32, null);
                Logger logger$OneID_release4 = oneIDSession4.getLogger$OneID_release();
                String str8 = OneIDSession.TAG;
                Intrinsics.checkNotNullExpressionValue(str8, "access$getTAG$cp(...)");
                Logger.DefaultImpls.w$default(logger$OneID_release4, str8, "Guest returned from GC caused an unexpected error", null, 4, null);
                oneIDCallback4.onFailure(new GuestCallbackData(false, new OneIDError("UNKNOWN_ERROR", "Guest returned from GC caused an unexpected error", new Exception(response.toString())), null, null, null, null, 56, null));
            }

            @Override // com.disney.id.android.services.GCErrorHandlingAdapter.GCCallback
            public void onResponseFailure(Response<?> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                callback.onFailure(new GuestCallbackData(false, OneIDSession.this.buildErrorFromResponseFailure(trackerEventKeyStartTransactionEvent$default, response, "Failed getting guest from GC"), null, null, null, null, 56, null));
            }

            @Override // com.disney.id.android.services.GCErrorHandlingAdapter.GCCallback
            public void onError(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                callback.onFailure(new GuestCallbackData(false, OneIDSession.this.buildErrorFromOnError(trackerEventKeyStartTransactionEvent$default, throwable, "Error getting guest from GC"), null, null, null, null, 56, null));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<PPU> buildPPUList(GCResponseError responseError) {
        List<GCError> errors;
        JsonObject asJsonObject;
        JsonArray asJsonArray;
        String inputName;
        String keyCategory = responseError.getKeyCategory();
        ArrayList arrayList = new ArrayList();
        if ((Intrinsics.areEqual(keyCategory, OneIDTrackerEvent.ERROR_CATEGORY_PPU_ACTIONABLE_INPUT) || Intrinsics.areEqual(keyCategory, OneIDTrackerEvent.ERROR_CATEGORY_ACTIONABLE_INPUT)) && (errors = responseError.getErrors()) != null) {
            Logger logger$OneID_release = getLogger$OneID_release();
            String str = TAG;
            Intrinsics.checkNotNullExpressionValue(str, "TAG");
            Logger.DefaultImpls.d$default(logger$OneID_release, str, "Attempting to create PPUs from login response", null, 4, null);
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            for (GCError gCError : errors) {
                String code = gCError.getCode();
                if (ArraysKt.contains(OneIDTrackerEvent.INSTANCE.getLEGAL_PPU_CODES(), code)) {
                    JsonElement data = gCError.getData();
                    if (data != null && (asJsonObject = data.getAsJsonObject()) != null && (asJsonArray = asJsonObject.getAsJsonArray("disclosures")) != null) {
                        Intrinsics.checkNotNull(asJsonArray);
                        Iterator it = asJsonArray.iterator();
                        while (it.hasNext()) {
                            JsonObject asJsonObject2 = ((JsonElement) it.next()).getAsJsonObject();
                            Intrinsics.checkNotNullExpressionValue(asJsonObject2, "getAsJsonObject(...)");
                            arrayList2.add(buildLegalDetail(asJsonObject2));
                        }
                    }
                } else if (ArraysKt.contains(OneIDTrackerEvent.INSTANCE.getPROFILE_PPU_CODES(), code) && (inputName = gCError.getInputName()) != null) {
                    arrayList3.add(new Field(inputName, true, null));
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList.add(new LegalPPU(arrayList2));
            }
            if (!arrayList3.isEmpty()) {
                arrayList.add(new ProfileChangePPU(arrayList3));
            }
        }
        return arrayList;
    }

    private final LegalDetail buildLegalDetail(JsonObject disclosure) {
        JsonElement jsonElement;
        JsonElement jsonElement2;
        JsonElement jsonElement3 = disclosure.get("content");
        String asString = null;
        JsonObject asJsonObject = jsonElement3 != null ? jsonElement3.getAsJsonObject() : null;
        JsonArray asJsonArray = (asJsonObject == null || (jsonElement2 = asJsonObject.get(OTUXParamsKeys.OT_UX_LINKS)) == null) ? null : jsonElement2.getAsJsonArray();
        List<PlainTextLink> listBuildPlainTextLinks = asJsonArray != null ? buildPlainTextLinks(asJsonArray) : null;
        JsonElement jsonElement4 = disclosure.get("disclosureCode");
        String asString2 = jsonElement4 != null ? jsonElement4.getAsString() : null;
        JsonElement jsonElement5 = disclosure.get("requiresActiveConsent");
        Boolean boolValueOf = jsonElement5 != null ? Boolean.valueOf(jsonElement5.getAsBoolean()) : null;
        if (asJsonObject != null && (jsonElement = asJsonObject.get(MessagingConstants.ContentCard.UIKeys.TEXT)) != null) {
            asString = jsonElement.getAsString();
        }
        return new LegalDetail(asString2, boolValueOf, false, asString, listBuildPlainTextLinks);
    }

    private final List<PlainTextLink> buildPlainTextLinks(JsonArray linkElements) {
        ArrayList arrayList = new ArrayList();
        Iterator it = linkElements.iterator();
        while (it.hasNext()) {
            JsonObject asJsonObject = ((JsonElement) it.next()).getAsJsonObject();
            JsonElement jsonElement = asJsonObject.get("start");
            String asString = null;
            Integer numValueOf = jsonElement != null ? Integer.valueOf(jsonElement.getAsInt()) : null;
            JsonElement jsonElement2 = asJsonObject.get("label");
            String asString2 = jsonElement2 != null ? jsonElement2.getAsString() : null;
            JsonElement jsonElement3 = asJsonObject.get("href");
            if (jsonElement3 != null) {
                asString = jsonElement3.getAsString();
            }
            arrayList.add(new PlainTextLink(numValueOf, asString2, asString));
        }
        return arrayList;
    }

    @Override // com.disney.id.android.Session
    public void getGuestFlow(String loginValue, final OneIDCallback<GuestFlowCallbackData> callback, String conversationId, OptionalConfigs optionalConfigs) {
        Intrinsics.checkNotNullParameter(loginValue, "loginValue");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final TrackerEventKey trackerEventKeyStartTransactionEvent$default = Tracker.DefaultImpls.startTransactionEvent$default(getTracker$OneID_release(), conversationId, EventAction.SERVICE_GUESTFLOW, getSwid$OneID_release().get(), null, optionalConfigs, 8, null);
        getGcService$OneID_release().getGuestflow(trackerEventKeyStartTransactionEvent$default.getId(), trackerEventKeyStartTransactionEvent$default.getActionName(), MapsKt.mapOf(TuplesKt.to("email", loginValue))).enqueue(new TypeToken<BaseGCResponse<JsonElement>>() { // from class: com.disney.id.android.OneIDSession$getGuestFlow$typeToken$1
        }, new GCErrorHandlingAdapter.GCCallback<BaseGCResponse<JsonElement>>() { // from class: com.disney.id.android.OneIDSession.getGuestFlow.1
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.disney.id.android.services.GCErrorHandlingAdapter.GCCallback
            public void onResponseSuccess(Response<BaseGCResponse<JsonElement>> response, Response<BaseGCResponse<JsonElement>> unconvertedResponse) throws JSONException {
                JsonElement jsonElement;
                GCResponseError error;
                GCErrorContent content;
                GCErrorContent content2;
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(unconvertedResponse, "unconvertedResponse");
                Logger logger$OneID_release = OneIDSession.this.getLogger$OneID_release();
                String str = OneIDSession.TAG;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
                Logger.DefaultImpls.d$default(logger$OneID_release, str, "getGuestFlow // onResponseSuccess", null, 4, null);
                OneIDTrackerEvent event = OneIDSession.this.getTracker$OneID_release().getEvent(trackerEventKeyStartTransactionEvent$default);
                if (event != null) {
                    OneIDTrackerEvent.appendCodes$OneID_release$default(event, null, null, "httpstatus(" + unconvertedResponse.code() + ")", 3, null);
                }
                BaseGCResponse baseGCResponse = (BaseGCResponse) response.body();
                Object text = null;
                if (baseGCResponse != null && (error = baseGCResponse.getError()) != null) {
                    OneIDSession oneIDSession = OneIDSession.this;
                    TrackerEventKey trackerEventKey = trackerEventKeyStartTransactionEvent$default;
                    OneIDCallback<GuestFlowCallbackData> oneIDCallback = callback;
                    Logger logger$OneID_release2 = oneIDSession.getLogger$OneID_release();
                    String str2 = OneIDSession.TAG;
                    Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$cp(...)");
                    Logger.DefaultImpls.d$default(logger$OneID_release2, str2, "getGuestFlow // have error body // " + error, null, 4, null);
                    List<GCError> errors = error.getErrors();
                    if (errors == null || errors.isEmpty()) {
                        OneIDError oneIDError = new OneIDError("UNKNOWN_ERROR", "No errors in error collection", null, 4, null);
                        Tracker.DefaultImpls.finishEvent$default(oneIDSession.getTracker$OneID_release(), trackerEventKey, true, OneIDTrackerEvent.ERROR_CODE_INVALID_RESPONSE, OneIDTrackerEvent.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, "missing(error)", false, 32, null);
                        oneIDCallback.onFailure(new GuestFlowCallbackData(null, false, oneIDError, 1, null));
                        return;
                    }
                    List<GCError> errors2 = error.getErrors();
                    GCError gCError = errors2 != null ? (GCError) CollectionsKt.first(errors2) : null;
                    if (StringsKt.equals$default(error.getKeyCategory(), OneIDTrackerEvent.ERROR_CATEGORY_ACTIONABLE_INPUT, false, 2, (Object) null)) {
                        if (StringsKt.equals$default(gCError != null ? gCError.getInputName() : null, "email", false, 2, (Object) null)) {
                            OneIDError oneIDError2 = new OneIDError("INVALID_LOGIN_VALUE", (gCError == null || (content2 = gCError.getContent()) == null) ? null : content2.getText(), null, 4, null);
                            Tracker.DefaultImpls.finishEvent$default(oneIDSession.getTracker$OneID_release(), trackerEventKey, false, gCError != null ? gCError.getCode() : null, error.getKeyCategory(), null, false, 48, null);
                            oneIDCallback.onFailure(new GuestFlowCallbackData(null, false, oneIDError2, 1, null));
                            return;
                        }
                    }
                    if (!StringsKt.equals$default(error.getKeyCategory(), OneIDTrackerEvent.ERROR_CATEGORY_ADVISORY, false, 2, (Object) null)) {
                        if (gCError != null && (content = gCError.getContent()) != null) {
                            text = content.getText();
                        }
                        OneIDError oneIDError3 = new OneIDError("UNKNOWN_ERROR", text, null, 4, null);
                        Tracker.DefaultImpls.finishEvent$default(oneIDSession.getTracker$OneID_release(), trackerEventKey, false, error.getKeyErrorCode(), error.getKeyCategory(), null, false, 48, null);
                        oneIDCallback.onFailure(new GuestFlowCallbackData(null, false, oneIDError3, 1, null));
                        return;
                    }
                }
                BaseGCResponse baseGCResponse2 = (BaseGCResponse) response.body();
                if (baseGCResponse2 == null || (jsonElement = (JsonElement) baseGCResponse2.getData()) == null) {
                    OneIDSession oneIDSession2 = OneIDSession.this;
                    TrackerEventKey trackerEventKey2 = trackerEventKeyStartTransactionEvent$default;
                    OneIDCallback<GuestFlowCallbackData> oneIDCallback2 = callback;
                    Logger logger$OneID_release3 = oneIDSession2.getLogger$OneID_release();
                    String str3 = OneIDSession.TAG;
                    Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$cp(...)");
                    Logger.DefaultImpls.wtf$default(logger$OneID_release3, str3, "Lack of data in response, code should have exited before now.", null, 4, null);
                    Tracker.DefaultImpls.finishEvent$default(oneIDSession2.getTracker$OneID_release(), trackerEventKey2, true, OneIDTrackerEvent.ERROR_CODE_INVALID_RESPONSE, OneIDTrackerEvent.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, "missing(data)", false, 32, null);
                    oneIDCallback2.onFailure(new GuestFlowCallbackData(null, false, new OneIDError("UNKNOWN_ERROR", "The service did not return data", null, 4, null), 1, null));
                    return;
                }
                OneIDSession oneIDSession3 = OneIDSession.this;
                TrackerEventKey trackerEventKey3 = trackerEventKeyStartTransactionEvent$default;
                OneIDCallback<GuestFlowCallbackData> oneIDCallback3 = callback;
                String string = new JSONObject(jsonElement.toString()).getString("guestFlow");
                if (string != null) {
                    switch (string.hashCode()) {
                        case -1398051596:
                            if (string.equals("REGISTRATION_FLOW")) {
                                text = GuestFlow.REGISTER;
                            }
                            break;
                        case -1233395612:
                            if (string.equals("LOGIN_FLOW")) {
                                text = GuestFlow.LOGIN;
                            }
                            break;
                        case -641365302:
                            if (string.equals("CONTACT_CSR_FLOW")) {
                                text = GuestFlow.CONTACT_CSR;
                            }
                            break;
                        case 822523800:
                            if (string.equals("RECOVERY_FLOW")) {
                                text = GuestFlow.RECOVERY;
                            }
                            break;
                    }
                }
                if (text != null) {
                    Tracker.DefaultImpls.finishEvent$default(oneIDSession3.getTracker$OneID_release(), trackerEventKey3, false, null, null, "flow(" + text + ")", false, 44, null);
                    oneIDCallback3.onSuccess(new GuestFlowCallbackData(text, true, null, 4, null));
                } else {
                    OneIDError oneIDError4 = new OneIDError("UNKNOWN_ERROR", "Couldn't parse the guest flow response", null, 4, null);
                    Tracker.DefaultImpls.finishEvent$default(oneIDSession3.getTracker$OneID_release(), trackerEventKey3, true, OneIDTrackerEvent.ERROR_CODE_INVALID_RESPONSE, OneIDTrackerEvent.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, "flow(unknown)", false, 32, null);
                    oneIDCallback3.onFailure(new GuestFlowCallbackData(null, false, oneIDError4, 1, null));
                }
            }

            @Override // com.disney.id.android.services.GCErrorHandlingAdapter.GCCallback
            public void onResponseFailure(Response<?> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                callback.onFailure(new GuestFlowCallbackData(null, false, OneIDSession.this.buildErrorFromResponseFailure(trackerEventKeyStartTransactionEvent$default, response, "Failed to get guest-flow at server"), 1, null));
            }

            @Override // com.disney.id.android.services.GCErrorHandlingAdapter.GCCallback
            public void onError(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                callback.onFailure(new GuestFlowCallbackData(null, false, OneIDSession.this.buildErrorFromOnError(trackerEventKeyStartTransactionEvent$default, throwable, "Unable to get guest-flow at server"), 1, null));
            }
        });
    }

    private final JsonObject getRegisterBody(List<Field> fields, List<MarketingDetail> marketing, List<LegalDetail> legal, OptionalConfigs options) {
        String reportingSource;
        JsonObject jsonObject = new JsonObject();
        JsonElement jsonObject2 = new JsonObject();
        for (Field field : fields) {
            if (Intrinsics.areEqual(field.getName(), "password")) {
                String value = field.getValue();
                if (value != null) {
                    jsonObject.addProperty(field.getName(), value);
                }
            } else {
                String value2 = field.getValue();
                if (value2 != null) {
                    jsonObject2.addProperty(field.getName(), value2);
                }
            }
        }
        jsonObject.add("profile", jsonObject2);
        if (marketing != null) {
            JsonElement jsonArray = new JsonArray();
            for (MarketingDetail marketingDetail : marketing) {
                JsonElement jsonObject3 = new JsonObject();
                jsonObject3.addProperty("code", marketingDetail.getCode());
                jsonObject3.addProperty("subscribed", Boolean.valueOf(marketingDetail.getSubscribed()));
                jsonObject3.addProperty("textID", marketingDetail.getTextId());
                jsonArray.add(jsonObject3);
            }
            jsonObject.add("marketing", jsonArray);
            if (options == null || (reportingSource = options.getReportingSource()) == null) {
                reportingSource = "";
            }
            jsonObject.addProperty("marketingSource", reportingSource);
        }
        if (legal != null) {
            JsonElement jsonArray2 = new JsonArray();
            for (LegalDetail legalDetail : legal) {
                if (legalDetail.getAccepted()) {
                    jsonArray2.add(legalDetail.getCode());
                }
            }
            jsonObject.add("legalAssertions", jsonArray2);
        }
        return jsonObject;
    }

    private final boolean getAutogenerateUsernameQuery(List<Field> fields) {
        Object next;
        Iterator<T> it = fields.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((Field) next).getName(), "username"));
        Field field = (Field) next;
        if (field == null) {
            return getScalpController$OneID_release().canAutogenerateUsername();
        }
        if (!field.getRequired()) {
            return false;
        }
        String value = field.getValue();
        return (value == null || StringsKt.isBlank(value)) && getScalpController$OneID_release().canAutogenerateUsername();
    }

    @Override // com.disney.id.android.Session
    public void register(List<Field> fields, List<MarketingDetail> marketing, List<LegalDetail> legal, final OneIDCallback<GuestCallbackData> callback, String conversationId, OptionalConfigs optionalConfigs) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final TrackerEventKey trackerEventKeyStartTransactionEvent$default = Tracker.DefaultImpls.startTransactionEvent$default(getTracker$OneID_release(), conversationId, EventAction.SERVICE_REGISTER, getSwid$OneID_release().get(), null, optionalConfigs, 8, null);
        getGcService$OneID_release().register(trackerEventKeyStartTransactionEvent$default.getId(), trackerEventKeyStartTransactionEvent$default.getActionName(), getRegisterBody(fields, marketing, legal, optionalConfigs), Boolean.valueOf(getAutogenerateUsernameQuery(fields))).enqueue(new TypeToken<BaseGCResponse<JsonElement>>() { // from class: com.disney.id.android.OneIDSession$register$typeToken$1
        }, new GCErrorHandlingAdapter.GCCallback<BaseGCResponse<JsonElement>>() { // from class: com.disney.id.android.OneIDSession.register.1
            @Override // com.disney.id.android.services.GCErrorHandlingAdapter.GCCallback
            public void onResponseSuccess(Response<BaseGCResponse<JsonElement>> response, Response<BaseGCResponse<JsonElement>> unconvertedResponse) {
                JsonElement jsonElement;
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(unconvertedResponse, "unconvertedResponse");
                OneIDTrackerEvent event = OneIDSession.this.getTracker$OneID_release().getEvent(trackerEventKeyStartTransactionEvent$default);
                if (event != null) {
                    OneIDTrackerEvent.appendCodes$OneID_release$default(event, null, null, "httpstatus(" + response.code() + ")", 3, null);
                }
                BaseGCResponse baseGCResponse = (BaseGCResponse) response.body();
                OneIDError oneIDErrorHandleGuestError = OneIDSession.this.handleGuestError(baseGCResponse != null ? baseGCResponse.getError() : null, trackerEventKeyStartTransactionEvent$default, callback);
                if (baseGCResponse != null && (jsonElement = (JsonElement) baseGCResponse.getData()) != null) {
                    OneIDSession oneIDSession = OneIDSession.this;
                    TrackerEventKey trackerEventKey = trackerEventKeyStartTransactionEvent$default;
                    OneIDCallback<GuestCallbackData> oneIDCallback = callback;
                    GuestCallbackData guestCallbackDataBuildGuestCallbackData = oneIDSession.buildGuestCallbackData(jsonElement, trackerEventKey, oneIDErrorHandleGuestError, response);
                    if (guestCallbackDataBuildGuestCallbackData.getSuccess()) {
                        oneIDCallback.onSuccess(guestCallbackDataBuildGuestCallbackData);
                        return;
                    } else {
                        oneIDCallback.onFailure(guestCallbackDataBuildGuestCallbackData);
                        return;
                    }
                }
                OneIDSession oneIDSession2 = OneIDSession.this;
                TrackerEventKey trackerEventKey2 = trackerEventKeyStartTransactionEvent$default;
                OneIDCallback<GuestCallbackData> oneIDCallback2 = callback;
                Tracker.DefaultImpls.finishEvent$default(oneIDSession2.getTracker$OneID_release(), trackerEventKey2, true, OneIDTrackerEvent.ERROR_CODE_INVALID_RESPONSE, OneIDTrackerEvent.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, "missing(data)", false, 32, null);
                Logger logger$OneID_release = oneIDSession2.getLogger$OneID_release();
                String str = OneIDSession.TAG;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
                Logger.DefaultImpls.w$default(logger$OneID_release, str, "Guest returned from GC caused an unexpected error", null, 4, null);
                oneIDCallback2.onFailure(new GuestCallbackData(false, new OneIDError("UNKNOWN_ERROR", "Guest returned from GC caused an unexpected error", new Exception(response.toString())), null, false, null, null, 48, null));
            }

            @Override // com.disney.id.android.services.GCErrorHandlingAdapter.GCCallback
            public void onResponseFailure(Response<?> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                callback.onFailure(new GuestCallbackData(false, OneIDSession.this.buildErrorFromResponseFailure(trackerEventKeyStartTransactionEvent$default, response, "Failed to register guest with GC"), null, false, null, null, 48, null));
            }

            @Override // com.disney.id.android.services.GCErrorHandlingAdapter.GCCallback
            public void onError(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                callback.onFailure(new GuestCallbackData(false, OneIDSession.this.buildErrorFromOnError(trackerEventKeyStartTransactionEvent$default, throwable, "Error registering guest with GC"), null, false, null, null, 48, null));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GuestCallbackData buildGuestCallbackData(JsonElement data, TrackerEventKey trackerEventKey, OneIDError ppuError, Response<BaseGCResponse<JsonElement>> response) {
        JsonObject jsonObjectProcessNewToken$OneID_release = processNewToken$OneID_release(data, trackerEventKey);
        if (jsonObjectProcessNewToken$OneID_release != null) {
            saveGuestOrTokenToStorage$OneID_release(data, (JsonElement) jsonObjectProcessNewToken$OneID_release);
            loadGuestFromStorage(trackerEventKey);
            Logger logger$OneID_release = getLogger$OneID_release();
            String str = TAG;
            Intrinsics.checkNotNullExpressionValue(str, "TAG");
            Logger.DefaultImpls.d$default(logger$OneID_release, str, "Guest successfully returned from GC", null, 4, null);
            Tracker.DefaultImpls.finishEvent$default(getTracker$OneID_release(), trackerEventKey, false, null, null, null, false, 62, null);
            return new GuestCallbackData(true, ppuError, getGuestHandler$OneID_release().get(), true, null, null, 48, null);
        }
        Tracker.DefaultImpls.finishEvent$default(getTracker$OneID_release(), trackerEventKey, false, OneIDTrackerEvent.ERROR_CODE_INVALID_RESPONSE, OneIDTrackerEvent.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, "missing(token)", false, 32, null);
        Logger logger$OneID_release2 = getLogger$OneID_release();
        String str2 = TAG;
        Intrinsics.checkNotNullExpressionValue(str2, "TAG");
        Logger.DefaultImpls.w$default(logger$OneID_release2, str2, "Guest returned from GC has no token", null, 4, null);
        return new GuestCallbackData(false, new OneIDError("UNKNOWN_ERROR", "Guest returned from GC caused an unexpected error", new Exception(response.toString())), null, false, null, null, 48, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.id.android.Session
    public void beginRecovery(LookupValue lookupValue, String conversationId, OptionalConfigs optionalConfigs, final OneIDCallback<OneIDCallbackData> callback) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(lookupValue, "lookupValue");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final TrackerEventKey trackerEventKeyStartTransactionEvent$default = Tracker.DefaultImpls.startTransactionEvent$default(getTracker$OneID_release(), null, EventAction.SERVICE_OTP_RECOVERY, getSwid$OneID_release().get(), null, optionalConfigs, 9, null);
        GCService gcService$OneID_release = getGcService$OneID_release();
        String id = trackerEventKeyStartTransactionEvent$default.getId();
        String actionName = trackerEventKeyStartTransactionEvent$default.getActionName();
        JsonObject jsonObject = new JsonObject();
        if (!(lookupValue instanceof LookupValue.Email)) {
            throw new NoWhenBranchMatchedException();
        }
        jsonObject.addProperty("lookupValue", (String) LookupValueKt.getExhaustive(((LookupValue.Email) lookupValue).getEmail()));
        Unit unit = Unit.INSTANCE;
        gcService$OneID_release.notificationOtpRecovery(id, actionName, jsonObject).enqueue(new TypeToken<BaseGCResponse<JsonElement>>() { // from class: com.disney.id.android.OneIDSession$beginRecovery$typeToken$1
        }, new GCErrorHandlingAdapter.GCCallback<BaseGCResponse<JsonElement>>() { // from class: com.disney.id.android.OneIDSession.beginRecovery.1
            @Override // com.disney.id.android.services.GCErrorHandlingAdapter.GCCallback
            public void onResponseSuccess(Response<BaseGCResponse<JsonElement>> response, Response<BaseGCResponse<JsonElement>> unconvertedResponse) {
                String keyErrorMessage;
                JsonElement jsonElement;
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(unconvertedResponse, "unconvertedResponse");
                OneIDTrackerEvent event = OneIDSession.this.getTracker$OneID_release().getEvent(trackerEventKeyStartTransactionEvent$default);
                if (event != null) {
                    OneIDTrackerEvent.appendCodes$OneID_release$default(event, null, null, "httpstatus(" + response.code() + ")", 3, null);
                }
                BaseGCResponse baseGCResponse = (BaseGCResponse) response.body();
                JsonElement jsonElement2 = baseGCResponse != null ? (JsonElement) baseGCResponse.getData() : null;
                JsonObject jsonObject2 = jsonElement2 instanceof JsonObject ? (JsonObject) jsonElement2 : null;
                String asString = (jsonObject2 == null || (jsonElement = jsonObject2.get("sessionId")) == null) ? null : jsonElement.getAsString();
                if (asString != null) {
                    OneIDSession.this.getRecoveryContext$OneID_release().setSessionId(asString);
                    Tracker.DefaultImpls.finishEvent$default(OneIDSession.this.getTracker$OneID_release(), trackerEventKeyStartTransactionEvent$default, false, null, null, null, false, 62, null);
                    callback.onSuccess(new OneIDCallbackData(true, null, 2, null));
                    return;
                }
                GCResponseError error = baseGCResponse != null ? baseGCResponse.getError() : null;
                String keyErrorCode = error != null ? error.getKeyErrorCode() : null;
                Tracker.DefaultImpls.finishEvent$default(OneIDSession.this.getTracker$OneID_release(), trackerEventKeyStartTransactionEvent$default, false, keyErrorCode, error != null ? error.getKeyCategory() : null, null, false, 48, null);
                if (keyErrorCode == null) {
                    keyErrorCode = "UNKNOWN_ERROR";
                }
                String str = keyErrorCode;
                if (error == null || (keyErrorMessage = error.getKeyErrorMessage()) == null) {
                    keyErrorMessage = "";
                }
                callback.onFailure(new OneIDCallbackData(false, new OneIDError(str, keyErrorMessage, null, 4, null)));
            }

            @Override // com.disney.id.android.services.GCErrorHandlingAdapter.GCCallback
            public void onResponseFailure(Response<?> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                callback.onFailure(new OneIDCallbackData(false, OneIDSession.this.buildErrorFromResponseFailure(trackerEventKeyStartTransactionEvent$default, response, "Failed to begin recovery with GC")));
            }

            @Override // com.disney.id.android.services.GCErrorHandlingAdapter.GCCallback
            public void onError(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                callback.onFailure(new OneIDCallbackData(false, OneIDSession.this.buildErrorFromOnError(trackerEventKeyStartTransactionEvent$default, throwable, "Error calling begin recovery with email on GC")));
            }
        });
    }

    @Override // com.disney.id.android.Session
    public void validateOTP(String otp, final OneIDCallback<OneIDCallbackData> callback, String conversationId, OptionalConfigs optionalConfigs) {
        Intrinsics.checkNotNullParameter(otp, "otp");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final TrackerEventKey trackerEventKeyStartTransactionEvent$default = Tracker.DefaultImpls.startTransactionEvent$default(getTracker$OneID_release(), conversationId, EventAction.SERVICE_OTP_REDEEM, getSwid$OneID_release().get(), null, optionalConfigs, 8, null);
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("passcode", otp);
        JsonElement jsonArray = new JsonArray();
        String sessionId = getRecoveryContext$OneID_release().getSessionId();
        if (sessionId != null) {
            jsonArray.add(sessionId);
        }
        jsonObject.add("sessionIds", jsonArray);
        getGcService$OneID_release().otpRedeem(trackerEventKeyStartTransactionEvent$default.getId(), trackerEventKeyStartTransactionEvent$default.getActionName(), jsonObject).enqueue(new TypeToken<BaseGCResponse<JsonElement>>() { // from class: com.disney.id.android.OneIDSession$validateOTP$typeToken$1
        }, new GCErrorHandlingAdapter.GCCallback<BaseGCResponse<JsonElement>>() { // from class: com.disney.id.android.OneIDSession.validateOTP.1
            @Override // com.disney.id.android.services.GCErrorHandlingAdapter.GCCallback
            public void onResponseSuccess(Response<BaseGCResponse<JsonElement>> response, Response<BaseGCResponse<JsonElement>> unconvertedResponse) {
                Pair pair;
                Iterable asJsonArray;
                JsonElement jsonElement;
                JsonObject asJsonObject;
                JsonPrimitive asJsonPrimitive;
                JsonObject asJsonObject2;
                JsonPrimitive asJsonPrimitive2;
                GCResponseError error;
                JsonElement jsonElement2;
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(unconvertedResponse, "unconvertedResponse");
                OneIDTrackerEvent event = OneIDSession.this.getTracker$OneID_release().getEvent(trackerEventKeyStartTransactionEvent$default);
                if (event != null) {
                    OneIDTrackerEvent.appendCodes$OneID_release$default(event, null, null, "httpstatus(" + response.code() + ")", 3, null);
                }
                BaseGCResponse baseGCResponse = (BaseGCResponse) response.body();
                Unit unit = null;
                JsonObject asJsonObject3 = (baseGCResponse == null || (jsonElement2 = (JsonElement) baseGCResponse.getData()) == null || !jsonElement2.isJsonObject()) ? null : jsonElement2.getAsJsonObject();
                if (baseGCResponse != null && (error = baseGCResponse.getError()) != null) {
                    callback.onFailure(new OneIDCallbackData(false, OneIDSession.this.buildErrorFromResponse(trackerEventKeyStartTransactionEvent$default, error)));
                    unit = Unit.INSTANCE;
                } else {
                    Pair pair2 = new Pair((asJsonObject3 == null || (asJsonObject2 = asJsonObject3.getAsJsonObject("recoveryToken")) == null || (asJsonPrimitive2 = asJsonObject2.getAsJsonPrimitive(Token.ACCESS_TOKEN)) == null) ? null : asJsonPrimitive2.getAsString(), (asJsonObject3 == null || (asJsonArray = asJsonObject3.getAsJsonArray("accountRecoveryProfiles")) == null || (jsonElement = (JsonElement) CollectionsKt.firstOrNull(asJsonArray)) == null || (asJsonObject = jsonElement.getAsJsonObject()) == null || (asJsonPrimitive = asJsonObject.getAsJsonPrimitive("swid")) == null) ? null : asJsonPrimitive.getAsString());
                    if (pair2.getFirst() == null || pair2.getSecond() == null) {
                        pair = null;
                    } else {
                        Object first = pair2.getFirst();
                        Intrinsics.checkNotNull(first, "null cannot be cast to non-null type kotlin.String");
                        Object second = pair2.getSecond();
                        Intrinsics.checkNotNull(second, "null cannot be cast to non-null type kotlin.String");
                        pair = new Pair((String) first, (String) second);
                    }
                    if (pair != null) {
                        OneIDSession oneIDSession = OneIDSession.this;
                        TrackerEventKey trackerEventKey = trackerEventKeyStartTransactionEvent$default;
                        OneIDCallback<OneIDCallbackData> oneIDCallback = callback;
                        oneIDSession.getRecoveryContext$OneID_release().save((String) pair.component1(), (String) pair.component2());
                        Logger logger$OneID_release = oneIDSession.getLogger$OneID_release();
                        String str = OneIDSession.TAG;
                        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
                        Logger.DefaultImpls.d$default(logger$OneID_release, str, "access token successfully returned from GC", null, 4, null);
                        Tracker.DefaultImpls.finishEvent$default(oneIDSession.getTracker$OneID_release(), trackerEventKey, false, null, null, null, false, 62, null);
                        oneIDCallback.onSuccess(new OneIDCallbackData(true, null, 2, null));
                        unit = Unit.INSTANCE;
                    }
                }
                if (unit == null) {
                    callback.onFailure(new OneIDCallbackData(false, OneIDSession.this.buildErrorInvalidJson(trackerEventKeyStartTransactionEvent$default, response)));
                }
            }

            @Override // com.disney.id.android.services.GCErrorHandlingAdapter.GCCallback
            public void onResponseFailure(Response<?> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                callback.onFailure(new OneIDCallbackData(false, OneIDSession.this.buildErrorFromResponseFailure(trackerEventKeyStartTransactionEvent$default, response, "Failed to validate OTP with GC")));
            }

            @Override // com.disney.id.android.services.GCErrorHandlingAdapter.GCCallback
            public void onError(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                callback.onFailure(new OneIDCallbackData(false, OneIDSession.this.buildErrorFromOnError(trackerEventKeyStartTransactionEvent$default, throwable, "Error validating OTP with GC")));
            }
        });
    }

    @Override // com.disney.id.android.Session
    public void completeRecovery(final String password, final OneIDCallback<GuestCallbackData> callback, final String conversationId, final OptionalConfigs optionalConfigs) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        final TrackerEventKey trackerEventKeyStartTransactionEvent$default = Tracker.DefaultImpls.startTransactionEvent$default(getTracker$OneID_release(), conversationId, EventAction.SERVICE_LOGIN_RECOVERY, getSwid$OneID_release().get(), null, optionalConfigs, 8, null);
        GCService gcService$OneID_release = getGcService$OneID_release();
        String id = trackerEventKeyStartTransactionEvent$default.getId();
        String actionName = trackerEventKeyStartTransactionEvent$default.getActionName();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("recoveryToken", getRecoveryContext$OneID_release().getAccessToken());
        jsonObject.addProperty("swid", getRecoveryContext$OneID_release().getSwid());
        Unit unit = Unit.INSTANCE;
        gcService$OneID_release.loginRecoveryToken(id, actionName, jsonObject).enqueue(new TypeToken<BaseGCResponse<JsonElement>>() { // from class: com.disney.id.android.OneIDSession$completeRecovery$typeToken$1
        }, new GCErrorHandlingAdapter.GCCallback<BaseGCResponse<JsonElement>>() { // from class: com.disney.id.android.OneIDSession.completeRecovery.1
            @Override // com.disney.id.android.services.GCErrorHandlingAdapter.GCCallback
            public void onResponseSuccess(Response<BaseGCResponse<JsonElement>> response, Response<BaseGCResponse<JsonElement>> unconvertedResponse) {
                OneIDError oneIDError;
                String str;
                String str2;
                JsonElement jsonElement;
                JsonElement asJsonObject;
                OptionalConfigs optionalConfigs2;
                OneIDSession oneIDSession;
                GuestCallbackData guestCallbackData;
                GuestCallbackData guestCallbackData2;
                OneIDError oneIDError2;
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(unconvertedResponse, "unconvertedResponse");
                OneIDTrackerEvent event = OneIDSession.this.getTracker$OneID_release().getEvent(trackerEventKeyStartTransactionEvent$default);
                if (event != null) {
                    OneIDTrackerEvent.appendCodes$OneID_release$default(event, null, null, "httpstatus(" + response.code() + ")", 3, null);
                }
                BaseGCResponse baseGCResponse = (BaseGCResponse) response.body();
                GCResponseError error = baseGCResponse != null ? baseGCResponse.getError() : null;
                if (error == null) {
                    oneIDError = null;
                    str = null;
                    str2 = "UNKNOWN_ERROR";
                } else {
                    OneIDSession oneIDSession2 = OneIDSession.this;
                    TrackerEventKey trackerEventKey = trackerEventKeyStartTransactionEvent$default;
                    OneIDCallback<GuestCallbackData> oneIDCallback = callback;
                    String keyErrorCode = error.getKeyErrorCode();
                    String keyCategory = error.getKeyCategory();
                    if (Intrinsics.areEqual(keyCategory, OneIDTrackerEvent.ERROR_CATEGORY_ADVISORY)) {
                        oneIDError2 = new OneIDError(keyErrorCode, keyCategory, new Exception(error.toString()));
                    } else {
                        if (!Intrinsics.areEqual(keyCategory, OneIDTrackerEvent.ERROR_CATEGORY_PPU_ACTIONABLE_INPUT)) {
                            Tracker.DefaultImpls.finishEvent$default(oneIDSession2.getTracker$OneID_release(), trackerEventKey, false, keyErrorCode, keyCategory, null, false, 32, null);
                            oneIDCallback.onFailure(new GuestCallbackData(false, new OneIDError(keyErrorCode, keyCategory, new Exception(error.toString())), null, null, null, null, 60, null));
                            return;
                        }
                        oneIDError2 = null;
                    }
                    oneIDError = oneIDError2;
                    str2 = keyErrorCode;
                    str = keyCategory;
                }
                if (baseGCResponse != null && (jsonElement = (JsonElement) baseGCResponse.getData()) != null && (asJsonObject = jsonElement.getAsJsonObject()) != null) {
                    OneIDSession oneIDSession3 = OneIDSession.this;
                    TrackerEventKey trackerEventKey2 = trackerEventKeyStartTransactionEvent$default;
                    String str3 = password;
                    OneIDCallback<GuestCallbackData> oneIDCallback2 = callback;
                    String str4 = conversationId;
                    OptionalConfigs optionalConfigs3 = optionalConfigs;
                    JsonElement jsonElement2 = asJsonObject;
                    JsonObject jsonObjectProcessNewToken$OneID_release = oneIDSession3.processNewToken$OneID_release(jsonElement2, trackerEventKey2);
                    if (jsonObjectProcessNewToken$OneID_release != null) {
                        List listBuildPPUList = error != null ? oneIDSession3.buildPPUList(error) : null;
                        if (listBuildPPUList != null) {
                            Logger logger$OneID_release = oneIDSession3.getLogger$OneID_release();
                            String str5 = OneIDSession.TAG;
                            Intrinsics.checkNotNullExpressionValue(str5, "access$getTAG$cp(...)");
                            Logger.DefaultImpls.d$default(logger$OneID_release, str5, "Stashing guest and returning PPU", null, 4, null);
                            oneIDSession3.getGuestHandler$OneID_release().setStashed(jsonElement2, (JsonElement) jsonObjectProcessNewToken$OneID_release);
                            Tracker.DefaultImpls.finishEvent$default(oneIDSession3.getTracker$OneID_release(), trackerEventKey2, false, str2, str, null, false, 48, null);
                            optionalConfigs2 = optionalConfigs3;
                            guestCallbackData2 = new GuestCallbackData(false, new OneIDError(str2, str, null, 4, null), null, null, listBuildPPUList, null, 44, null);
                            oneIDSession = oneIDSession3;
                        } else {
                            optionalConfigs2 = optionalConfigs3;
                            oneIDSession3.saveGuestOrTokenToStorage$OneID_release(jsonElement2, (JsonElement) jsonObjectProcessNewToken$OneID_release);
                            oneIDSession3.loadGuestFromStorage(trackerEventKey2);
                            Logger logger$OneID_release2 = oneIDSession3.getLogger$OneID_release();
                            String str6 = OneIDSession.TAG;
                            Intrinsics.checkNotNullExpressionValue(str6, "access$getTAG$cp(...)");
                            Logger.DefaultImpls.d$default(logger$OneID_release2, str6, "Guest successfully returned from GC", null, 4, null);
                            Tracker.DefaultImpls.finishEvent$default(oneIDSession3.getTracker$OneID_release(), trackerEventKey2, false, null, null, null, false, 62, null);
                            oneIDSession = oneIDSession3;
                            guestCallbackData2 = new GuestCallbackData(true, oneIDError, oneIDSession.getGuestHandler$OneID_release().get(), null, null, null, 56, null);
                        }
                        guestCallbackData = guestCallbackData2;
                    } else {
                        oneIDCallback2 = oneIDCallback2;
                        str4 = str4;
                        optionalConfigs2 = optionalConfigs3;
                        oneIDSession = oneIDSession3;
                        str3 = str3;
                        Tracker tracker$OneID_release = oneIDSession.getTracker$OneID_release();
                        if (str == null) {
                            str = OneIDTrackerEvent.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR;
                        }
                        Tracker.DefaultImpls.finishEvent$default(tracker$OneID_release, trackerEventKey2, true, str2, str, "missing(token)", false, 32, null);
                        Logger logger$OneID_release3 = oneIDSession.getLogger$OneID_release();
                        String str7 = OneIDSession.TAG;
                        Intrinsics.checkNotNullExpressionValue(str7, "access$getTAG$cp(...)");
                        Logger.DefaultImpls.w$default(logger$OneID_release3, str7, "Guest returned from GC has no token", null, 4, null);
                        guestCallbackData = new GuestCallbackData(false, new OneIDError("UNKNOWN_ERROR", "Guest returned from GC caused an unexpected error", new Exception(response.toString())), null, false, null, null, 48, null);
                    }
                    if (!guestCallbackData.getSuccess() && guestCallbackData.getPpus() == null) {
                        oneIDCallback2.onFailure(guestCallbackData);
                        return;
                    }
                    if (str3 != null) {
                        oneIDSession.changePassword(str3, guestCallbackData, oneIDCallback2, str4, optionalConfigs2);
                        return;
                    }
                    oneIDSession.getRecoveryContext$OneID_release().clear();
                    if (guestCallbackData.getSuccess()) {
                        oneIDCallback2.onSuccess(guestCallbackData);
                        return;
                    } else {
                        oneIDCallback2.onFailure(guestCallbackData);
                        return;
                    }
                }
                callback.onFailure(new GuestCallbackData(false, OneIDSession.this.buildErrorInvalidJson(trackerEventKeyStartTransactionEvent$default, response), null, null, null, null, 60, null));
            }

            @Override // com.disney.id.android.services.GCErrorHandlingAdapter.GCCallback
            public void onResponseFailure(Response<?> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                callback.onFailure(new GuestCallbackData(false, OneIDSession.this.buildErrorFromResponseFailure(trackerEventKeyStartTransactionEvent$default, response, "Failed to validate OTP with GC"), null, null, null, null, 60, null));
            }

            @Override // com.disney.id.android.services.GCErrorHandlingAdapter.GCCallback
            public void onError(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                callback.onFailure(new GuestCallbackData(false, OneIDSession.this.buildErrorFromOnError(trackerEventKeyStartTransactionEvent$default, throwable, "Error validating OTP with GC"), null, null, null, null, 60, null));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void changePassword(String password, final GuestCallbackData guestData, final OneIDCallback<GuestCallbackData> callback, final String conversationId, final OptionalConfigs optionalConfigs) {
        Profile profile;
        final TrackerEventKey trackerEventKeyStartTransactionEvent$default = Tracker.DefaultImpls.startTransactionEvent$default(getTracker$OneID_release(), conversationId, EventAction.SERVICE_CLICKBACK_CHANGE_PASSWORD, getSwid$OneID_release().get(), null, optionalConfigs, 8, null);
        GCService gcService$OneID_release = getGcService$OneID_release();
        String id = trackerEventKeyStartTransactionEvent$default.getId();
        String actionName = trackerEventKeyStartTransactionEvent$default.getActionName();
        JsonObject jsonObject = new JsonObject();
        Guest guest = guestData.getGuest();
        jsonObject.addProperty("loginValue", (guest == null || (profile = guest.getProfile()) == null) ? null : profile.getEmail());
        jsonObject.addProperty("newPassword", password);
        Unit unit = Unit.INSTANCE;
        gcService$OneID_release.changePassword(id, actionName, jsonObject).enqueue(new TypeToken<BaseGCResponse<JsonElement>>() { // from class: com.disney.id.android.OneIDSession$changePassword$typeToken$1
        }, new GCErrorHandlingAdapter.GCCallback<BaseGCResponse<JsonElement>>() { // from class: com.disney.id.android.OneIDSession.changePassword.1
            @Override // com.disney.id.android.services.GCErrorHandlingAdapter.GCCallback
            public void onResponseSuccess(Response<BaseGCResponse<JsonElement>> response, Response<BaseGCResponse<JsonElement>> unconvertedResponse) {
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(unconvertedResponse, "unconvertedResponse");
                OneIDTrackerEvent event = OneIDSession.this.getTracker$OneID_release().getEvent(trackerEventKeyStartTransactionEvent$default);
                if (event != null) {
                    OneIDTrackerEvent.appendCodes$OneID_release$default(event, null, null, "httpstatus(" + response.code() + ")", 3, null);
                }
                int iCode = unconvertedResponse.code();
                if (iCode == 200) {
                    OneIDSession.this.getRecoveryContext$OneID_release().clear();
                    Tracker.DefaultImpls.finishEvent$default(OneIDSession.this.getTracker$OneID_release(), trackerEventKeyStartTransactionEvent$default, false, null, null, null, false, 62, null);
                    if (guestData.getSuccess()) {
                        callback.onSuccess(guestData);
                        return;
                    } else {
                        callback.onFailure(guestData);
                        return;
                    }
                }
                if (iCode == 400) {
                    OneIDSession.this.getGuestHandler$OneID_release().setStashed(null, null);
                    OneIDSession.this.end(optionalConfigs, conversationId);
                    Tracker.DefaultImpls.finishEvent$default(OneIDSession.this.getTracker$OneID_release(), trackerEventKeyStartTransactionEvent$default, false, OneIDTrackerEvent.ERROR_CODE_UNEXPECTED_RESPONSE, OneIDTrackerEvent.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, null, false, 48, null);
                    BaseGCResponse baseGCResponse = (BaseGCResponse) response.body();
                    GCResponseError error = baseGCResponse != null ? baseGCResponse.getError() : null;
                    callback.onFailure(new GuestCallbackData(false, new OneIDError(String.valueOf(unconvertedResponse.code()), error != null ? error.getKeyErrorMessage() : null, null, 4, null), null, null, null, null, 60, null));
                    return;
                }
                OneIDSession.this.getGuestHandler$OneID_release().setStashed(null, null);
                OneIDSession.this.end(optionalConfigs, conversationId);
                callback.onFailure(new GuestCallbackData(false, OneIDSession.this.buildErrorFromResponseFailure(trackerEventKeyStartTransactionEvent$default, unconvertedResponse, "Failed to change password with GC"), null, null, null, null, 60, null));
            }

            @Override // com.disney.id.android.services.GCErrorHandlingAdapter.GCCallback
            public void onResponseFailure(Response<?> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                callback.onFailure(new GuestCallbackData(false, OneIDSession.this.buildErrorFromResponseFailure(trackerEventKeyStartTransactionEvent$default, response, "Failed to validate OTP with GC"), null, null, null, null, 60, null));
            }

            @Override // com.disney.id.android.services.GCErrorHandlingAdapter.GCCallback
            public void onError(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                callback.onFailure(new GuestCallbackData(false, OneIDSession.this.buildErrorFromOnError(trackerEventKeyStartTransactionEvent$default, throwable, "Error validating OTP with GC"), null, null, null, null, 60, null));
            }
        });
    }

    static /* synthetic */ OneIDError buildErrorFromOnError$default(OneIDSession oneIDSession, TrackerEventKey trackerEventKey, Throwable th, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        return oneIDSession.buildErrorFromOnError(trackerEventKey, th, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OneIDError buildErrorFromOnError(TrackerEventKey trackerEventKey, Throwable throwable, String loggerMessage) {
        String localizedMessage = throwable.getLocalizedMessage();
        String str = "TIMED_OUT";
        String str2 = StringsKt.contains$default(String.valueOf(localizedMessage == null ? throwable : localizedMessage), "timeout", false, 2, (Object) null) ? "TIMED_OUT" : OneIDTrackerEvent.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR;
        String localizedMessage2 = throwable.getLocalizedMessage();
        Tracker.DefaultImpls.finishEvent$default(getTracker$OneID_release(), trackerEventKey, false, (StringsKt.contains$default(String.valueOf(localizedMessage2 == null ? throwable : localizedMessage2), "malformed JSON", false, 2, (Object) null) || (throwable instanceof JsonSyntaxException)) ? "INVALID_JSON" : OneIDTrackerEvent.ERROR_CODE_UNEXPECTED_RESPONSE, str2, "throwable(" + throwable.getMessage() + ")", false, 32, null);
        if (loggerMessage != null) {
            Logger logger$OneID_release = getLogger$OneID_release();
            String str3 = TAG;
            Intrinsics.checkNotNullExpressionValue(str3, "TAG");
            Logger.DefaultImpls.w$default(logger$OneID_release, str3, loggerMessage, null, 4, null);
        }
        String localizedMessage3 = throwable.getLocalizedMessage();
        if (StringsKt.contains$default(String.valueOf(localizedMessage3 == null ? throwable : localizedMessage3), "malformed JSON", false, 2, (Object) null) || (throwable instanceof JsonSyntaxException)) {
            str = "INVALID_JSON";
        } else {
            String localizedMessage4 = throwable.getLocalizedMessage();
            if (!StringsKt.contains$default(String.valueOf(localizedMessage4 == null ? throwable : localizedMessage4), "timeout", false, 2, (Object) null)) {
                str = "UNKNOWN_ERROR";
            }
        }
        return new OneIDError(str, throwable.getLocalizedMessage(), throwable);
    }

    static /* synthetic */ OneIDError buildErrorFromResponseFailure$default(OneIDSession oneIDSession, TrackerEventKey trackerEventKey, Response response, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        return oneIDSession.buildErrorFromResponseFailure(trackerEventKey, response, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OneIDError buildErrorFromResponseFailure(TrackerEventKey trackerEventKey, Response<?> response, String loggerMessage) {
        Tracker.DefaultImpls.finishEvent$default(getTracker$OneID_release(), trackerEventKey, false, OneIDTrackerEvent.ERROR_CODE_UNEXPECTED_RESPONSE, OneIDTrackerEvent.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, "httpstatus(" + response.code() + ")", false, 32, null);
        if (loggerMessage != null) {
            Logger logger$OneID_release = getLogger$OneID_release();
            String str = TAG;
            Intrinsics.checkNotNullExpressionValue(str, "TAG");
            Logger.DefaultImpls.w$default(logger$OneID_release, str, loggerMessage, null, 4, null);
        }
        return new OneIDError(String.valueOf(response.code()), response.message(), new Exception(String.valueOf(response.errorBody())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OneIDError buildErrorInvalidJson(TrackerEventKey trackerEventKey, Response<?> response) {
        Tracker.DefaultImpls.finishEvent$default(getTracker$OneID_release(), trackerEventKey, true, "INVALID_JSON", OneIDTrackerEvent.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, null, false, 48, null);
        Logger logger$OneID_release = getLogger$OneID_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Logger.DefaultImpls.w$default(logger$OneID_release, str, "recovery data returned from GC caused an unexpected error", null, 4, null);
        return new OneIDError("UNKNOWN_ERROR", "Guest returned from GC caused an unexpected error", new Exception(response.toString()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OneIDError buildErrorFromResponse(TrackerEventKey trackerEventKey, GCResponseError errorBody) {
        String keyErrorCode = errorBody.getKeyErrorCode();
        Tracker.DefaultImpls.finishEvent$default(getTracker$OneID_release(), trackerEventKey, false, keyErrorCode, errorBody.getKeyCategory(), null, false, 48, null);
        return new OneIDError(keyErrorCode, errorBody.getKeyErrorMessage(), new Exception(errorBody.toString()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OneIDError handleGuestError(GCResponseError errorBody, TrackerEventKey trackerEventKey, OneIDCallback<GuestCallbackData> callback) {
        if (errorBody != null) {
            String keyErrorCode = errorBody.getKeyErrorCode();
            String keyCategory = errorBody.getKeyCategory();
            if (Intrinsics.areEqual(keyCategory, OneIDTrackerEvent.ERROR_CATEGORY_PPU_ACTIONABLE_INPUT)) {
                return new OneIDError(keyErrorCode, keyCategory, new Exception(errorBody.toString()));
            }
            callback.onFailure(new GuestCallbackData(false, buildErrorFromResponse(trackerEventKey, errorBody), null, null, null, null, 60, null));
        }
        return null;
    }
}
