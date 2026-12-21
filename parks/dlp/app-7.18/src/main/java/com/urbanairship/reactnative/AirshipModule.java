package com.urbanairship.reactnative;

import android.annotation.SuppressLint;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.modules.core.RCTNativeAppEventEmitter;
import com.urbanairship.actions.ActionResult;
import com.urbanairship.android.framework.proxy.Event;
import com.urbanairship.android.framework.proxy.EventType;
import com.urbanairship.android.framework.proxy.ProxyLogger;
import com.urbanairship.android.framework.proxy.events.EventEmitter;
import com.urbanairship.android.framework.proxy.proxies.ActionProxy;
import com.urbanairship.android.framework.proxy.proxies.AirshipProxy;
import com.urbanairship.android.framework.proxy.proxies.AnalyticsProxy;
import com.urbanairship.android.framework.proxy.proxies.ChannelProxy;
import com.urbanairship.android.framework.proxy.proxies.ContactProxy;
import com.urbanairship.android.framework.proxy.proxies.EnableUserNotificationsArgs;
import com.urbanairship.android.framework.proxy.proxies.FeatureFlagManagerProxy;
import com.urbanairship.android.framework.proxy.proxies.FeatureFlagProxy;
import com.urbanairship.android.framework.proxy.proxies.LiveUpdateRequest;
import com.urbanairship.android.framework.proxy.proxies.LiveUpdatesManagerProxy;
import com.urbanairship.android.framework.proxy.proxies.MessageCenterProxy;
import com.urbanairship.android.framework.proxy.proxies.PreferenceCenterProxy;
import com.urbanairship.android.framework.proxy.proxies.PrivacyManagerProxy;
import com.urbanairship.android.framework.proxy.proxies.PushProxy;
import com.urbanairship.android.framework.proxy.proxies.SuspendingPredicate;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonValue;
import expo.modules.interfaces.permissions.PermissionsResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000i\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\bo\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0014\u0018\u0000 \u009f\u00012\u00020\u0001:\u0002\u009f\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0017J\b\u0010\u0018\u001a\u00020\u0017H\u0016J\u001a\u0010\u0019\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0010\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0012\u0010\u001f\u001a\u00020\u00172\b\u0010 \u001a\u0004\u0018\u00010\tH\u0017J\"\u0010!\u001a\u00020\u00172\b\u0010 \u001a\u0004\u0018\u00010\t2\u0006\u0010\"\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0012\u0010#\u001a\u00020\u00172\b\u0010$\u001a\u0004\u0018\u00010\tH\u0017J\u0010\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020'H\u0017J\u0010\u0010(\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u001a\u0010)\u001a\u00020\u00172\b\u0010*\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u001a\u0010+\u001a\u00020\u00172\b\u0010*\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u001a\u0010,\u001a\u00020\u00172\b\u0010-\u001a\u0004\u0018\u00010.2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0010\u0010/\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0010\u00100\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0010\u00101\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0010\u00102\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u001a\u00103\u001a\u00020\u00172\b\u0010-\u001a\u0004\u0018\u00010.2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u001a\u00104\u001a\u00020\u00172\b\u0010-\u001a\u0004\u0018\u00010.2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u001a\u00105\u001a\u00020\u00172\b\u0010-\u001a\u0004\u0018\u00010.2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0018\u00106\u001a\u00020\u00172\u0006\u00107\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0010\u00108\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u001a\u00109\u001a\u00020\u00172\b\u0010:\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0010\u0010;\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0010\u0010<\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0010\u0010=\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\b\u0010>\u001a\u00020\u0017H\u0017J\u0012\u0010?\u001a\u00020\u00172\b\u0010@\u001a\u0004\u0018\u00010\tH\u0017J\u001a\u0010A\u001a\u00020\u00172\b\u0010:\u001a\u0004\u0018\u00010.2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u001a\u0010B\u001a\u00020\u00172\b\u0010:\u001a\u0004\u0018\u00010.2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0018\u0010C\u001a\u00020\u00172\u0006\u00107\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0010\u0010D\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0018\u0010E\u001a\u00020\u00172\u0006\u0010F\u001a\u00020'2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0010\u0010G\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0010\u0010H\u001a\u00020\u00172\u0006\u00107\u001a\u00020\rH\u0017J\u001c\u0010I\u001a\u00020\u00172\b\u0010J\u001a\u0004\u0018\u00010\t2\b\u0010:\u001a\u0004\u0018\u00010.H\u0017J\u0010\u0010K\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0010\u0010L\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u001a\u0010M\u001a\u00020\u00172\b\u0010N\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0010\u0010O\u001a\u00020\u00172\u0006\u00107\u001a\u00020\rH\u0017J\u001a\u0010P\u001a\u00020\u00172\b\u0010J\u001a\u0004\u0018\u00010\t2\u0006\u0010Q\u001a\u00020\rH\u0017J\u0012\u0010R\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0017J\u001a\u0010S\u001a\u00020\u00172\b\u0010T\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0010\u0010U\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0010\u0010V\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0010\u0010W\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0010\u0010X\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u001a\u0010Y\u001a\u00020\u00172\b\u0010-\u001a\u0004\u0018\u00010.2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u001a\u0010Z\u001a\u00020\u00172\b\u0010-\u001a\u0004\u0018\u00010.2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u001a\u0010[\u001a\u00020\u00172\b\u0010-\u001a\u0004\u0018\u00010.2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u001a\u0010\\\u001a\u00020\u00172\b\u0010]\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J$\u0010^\u001a\u00020\u00172\b\u0010_\u001a\u0004\u0018\u00010\t2\b\u0010@\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u001a\u0010`\u001a\u00020\u00172\b\u0010a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0010\u0010b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0018\u0010c\u001a\u00020\u00172\u0006\u0010d\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u001a\u0010e\u001a\u00020\u00172\b\u0010f\u001a\u0004\u0018\u00010.2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0010\u0010g\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u001a\u0010h\u001a\u00020\u00172\b\u0010f\u001a\u0004\u0018\u00010.2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u001a\u0010i\u001a\u00020\u00172\b\u0010f\u001a\u0004\u0018\u00010.2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u001a\u0010j\u001a\u00020\u00172\b\u0010f\u001a\u0004\u0018\u00010.2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0018\u0010k\u001a\u00020\u00172\u0006\u0010l\u001a\u00020'2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0010\u0010m\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0018\u0010n\u001a\u00020\u00172\u0006\u0010o\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0010\u0010p\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\b\u0010q\u001a\u00020\u0017H\u0017J\u0010\u0010r\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0010\u0010s\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u001a\u0010t\u001a\u00020\u00172\b\u0010u\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0010\u0010v\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u001a\u0010w\u001a\u00020\u00172\b\u0010u\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u001a\u0010x\u001a\u00020\u00172\b\u0010u\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0010\u0010y\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0010\u0010z\u001a\u00020\u00172\u0006\u00107\u001a\u00020\rH\u0017J\u001a\u0010{\u001a\u00020\u00172\b\u0010u\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u001a\u0010|\u001a\u00020\u00172\b\u0010u\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u001a\u0010}\u001a\u00020\u00172\b\u0010~\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u001a\u0010\u007f\u001a\u00020\u00172\b\u0010~\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u001c\u0010\u0080\u0001\u001a\u00020\u00172\b\u0010~\u001a\u0004\u0018\u00010\t2\u0007\u0010\u0081\u0001\u001a\u00020\rH\u0017J\u001c\u0010\u0082\u0001\u001a\u00020\u00172\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0011\u0010\u0084\u0001\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0011\u0010\u0085\u0001\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J#\u0010\u0086\u0001\u001a\u00020\u00172\u0007\u0010\u0087\u0001\u001a\u00020\t2\u0007\u0010\u0088\u0001\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u001a\u0010\u0089\u0001\u001a\u00020\u00172\u0007\u0010\u008a\u0001\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u001a\u0010\u008b\u0001\u001a\u00020\u00172\u0007\u0010\u0087\u0001\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J#\u0010\u008c\u0001\u001a\u00020\u00172\u0007\u0010\u008a\u0001\u001a\u00020\u001b2\u0007\u0010\u008d\u0001\u001a\u00020'2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u001a\u0010\u008e\u0001\u001a\u00020\u00172\u0007\u0010\u0087\u0001\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0011\u0010\u008f\u0001\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u001c\u0010\u0090\u0001\u001a\u00020\u00172\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u001c\u0010\u0092\u0001\u001a\u00020\u00172\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u001c\u0010\u0093\u0001\u001a\u00020\u00172\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u001c\u0010\u0094\u0001\u001a\u00020\u00172\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0011\u0010\u0095\u0001\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u001c\u0010\u0096\u0001\u001a\u00020\u00172\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u001c\u0010\u0097\u0001\u001a\u00020\u00172\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u001c\u0010\u0098\u0001\u001a\u00020\u00172\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u001c\u0010\u0099\u0001\u001a\u00020\u00172\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\u0011\u0010\u009a\u0001\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0017J\t\u0010\u009b\u0001\u001a\u00020\u0017H\u0002J\u0013\u0010\u009c\u0001\u001a\u00020\u00172\b\u0010\u009d\u0001\u001a\u00030\u009e\u0001H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015¨\u0006 \u0001"}, d2 = {"Lcom/urbanairship/reactnative/AirshipModule;", "Lcom/urbanairship/reactnative/AirshipSpec;", "context", "Lcom/facebook/react/bridge/ReactApplicationContext;", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "getContext", "()Lcom/facebook/react/bridge/ReactApplicationContext;", "getName", "", "proxy", "Lcom/urbanairship/android/framework/proxy/proxies/AirshipProxy;", "isOverrideForegroundDisplayEnabled", "", "foregroundDisplayRequestMap", "", "Lkotlinx/coroutines/CompletableDeferred;", PermissionsResponse.SCOPE_KEY, "Lkotlinx/coroutines/CoroutineScope;", "foregroundDisplayPredicate", "com/urbanairship/reactnative/AirshipModule$foregroundDisplayPredicate$1", "Lcom/urbanairship/reactnative/AirshipModule$foregroundDisplayPredicate$1;", "initialize", "", "invalidate", "takeOff", "config", "Lcom/facebook/react/bridge/ReadableMap;", "promise", "Lcom/facebook/react/bridge/Promise;", "isFlying", "airshipListenerAdded", "eventName", "takePendingEvents", "isHeadlessJS", "addListener", "eventType", "removeListeners", "count", "", "channelEnableChannelCreation", "channelAddTag", "tag", "channelRemoveTag", "channelEditTags", "operations", "Lcom/facebook/react/bridge/ReadableArray;", "channelGetTags", "channelGetChannelId", "channelWaitForChannelId", "channelGetSubscriptionLists", "channelEditTagGroups", "channelEditAttributes", "channelEditSubscriptionLists", "pushSetUserNotificationsEnabled", "enabled", "pushIsUserNotificationsEnabled", "pushEnableUserNotifications", "options", "pushGetNotificationStatus", "pushGetRegistrationToken", "pushGetActiveNotifications", "pushClearNotifications", "pushClearNotification", "identifier", "pushIosSetForegroundPresentationOptions", "pushIosSetNotificationOptions", "pushIosSetAutobadgeEnabled", "pushIosIsAutobadgeEnabled", "pushIosSetBadgeNumber", "badgeNumber", "pushIosGetBadgeNumber", "pushIosIsOverridePresentationOptionsEnabled", "pushIosOverridePresentationOptions", "requestId", "pushIosGetAuthorizedNotificationSettings", "pushIosGetAuthorizedNotificationStatus", "pushAndroidIsNotificationChannelEnabled", "channel", "pushAndroidIsOverrideForegroundDisplayEnabled", "pushAndroidOverrideForegroundDisplay", "shouldDisplay", "pushAndroidSetNotificationConfig", "contactIdentify", "namedUser", "contactReset", "contactNotifyRemoteLogin", "contactGetNamedUserId", "contactGetSubscriptionLists", "contactEditTagGroups", "contactEditAttributes", "contactEditSubscriptionLists", "analyticsTrackScreen", "screen", "analyticsAssociateIdentifier", "key", "addCustomEvent", "event", "analyticsGetSessionId", "actionRun", "action", "privacyManagerSetEnabledFeatures", "features", "privacyManagerGetEnabledFeatures", "privacyManagerEnableFeature", "privacyManagerDisableFeature", "privacyManagerIsFeatureEnabled", "inAppSetDisplayInterval", "milliseconds", "inAppGetDisplayInterval", "inAppSetPaused", "paused", "inAppIsPaused", "inAppResendPendingEmbeddedEvent", "messageCenterGetUnreadCount", "messageCenterDismiss", "messageCenterDisplay", "messageId", "messageCenterGetMessages", "messageCenterDeleteMessage", "messageCenterMarkMessageRead", "messageCenterRefresh", "messageCenterSetAutoLaunchDefaultMessageCenter", "messageCenterShowMessageCenter", "messageCenterShowMessageView", "preferenceCenterDisplay", "preferenceCenterId", "preferenceCenterGetConfig", "preferenceCenterAutoLaunchDefaultPreferenceCenter", "autoLaunch", "localeSetLocaleOverride", "localeIdentifier", "localeGetLocale", "localeClearLocaleOverride", "featureFlagManagerFlag", "flagName", "useResultCache", "featureFlagManagerTrackInteraction", "flag", "featureFlagManagerResultCacheGetFlag", "featureFlagManagerResultCacheSetFlag", "ttl", "featureFlagManagerResultCacheRemoveFlag", "liveActivityListAll", "liveActivityList", "request", "liveActivityStart", "liveActivityUpdate", "liveActivityEnd", "liveUpdateListAll", "liveUpdateList", "liveUpdateStart", "liveUpdateUpdate", "liveUpdateEnd", "liveUpdateClearAll", "notifyPending", "notifyForegroundDisplayRequest", "body", "Lcom/urbanairship/json/JsonMap;", "Companion", "ua_react-native-airship_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAirshipModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AirshipModule.kt\ncom/urbanairship/reactnative/AirshipModule\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,889:1\n1755#2,3:890\n1755#2,3:893\n1863#2,2:896\n*S KotlinDebug\n*F\n+ 1 AirshipModule.kt\ncom/urbanairship/reactnative/AirshipModule\n*L\n128#1:890,3\n132#1:893,3\n382#1:896,2\n*E\n"})
public final class AirshipModule extends AirshipSpec {

    @NotNull
    public static final String NAME = "RNAirship";

    @NotNull
    private final ReactApplicationContext context;

    @NotNull
    private final AirshipModule$foregroundDisplayPredicate$1 foregroundDisplayPredicate;

    @NotNull
    private final Map<String, CompletableDeferred<Boolean>> foregroundDisplayRequestMap;
    private boolean isOverrideForegroundDisplayEnabled;

    @NotNull
    private final AirshipProxy proxy;

    @NotNull
    private final CoroutineScope scope;

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void addListener(@Nullable String eventType) {
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void pushIosGetAuthorizedNotificationSettings(@NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void pushIosGetAuthorizedNotificationStatus(@NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void pushIosIsOverridePresentationOptionsEnabled(boolean enabled) {
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void pushIosOverridePresentationOptions(@Nullable String requestId, @Nullable ReadableArray options) {
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void removeListeners(double count) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v6, types: [com.urbanairship.reactnative.AirshipModule$foregroundDisplayPredicate$1] */
    public AirshipModule(@NotNull ReactApplicationContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.proxy = AirshipProxy.Companion.shared(context);
        this.foregroundDisplayRequestMap = new LinkedHashMap();
        this.scope = CoroutineScopeKt.plus(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
        this.foregroundDisplayPredicate = new SuspendingPredicate<Map<String, ? extends Object>>() { // from class: com.urbanairship.reactnative.AirshipModule$foregroundDisplayPredicate$1
            public /* bridge */ /* synthetic */ Object apply(Object obj, Continuation continuation) {
                return apply((Map<String, ? extends Object>) obj, (Continuation<? super Boolean>) continuation);
            }

            public Object apply(Map<String, ? extends Object> map, Continuation<? super Boolean> continuation) {
                CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default((Job) null, 1, (Object) null);
                Map map2 = this.this$0.foregroundDisplayRequestMap;
                AirshipModule airshipModule = this.this$0;
                synchronized (map2) {
                    if (airshipModule.isOverrideForegroundDisplayEnabled && airshipModule.getContext().hasActiveReactInstance()) {
                        String string = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        airshipModule.foregroundDisplayRequestMap.put(string, completableDeferredCompletableDeferred$default);
                        JsonMap jsonMapBuild = JsonMap.newBuilder().putOpt("pushPayload", map).put("requestId", string).build();
                        Intrinsics.checkNotNullExpressionValue(jsonMapBuild, "build(...)");
                        airshipModule.notifyForegroundDisplayRequest(jsonMapBuild);
                        Unit unit = Unit.INSTANCE;
                        return completableDeferredCompletableDeferred$default.await(continuation);
                    }
                    return Boxing.boxBoolean(true);
                }
            }
        };
    }

    @NotNull
    public final ReactApplicationContext getContext() {
        return this.context;
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @NotNull
    public String getName() {
        return "RNAirship";
    }

    @SuppressLint({"RestrictedApi"})
    public void initialize() {
        super/*com.facebook.react.bridge.BaseJavaModule*/.initialize();
        if (!ManifestUtils.INSTANCE.isHeadlessJSTaskEnabledOnStart(this.context)) {
            BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new C08651(null), 3, (Object) null);
        }
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(null), 3, (Object) null);
        this.context.addLifecycleEventListener(new LifecycleEventListener() { // from class: com.urbanairship.reactnative.AirshipModule.initialize.3
            public void onHostDestroy() {
            }

            public void onHostPause() {
            }

            public void onHostResume() {
                EventType[] eventTypeArrValues = EventType.values();
                ArrayList arrayList = new ArrayList();
                for (EventType eventType : eventTypeArrValues) {
                    if (!AirshipModuleKt.isForeground(eventType)) {
                        arrayList.add(eventType);
                    }
                }
                if (EventEmitter.Companion.shared().hasEvents(arrayList)) {
                    AirshipHeadlessEventService.INSTANCE.startService(AirshipModule.this.getContext());
                }
            }
        });
        this.proxy.getPush().setForegroundNotificationDisplayPredicate(this.foregroundDisplayPredicate);
        ProxyLogger.debug("AirshipModule initialized", new Object[0]);
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$initialize$1, reason: invalid class name and case insensitive filesystem */
    static final class C08651 extends SuspendLambda implements Function2 {
        int label;

        C08651(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AirshipModule.this.new C08651(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C08651) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final SharedFlow pendingEventListener = EventEmitter.Companion.shared().getPendingEventListener();
                Flow<Event> flow = new Flow<Event>() { // from class: com.urbanairship.reactnative.AirshipModule$initialize$1$invokeSuspend$$inlined$filter$1

                    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$initialize$1$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2"}, k = 3, mv = {2, 0, 0}, xi = 48)
                    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 AirshipModule.kt\ncom/urbanairship/reactnative/AirshipModule$initialize$1\n*L\n1#1,218:1\n18#2:219\n19#2:221\n65#3:220\n*E\n"})
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        final /* synthetic */ FlowCollector $this_unsafeFlow;

                        /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$initialize$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                        @DebugMetadata(c = "com.urbanairship.reactnative.AirshipModule$initialize$1$invokeSuspend$$inlined$filter$1$2", f = "AirshipModule.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            @Nullable
                            public final Object invokeSuspend(@NotNull Object obj) {
                                this.result = obj;
                                this.label |= IntCompanionObject.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector) {
                            this.$this_unsafeFlow = flowCollector;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        @Nullable
                        public final Object emit(Object obj, @NotNull Continuation continuation) {
                            AnonymousClass1 anonymousClass1;
                            if (continuation instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) continuation;
                                int i = anonymousClass1.label;
                                if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                                    anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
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
                                FlowCollector flowCollector = this.$this_unsafeFlow;
                                if (!AirshipModuleKt.isForeground(((Event) obj).getType())) {
                                    anonymousClass1.label = 1;
                                    if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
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

                    @Nullable
                    public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
                        Object objCollect = pendingEventListener.collect(new AnonymousClass2(flowCollector), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                };
                final AirshipModule airshipModule = AirshipModule.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.urbanairship.reactnative.AirshipModule.initialize.1.2
                    public final Object emit(Event event, Continuation continuation) {
                        AirshipHeadlessEventService.INSTANCE.startService(airshipModule.getContext());
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flow.collect(flowCollector, this) == coroutine_suspended) {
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
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$initialize$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AirshipModule.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final SharedFlow pendingEventListener = EventEmitter.Companion.shared().getPendingEventListener();
                Flow<Event> flow = new Flow<Event>() { // from class: com.urbanairship.reactnative.AirshipModule$initialize$2$invokeSuspend$$inlined$filter$1

                    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$initialize$2$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2"}, k = 3, mv = {2, 0, 0}, xi = 48)
                    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 AirshipModule.kt\ncom/urbanairship/reactnative/AirshipModule$initialize$2\n*L\n1#1,218:1\n18#2:219\n19#2:221\n76#3:220\n*E\n"})
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        final /* synthetic */ FlowCollector $this_unsafeFlow;

                        /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$initialize$2$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                        @DebugMetadata(c = "com.urbanairship.reactnative.AirshipModule$initialize$2$invokeSuspend$$inlined$filter$1$2", f = "AirshipModule.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            @Nullable
                            public final Object invokeSuspend(@NotNull Object obj) {
                                this.result = obj;
                                this.label |= IntCompanionObject.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector) {
                            this.$this_unsafeFlow = flowCollector;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        @Nullable
                        public final Object emit(Object obj, @NotNull Continuation continuation) {
                            AnonymousClass1 anonymousClass1;
                            if (continuation instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) continuation;
                                int i = anonymousClass1.label;
                                if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                                    anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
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
                                FlowCollector flowCollector = this.$this_unsafeFlow;
                                if (AirshipModuleKt.isForeground(((Event) obj).getType())) {
                                    anonymousClass1.label = 1;
                                    if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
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

                    @Nullable
                    public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
                        Object objCollect = pendingEventListener.collect(new AnonymousClass2(flowCollector), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                };
                final AirshipModule airshipModule = AirshipModule.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.urbanairship.reactnative.AirshipModule.initialize.2.2
                    public final Object emit(Event event, Continuation continuation) {
                        airshipModule.notifyPending();
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flow.collect(flowCollector, this) == coroutine_suspended) {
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
    }

    public void invalidate() {
        super/*com.facebook.react.bridge.BaseJavaModule*/.invalidate();
        CoroutineScopeKt.cancel$default(this.scope, (CancellationException) null, 1, (Object) null);
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$takeOff$1, reason: invalid class name and case insensitive filesystem */
    static final class C09101 extends SuspendLambda implements Function1 {
        final /* synthetic */ ReadableMap $config;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09101(ReadableMap readableMap, Continuation continuation) {
            super(1, continuation);
            this.$config = readableMap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C09101(this.$config, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C09101) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AirshipProxy airshipProxy = AirshipModule.this.proxy;
                ReadableMap readableMap = this.$config;
                if (readableMap == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                JsonValue jsonValue = Utils.convertMap(readableMap).toJsonValue();
                Intrinsics.checkNotNullExpressionValue(jsonValue, "toJsonValue(...)");
                return Boxing.boxBoolean(airshipProxy.takeOff(jsonValue));
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void takeOff(@Nullable ReadableMap config, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C09101(config, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$isFlying$1, reason: invalid class name and case insensitive filesystem */
    static final class C08661 extends SuspendLambda implements Function1 {
        int label;

        C08661(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08661(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08661) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(AirshipModule.this.proxy.isFlying());
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void isFlying(@NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08661(null));
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void airshipListenerAdded(@Nullable String eventName) {
        if (eventName == null) {
            return;
        }
        List<EventType> eventTypes = Utils.INSTANCE.parseEventTypes(eventName);
        if (eventTypes.isEmpty()) {
            return;
        }
        if (!eventTypes.isEmpty()) {
            Iterator<T> it = eventTypes.iterator();
            while (it.hasNext()) {
                if (AirshipModuleKt.isForeground((EventType) it.next())) {
                    notifyPending();
                    break;
                }
            }
        }
        if (eventTypes.isEmpty()) {
            return;
        }
        Iterator<T> it2 = eventTypes.iterator();
        while (it2.hasNext()) {
            if (!AirshipModuleKt.isForeground((EventType) it2.next())) {
                AirshipHeadlessEventService.INSTANCE.startService(this.context);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$takePendingEvents$1, reason: invalid class name and case insensitive filesystem */
    static final class C09111 extends SuspendLambda implements Function1 {
        final /* synthetic */ String $eventName;
        final /* synthetic */ boolean $isHeadlessJS;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09111(String str, boolean z, Continuation continuation) {
            super(1, continuation);
            this.$eventName = str;
            this.$isHeadlessJS = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new C09111(this.$eventName, this.$isHeadlessJS, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C09111) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Utils utils = Utils.INSTANCE;
            String str = this.$eventName;
            if (str == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            List<EventType> eventTypes = utils.parseEventTypes(str);
            boolean z = this.$isHeadlessJS;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = eventTypes.iterator();
            while (true) {
                boolean zIsForeground = false;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                EventType eventType = (EventType) next;
                if (z) {
                    if (!AirshipModuleKt.isForeground(eventType)) {
                        zIsForeground = true;
                    }
                } else {
                    zIsForeground = AirshipModuleKt.isForeground(eventType);
                }
                if (zIsForeground) {
                    arrayList.add(next);
                }
            }
            List listTakePending = EventEmitter.Companion.shared().takePending(arrayList);
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTakePending, 10));
            Iterator it2 = listTakePending.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((Event) it2.next()).getBody());
            }
            JsonValue jsonValueWrapOpt = JsonValue.wrapOpt(arrayList2);
            Intrinsics.checkNotNullExpressionValue(jsonValueWrapOpt, "wrapOpt(...)");
            ProxyLogger.verbose("Taking events: " + this.$eventName + ", isHeadlessJS: " + this.$isHeadlessJS + ", filteredTypes:" + arrayList + ", result: " + jsonValueWrapOpt, new Object[0]);
            return jsonValueWrapOpt;
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    @SuppressLint({"RestrictedApi"})
    public void takePendingEvents(@Nullable String eventName, boolean isHeadlessJS, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C09111(eventName, isHeadlessJS, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$channelEnableChannelCreation$1, reason: invalid class name and case insensitive filesystem */
    static final class C08421 extends SuspendLambda implements Function1 {
        int label;

        C08421(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08421(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08421) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AirshipModule.this.proxy.getChannel().enableChannelCreation();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void channelEnableChannelCreation(@NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08421(null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$channelAddTag$1, reason: invalid class name and case insensitive filesystem */
    static final class C08371 extends SuspendLambda implements Function1 {
        final /* synthetic */ String $tag;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08371(String str, Continuation continuation) {
            super(1, continuation);
            this.$tag = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08371(this.$tag, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08371) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ChannelProxy channel = AirshipModule.this.proxy.getChannel();
                String str = this.$tag;
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                channel.addTag(str);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void channelAddTag(@Nullable String tag, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08371(tag, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$channelRemoveTag$1, reason: invalid class name and case insensitive filesystem */
    static final class C08461 extends SuspendLambda implements Function1 {
        final /* synthetic */ String $tag;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08461(String str, Continuation continuation) {
            super(1, continuation);
            this.$tag = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08461(this.$tag, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08461) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ChannelProxy channel = AirshipModule.this.proxy.getChannel();
                String str = this.$tag;
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                channel.removeTag(str);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void channelRemoveTag(@Nullable String tag, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08461(tag, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$channelEditTags$1, reason: invalid class name and case insensitive filesystem */
    static final class C08411 extends SuspendLambda implements Function1 {
        final /* synthetic */ ReadableArray $operations;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08411(ReadableArray readableArray, Continuation continuation) {
            super(1, continuation);
            this.$operations = readableArray;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08411(this.$operations, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08411) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ChannelProxy channel = AirshipModule.this.proxy.getChannel();
                JsonValue jsonValue = Utils.INSTANCE.convertArray(this.$operations).toJsonValue();
                Intrinsics.checkNotNullExpressionValue(jsonValue, "toJsonValue(...)");
                channel.editTags(jsonValue);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void channelEditTags(@Nullable ReadableArray operations, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08411(operations, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$channelGetTags$1, reason: invalid class name and case insensitive filesystem */
    static final class C08451 extends SuspendLambda implements Function1 {
        int label;

        C08451(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08451(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08451) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return AirshipModule.this.proxy.getChannel().getTags();
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void channelGetTags(@NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08451(null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$channelGetChannelId$1, reason: invalid class name and case insensitive filesystem */
    static final class C08431 extends SuspendLambda implements Function1 {
        int label;

        C08431(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08431(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08431) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return AirshipModule.this.proxy.getChannel().getChannelId();
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void channelGetChannelId(@NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08431(null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$channelWaitForChannelId$1, reason: invalid class name and case insensitive filesystem */
    static final class C08471 extends SuspendLambda implements Function1 {
        int label;

        C08471(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08471(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08471) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ChannelProxy channel = AirshipModule.this.proxy.getChannel();
                this.label = 1;
                obj = channel.waitForChannelId(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void channelWaitForChannelId(@NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08471(null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$channelGetSubscriptionLists$1, reason: invalid class name and case insensitive filesystem */
    static final class C08441 extends SuspendLambda implements Function1 {
        int label;

        C08441(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08441(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08441) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ChannelProxy channel = AirshipModule.this.proxy.getChannel();
                this.label = 1;
                obj = channel.getSubscriptionLists(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void channelGetSubscriptionLists(@NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08441(null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$channelEditTagGroups$1, reason: invalid class name and case insensitive filesystem */
    static final class C08401 extends SuspendLambda implements Function1 {
        final /* synthetic */ ReadableArray $operations;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08401(ReadableArray readableArray, Continuation continuation) {
            super(1, continuation);
            this.$operations = readableArray;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08401(this.$operations, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08401) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ChannelProxy channel = AirshipModule.this.proxy.getChannel();
                JsonValue jsonValue = Utils.INSTANCE.convertArray(this.$operations).toJsonValue();
                Intrinsics.checkNotNullExpressionValue(jsonValue, "toJsonValue(...)");
                channel.editTagGroups(jsonValue);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void channelEditTagGroups(@Nullable ReadableArray operations, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08401(operations, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$channelEditAttributes$1, reason: invalid class name and case insensitive filesystem */
    static final class C08381 extends SuspendLambda implements Function1 {
        final /* synthetic */ ReadableArray $operations;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08381(ReadableArray readableArray, Continuation continuation) {
            super(1, continuation);
            this.$operations = readableArray;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08381(this.$operations, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08381) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ChannelProxy channel = AirshipModule.this.proxy.getChannel();
                JsonValue jsonValue = Utils.INSTANCE.convertArray(this.$operations).toJsonValue();
                Intrinsics.checkNotNullExpressionValue(jsonValue, "toJsonValue(...)");
                channel.editAttributes(jsonValue);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void channelEditAttributes(@Nullable ReadableArray operations, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08381(operations, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$channelEditSubscriptionLists$1, reason: invalid class name and case insensitive filesystem */
    static final class C08391 extends SuspendLambda implements Function1 {
        final /* synthetic */ ReadableArray $operations;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08391(ReadableArray readableArray, Continuation continuation) {
            super(1, continuation);
            this.$operations = readableArray;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08391(this.$operations, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08391) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ChannelProxy channel = AirshipModule.this.proxy.getChannel();
                JsonValue jsonValue = Utils.INSTANCE.convertArray(this.$operations).toJsonValue();
                Intrinsics.checkNotNullExpressionValue(jsonValue, "toJsonValue(...)");
                channel.editSubscriptionLists(jsonValue);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void channelEditSubscriptionLists(@Nullable ReadableArray operations, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08391(operations, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$pushSetUserNotificationsEnabled$1, reason: invalid class name and case insensitive filesystem */
    static final class C09091 extends SuspendLambda implements Function1 {
        final /* synthetic */ boolean $enabled;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09091(boolean z, Continuation continuation) {
            super(1, continuation);
            this.$enabled = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C09091(this.$enabled, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C09091) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AirshipModule.this.proxy.getPush().setUserNotificationsEnabled(this.$enabled);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void pushSetUserNotificationsEnabled(boolean enabled, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C09091(enabled, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$pushIsUserNotificationsEnabled$1, reason: invalid class name and case insensitive filesystem */
    static final class C09081 extends SuspendLambda implements Function1 {
        int label;

        C09081(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C09081(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C09081) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(AirshipModule.this.proxy.getPush().isUserNotificationsEnabled());
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void pushIsUserNotificationsEnabled(@NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C09081(null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$pushEnableUserNotifications$1, reason: invalid class name and case insensitive filesystem */
    static final class C08981 extends SuspendLambda implements Function1 {
        final /* synthetic */ ReadableMap $options;
        int label;
        final /* synthetic */ AirshipModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08981(ReadableMap readableMap, AirshipModule airshipModule, Continuation continuation) {
            super(1, continuation);
            this.$options = readableMap;
            this.this$0 = airshipModule;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new C08981(this.$options, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08981) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            EnableUserNotificationsArgs enableUserNotificationsArgsFromJson;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ReadableMap readableMap = this.$options;
                if (readableMap != null) {
                    EnableUserNotificationsArgs.Companion companion = EnableUserNotificationsArgs.Companion;
                    JsonValue jsonValue = Utils.convertMap(readableMap).toJsonValue();
                    Intrinsics.checkNotNullExpressionValue(jsonValue, "toJsonValue(...)");
                    enableUserNotificationsArgsFromJson = companion.fromJson(jsonValue);
                } else {
                    enableUserNotificationsArgsFromJson = null;
                }
                PushProxy push = this.this$0.proxy.getPush();
                this.label = 1;
                obj = push.enableUserPushNotifications(enableUserNotificationsArgsFromJson, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void pushEnableUserNotifications(@Nullable ReadableMap options, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08981(options, this, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$pushGetNotificationStatus$1, reason: invalid class name and case insensitive filesystem */
    static final class C09001 extends SuspendLambda implements Function1 {
        int label;

        C09001(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C09001(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C09001) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PushProxy push = AirshipModule.this.proxy.getPush();
                this.label = 1;
                obj = push.getNotificationStatus(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void pushGetNotificationStatus(@NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C09001(null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$pushGetRegistrationToken$1, reason: invalid class name and case insensitive filesystem */
    static final class C09011 extends SuspendLambda implements Function1 {
        int label;

        C09011(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C09011(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C09011) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return AirshipModule.this.proxy.getPush().getRegistrationToken();
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void pushGetRegistrationToken(@NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C09011(null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$pushGetActiveNotifications$1, reason: invalid class name and case insensitive filesystem */
    static final class C08991 extends SuspendLambda implements Function1 {
        int label;

        C08991(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08991(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08991) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return AirshipModule.this.proxy.getPush().getActiveNotifications();
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void pushGetActiveNotifications(@NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08991(null));
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void pushClearNotifications() {
        this.proxy.getPush().clearNotifications();
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void pushClearNotification(@Nullable String identifier) {
        if (identifier != null) {
            this.proxy.getPush().clearNotification(identifier);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$pushIosSetForegroundPresentationOptions$1, reason: invalid class name and case insensitive filesystem */
    static final class C09061 extends SuspendLambda implements Function1 {
        int label;

        C09061(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new C09061(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C09061) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new IllegalStateException("Not supported on Android");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void pushIosSetForegroundPresentationOptions(@Nullable ReadableArray options, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C09061(null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$pushIosSetNotificationOptions$1, reason: invalid class name and case insensitive filesystem */
    static final class C09071 extends SuspendLambda implements Function1 {
        int label;

        C09071(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new C09071(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C09071) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new IllegalStateException("Not supported on Android");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void pushIosSetNotificationOptions(@Nullable ReadableArray options, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C09071(null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$pushIosSetAutobadgeEnabled$1, reason: invalid class name and case insensitive filesystem */
    static final class C09041 extends SuspendLambda implements Function1 {
        int label;

        C09041(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new C09041(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C09041) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new IllegalStateException("Not supported on Android");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void pushIosSetAutobadgeEnabled(boolean enabled, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C09041(null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$pushIosIsAutobadgeEnabled$1, reason: invalid class name and case insensitive filesystem */
    static final class C09031 extends SuspendLambda implements Function1 {
        int label;

        C09031(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new C09031(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C09031) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new IllegalStateException("Not supported on Android");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void pushIosIsAutobadgeEnabled(@NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C09031(null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$pushIosSetBadgeNumber$1, reason: invalid class name and case insensitive filesystem */
    static final class C09051 extends SuspendLambda implements Function1 {
        int label;

        C09051(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new C09051(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C09051) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new IllegalStateException("Not supported on Android");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void pushIosSetBadgeNumber(double badgeNumber, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C09051(null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$pushIosGetBadgeNumber$1, reason: invalid class name and case insensitive filesystem */
    static final class C09021 extends SuspendLambda implements Function1 {
        int label;

        C09021(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new C09021(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C09021) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new IllegalStateException("Not supported on Android");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void pushIosGetBadgeNumber(@NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C09021(null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$pushAndroidIsNotificationChannelEnabled$1, reason: invalid class name and case insensitive filesystem */
    static final class C08971 extends SuspendLambda implements Function1 {
        final /* synthetic */ String $channel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08971(String str, Continuation continuation) {
            super(1, continuation);
            this.$channel = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08971(this.$channel, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08971) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                PushProxy push = AirshipModule.this.proxy.getPush();
                String str = this.$channel;
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                return Boxing.boxBoolean(push.isNotificationChannelEnabled(str));
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void pushAndroidIsNotificationChannelEnabled(@Nullable String channel, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08971(channel, null));
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void pushAndroidIsOverrideForegroundDisplayEnabled(boolean enabled) {
        synchronized (this.foregroundDisplayRequestMap) {
            try {
                this.isOverrideForegroundDisplayEnabled = enabled;
                if (!enabled) {
                    Iterator<T> it = this.foregroundDisplayRequestMap.values().iterator();
                    while (it.hasNext()) {
                        ((CompletableDeferred) it.next()).complete(Boolean.TRUE);
                    }
                    this.foregroundDisplayRequestMap.clear();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void pushAndroidOverrideForegroundDisplay(@Nullable String requestId, boolean shouldDisplay) {
        if (requestId == null) {
            return;
        }
        synchronized (this.foregroundDisplayRequestMap) {
            CompletableDeferred<Boolean> completableDeferredRemove = this.foregroundDisplayRequestMap.remove(requestId);
            if (completableDeferredRemove != null) {
                completableDeferredRemove.complete(Boolean.valueOf(shouldDisplay));
            }
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void pushAndroidSetNotificationConfig(@Nullable ReadableMap config) {
        PushProxy push = this.proxy.getPush();
        JsonValue jsonValue = Utils.convertMap(config).toJsonValue();
        Intrinsics.checkNotNullExpressionValue(jsonValue, "toJsonValue(...)");
        push.setNotificationConfig(jsonValue);
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$contactIdentify$1, reason: invalid class name and case insensitive filesystem */
    static final class C08531 extends SuspendLambda implements Function1 {
        final /* synthetic */ String $namedUser;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08531(String str, Continuation continuation) {
            super(1, continuation);
            this.$namedUser = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08531(this.$namedUser, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08531) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AirshipModule.this.proxy.getContact().identify(this.$namedUser);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void contactIdentify(@Nullable String namedUser, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08531(namedUser, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$contactReset$1, reason: invalid class name and case insensitive filesystem */
    static final class C08551 extends SuspendLambda implements Function1 {
        int label;

        C08551(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08551(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08551) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AirshipModule.this.proxy.getContact().reset();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void contactReset(@NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08551(null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$contactNotifyRemoteLogin$1, reason: invalid class name and case insensitive filesystem */
    static final class C08541 extends SuspendLambda implements Function1 {
        int label;

        C08541(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08541(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08541) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AirshipModule.this.proxy.getContact().notifyRemoteLogin();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void contactNotifyRemoteLogin(@NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08541(null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$contactGetNamedUserId$1, reason: invalid class name and case insensitive filesystem */
    static final class C08511 extends SuspendLambda implements Function1 {
        int label;

        C08511(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08511(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08511) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return AirshipModule.this.proxy.getContact().getNamedUserId();
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void contactGetNamedUserId(@NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08511(null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$contactGetSubscriptionLists$1, reason: invalid class name and case insensitive filesystem */
    static final class C08521 extends SuspendLambda implements Function1 {
        int label;

        C08521(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08521(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08521) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ContactProxy contact = AirshipModule.this.proxy.getContact();
                this.label = 1;
                obj = contact.getSubscriptionLists(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void contactGetSubscriptionLists(@NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08521(null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$contactEditTagGroups$1, reason: invalid class name and case insensitive filesystem */
    static final class C08501 extends SuspendLambda implements Function1 {
        final /* synthetic */ ReadableArray $operations;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08501(ReadableArray readableArray, Continuation continuation) {
            super(1, continuation);
            this.$operations = readableArray;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08501(this.$operations, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08501) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ContactProxy contact = AirshipModule.this.proxy.getContact();
                JsonValue jsonValue = Utils.INSTANCE.convertArray(this.$operations).toJsonValue();
                Intrinsics.checkNotNullExpressionValue(jsonValue, "toJsonValue(...)");
                contact.editTagGroups(jsonValue);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void contactEditTagGroups(@Nullable ReadableArray operations, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08501(operations, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$contactEditAttributes$1, reason: invalid class name and case insensitive filesystem */
    static final class C08481 extends SuspendLambda implements Function1 {
        final /* synthetic */ ReadableArray $operations;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08481(ReadableArray readableArray, Continuation continuation) {
            super(1, continuation);
            this.$operations = readableArray;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08481(this.$operations, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08481) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ContactProxy contact = AirshipModule.this.proxy.getContact();
                JsonValue jsonValue = Utils.INSTANCE.convertArray(this.$operations).toJsonValue();
                Intrinsics.checkNotNullExpressionValue(jsonValue, "toJsonValue(...)");
                contact.editAttributes(jsonValue);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void contactEditAttributes(@Nullable ReadableArray operations, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08481(operations, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$contactEditSubscriptionLists$1, reason: invalid class name and case insensitive filesystem */
    static final class C08491 extends SuspendLambda implements Function1 {
        final /* synthetic */ ReadableArray $operations;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08491(ReadableArray readableArray, Continuation continuation) {
            super(1, continuation);
            this.$operations = readableArray;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08491(this.$operations, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08491) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ContactProxy contact = AirshipModule.this.proxy.getContact();
                JsonValue jsonValue = Utils.INSTANCE.convertArray(this.$operations).toJsonValue();
                Intrinsics.checkNotNullExpressionValue(jsonValue, "toJsonValue(...)");
                contact.editSubscriptionLists(jsonValue);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void contactEditSubscriptionLists(@Nullable ReadableArray operations, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08491(operations, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$analyticsTrackScreen$1, reason: invalid class name and case insensitive filesystem */
    static final class C08361 extends SuspendLambda implements Function1 {
        final /* synthetic */ String $screen;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08361(String str, Continuation continuation) {
            super(1, continuation);
            this.$screen = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08361(this.$screen, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08361) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AirshipModule.this.proxy.getAnalytics().trackScreen(this.$screen);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void analyticsTrackScreen(@Nullable String screen, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08361(screen, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$analyticsAssociateIdentifier$1, reason: invalid class name and case insensitive filesystem */
    static final class C08341 extends SuspendLambda implements Function1 {
        final /* synthetic */ String $identifier;
        final /* synthetic */ String $key;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08341(String str, String str2, Continuation continuation) {
            super(1, continuation);
            this.$key = str;
            this.$identifier = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08341(this.$key, this.$identifier, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08341) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AnalyticsProxy analytics = AirshipModule.this.proxy.getAnalytics();
                String str = this.$key;
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                analytics.associateIdentifier(str, this.$identifier);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void analyticsAssociateIdentifier(@Nullable String key, @Nullable String identifier, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08341(key, identifier, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$addCustomEvent$1, reason: invalid class name and case insensitive filesystem */
    static final class C08331 extends SuspendLambda implements Function1 {
        final /* synthetic */ ReadableMap $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08331(ReadableMap readableMap, Continuation continuation) {
            super(1, continuation);
            this.$event = readableMap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08331(this.$event, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08331) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AnalyticsProxy analytics = AirshipModule.this.proxy.getAnalytics();
                JsonValue jsonValue = Utils.convertMap(this.$event).toJsonValue();
                Intrinsics.checkNotNullExpressionValue(jsonValue, "toJsonValue(...)");
                analytics.addEvent(jsonValue);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void addCustomEvent(@Nullable ReadableMap event, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08331(event, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$analyticsGetSessionId$1, reason: invalid class name and case insensitive filesystem */
    static final class C08351 extends SuspendLambda implements Function1 {
        int label;

        C08351(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08351(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08351) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return AirshipModule.this.proxy.getAnalytics().getSessionId();
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void analyticsGetSessionId(@NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08351(null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$actionRun$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function1 {
        final /* synthetic */ ReadableMap $action;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ReadableMap readableMap, Continuation continuation) {
            super(1, continuation);
            this.$action = readableMap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new AnonymousClass1(this.$action, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ActionProxy actions = AirshipModule.this.proxy.getActions();
                String string = this.$action.getString("name");
                if (string == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                JsonValue jsonValueConvertDynamic = Utils.convertDynamic(this.$action.getDynamic("value"));
                this.label = 1;
                obj = actions.runAction(string, jsonValueConvertDynamic, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ActionResult actionResult = (ActionResult) obj;
            if (actionResult.getStatus() == 1) {
                return actionResult.getValue();
            }
            throw new Exception("Action failed " + actionResult.getStatus());
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void actionRun(@NotNull ReadableMap action, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new AnonymousClass1(action, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$privacyManagerSetEnabledFeatures$1, reason: invalid class name and case insensitive filesystem */
    static final class C08961 extends SuspendLambda implements Function1 {
        final /* synthetic */ ReadableArray $features;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08961(ReadableArray readableArray, Continuation continuation) {
            super(1, continuation);
            this.$features = readableArray;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08961(this.$features, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08961) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                PrivacyManagerProxy privacyManager = AirshipModule.this.proxy.getPrivacyManager();
                Utils utils = Utils.INSTANCE;
                ReadableArray readableArray = this.$features;
                if (readableArray != null) {
                    privacyManager.setEnabledFeatures(utils.convertArray(readableArray));
                    return Unit.INSTANCE;
                }
                throw new IllegalArgumentException("Required value was null.");
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void privacyManagerSetEnabledFeatures(@Nullable ReadableArray features, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08961(features, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$privacyManagerGetEnabledFeatures$1, reason: invalid class name and case insensitive filesystem */
    static final class C08941 extends SuspendLambda implements Function1 {
        int label;

        C08941(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08941(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08941) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return AirshipModule.this.proxy.getPrivacyManager().getFeatureNames();
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void privacyManagerGetEnabledFeatures(@NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08941(null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$privacyManagerEnableFeature$1, reason: invalid class name and case insensitive filesystem */
    static final class C08931 extends SuspendLambda implements Function1 {
        final /* synthetic */ ReadableArray $features;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08931(ReadableArray readableArray, Continuation continuation) {
            super(1, continuation);
            this.$features = readableArray;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08931(this.$features, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08931) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                PrivacyManagerProxy privacyManager = AirshipModule.this.proxy.getPrivacyManager();
                Utils utils = Utils.INSTANCE;
                ReadableArray readableArray = this.$features;
                if (readableArray != null) {
                    privacyManager.enableFeatures(utils.convertArray(readableArray));
                    return Unit.INSTANCE;
                }
                throw new IllegalArgumentException("Required value was null.");
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void privacyManagerEnableFeature(@Nullable ReadableArray features, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08931(features, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$privacyManagerDisableFeature$1, reason: invalid class name and case insensitive filesystem */
    static final class C08921 extends SuspendLambda implements Function1 {
        final /* synthetic */ ReadableArray $features;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08921(ReadableArray readableArray, Continuation continuation) {
            super(1, continuation);
            this.$features = readableArray;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08921(this.$features, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08921) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                PrivacyManagerProxy privacyManager = AirshipModule.this.proxy.getPrivacyManager();
                Utils utils = Utils.INSTANCE;
                ReadableArray readableArray = this.$features;
                if (readableArray != null) {
                    privacyManager.disableFeatures(utils.convertArray(readableArray));
                    return Unit.INSTANCE;
                }
                throw new IllegalArgumentException("Required value was null.");
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void privacyManagerDisableFeature(@Nullable ReadableArray features, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08921(features, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$privacyManagerIsFeatureEnabled$1, reason: invalid class name and case insensitive filesystem */
    static final class C08951 extends SuspendLambda implements Function1 {
        final /* synthetic */ ReadableArray $features;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08951(ReadableArray readableArray, Continuation continuation) {
            super(1, continuation);
            this.$features = readableArray;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08951(this.$features, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08951) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                PrivacyManagerProxy privacyManager = AirshipModule.this.proxy.getPrivacyManager();
                Utils utils = Utils.INSTANCE;
                ReadableArray readableArray = this.$features;
                if (readableArray != null) {
                    return Boxing.boxBoolean(privacyManager.isFeatureEnabled(utils.convertArray(readableArray)));
                }
                throw new IllegalArgumentException("Required value was null.");
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void privacyManagerIsFeatureEnabled(@Nullable ReadableArray features, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08951(features, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$inAppSetDisplayInterval$1, reason: invalid class name and case insensitive filesystem */
    static final class C08631 extends SuspendLambda implements Function1 {
        final /* synthetic */ double $milliseconds;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08631(double d, Continuation continuation) {
            super(1, continuation);
            this.$milliseconds = d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08631(this.$milliseconds, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08631) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AirshipModule.this.proxy.getInApp().setDisplayInterval((long) this.$milliseconds);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void inAppSetDisplayInterval(double milliseconds, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08631(milliseconds, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$inAppGetDisplayInterval$1, reason: invalid class name and case insensitive filesystem */
    static final class C08611 extends SuspendLambda implements Function1 {
        int label;

        C08611(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08611(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08611) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxLong(AirshipModule.this.proxy.getInApp().getDisplayInterval());
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void inAppGetDisplayInterval(@NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08611(null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$inAppSetPaused$1, reason: invalid class name and case insensitive filesystem */
    static final class C08641 extends SuspendLambda implements Function1 {
        final /* synthetic */ boolean $paused;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08641(boolean z, Continuation continuation) {
            super(1, continuation);
            this.$paused = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08641(this.$paused, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08641) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AirshipModule.this.proxy.getInApp().setPaused(this.$paused);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void inAppSetPaused(boolean paused, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08641(paused, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$inAppIsPaused$1, reason: invalid class name and case insensitive filesystem */
    static final class C08621 extends SuspendLambda implements Function1 {
        int label;

        C08621(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08621(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08621) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(AirshipModule.this.proxy.getInApp().isPaused());
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void inAppIsPaused(@NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08621(null));
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void inAppResendPendingEmbeddedEvent() {
        this.proxy.getInApp().resendLastEmbeddedEvent();
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$messageCenterGetUnreadCount$1, reason: invalid class name and case insensitive filesystem */
    static final class C08851 extends SuspendLambda implements Function1 {
        int label;

        C08851(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08851(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08851) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MessageCenterProxy messageCenter = AirshipModule.this.proxy.getMessageCenter();
                this.label = 1;
                obj = messageCenter.getUnreadMessagesCount(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void messageCenterGetUnreadCount(@NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08851(null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$messageCenterDismiss$1, reason: invalid class name and case insensitive filesystem */
    static final class C08821 extends SuspendLambda implements Function1 {
        int label;

        C08821(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08821(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08821) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AirshipModule.this.proxy.getMessageCenter().dismiss();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void messageCenterDismiss(@NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08821(null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$messageCenterDisplay$1, reason: invalid class name and case insensitive filesystem */
    static final class C08831 extends SuspendLambda implements Function1 {
        final /* synthetic */ String $messageId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08831(String str, Continuation continuation) {
            super(1, continuation);
            this.$messageId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08831(this.$messageId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08831) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AirshipModule.this.proxy.getMessageCenter().display(this.$messageId);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void messageCenterDisplay(@Nullable String messageId, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08831(messageId, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$messageCenterGetMessages$1, reason: invalid class name and case insensitive filesystem */
    static final class C08841 extends SuspendLambda implements Function1 {
        int label;

        C08841(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08841(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08841) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MessageCenterProxy messageCenter = AirshipModule.this.proxy.getMessageCenter();
                this.label = 1;
                obj = messageCenter.getMessages(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void messageCenterGetMessages(@NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08841(null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$messageCenterDeleteMessage$1, reason: invalid class name and case insensitive filesystem */
    static final class C08811 extends SuspendLambda implements Function1 {
        final /* synthetic */ String $messageId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08811(String str, Continuation continuation) {
            super(1, continuation);
            this.$messageId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08811(this.$messageId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08811) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                MessageCenterProxy messageCenter = AirshipModule.this.proxy.getMessageCenter();
                String str = this.$messageId;
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                messageCenter.deleteMessage(str);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void messageCenterDeleteMessage(@Nullable String messageId, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08811(messageId, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$messageCenterMarkMessageRead$1, reason: invalid class name and case insensitive filesystem */
    static final class C08861 extends SuspendLambda implements Function1 {
        final /* synthetic */ String $messageId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08861(String str, Continuation continuation) {
            super(1, continuation);
            this.$messageId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08861(this.$messageId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08861) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                MessageCenterProxy messageCenter = AirshipModule.this.proxy.getMessageCenter();
                String str = this.$messageId;
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                messageCenter.markMessageRead(str);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void messageCenterMarkMessageRead(@Nullable String messageId, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08861(messageId, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$messageCenterRefresh$1, reason: invalid class name and case insensitive filesystem */
    static final class C08871 extends SuspendLambda implements Function1 {
        int label;

        C08871(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08871(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08871) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MessageCenterProxy messageCenter = AirshipModule.this.proxy.getMessageCenter();
                this.label = 1;
                obj = messageCenter.refreshInbox(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                throw new Exception("Failed to refresh");
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void messageCenterRefresh(@NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08871(null));
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void messageCenterSetAutoLaunchDefaultMessageCenter(boolean enabled) {
        this.proxy.getMessageCenter().setAutoLaunchDefaultMessageCenter(enabled);
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$messageCenterShowMessageCenter$1, reason: invalid class name and case insensitive filesystem */
    static final class C08881 extends SuspendLambda implements Function1 {
        final /* synthetic */ String $messageId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08881(String str, Continuation continuation) {
            super(1, continuation);
            this.$messageId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08881(this.$messageId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08881) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AirshipModule.this.proxy.getMessageCenter().showMessageCenter(this.$messageId);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void messageCenterShowMessageCenter(@Nullable String messageId, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08881(messageId, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$messageCenterShowMessageView$1, reason: invalid class name and case insensitive filesystem */
    static final class C08891 extends SuspendLambda implements Function1 {
        final /* synthetic */ String $messageId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08891(String str, Continuation continuation) {
            super(1, continuation);
            this.$messageId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08891(this.$messageId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08891) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                MessageCenterProxy messageCenter = AirshipModule.this.proxy.getMessageCenter();
                String str = this.$messageId;
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                messageCenter.showMessageView(str);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void messageCenterShowMessageView(@Nullable String messageId, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08891(messageId, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$preferenceCenterDisplay$1, reason: invalid class name and case insensitive filesystem */
    static final class C08901 extends SuspendLambda implements Function1 {
        final /* synthetic */ String $preferenceCenterId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08901(String str, Continuation continuation) {
            super(1, continuation);
            this.$preferenceCenterId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08901(this.$preferenceCenterId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08901) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                PreferenceCenterProxy preferenceCenter = AirshipModule.this.proxy.getPreferenceCenter();
                String str = this.$preferenceCenterId;
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                preferenceCenter.displayPreferenceCenter(str);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void preferenceCenterDisplay(@Nullable String preferenceCenterId, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08901(preferenceCenterId, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$preferenceCenterGetConfig$1, reason: invalid class name and case insensitive filesystem */
    static final class C08911 extends SuspendLambda implements Function1 {
        final /* synthetic */ String $preferenceCenterId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08911(String str, Continuation continuation) {
            super(1, continuation);
            this.$preferenceCenterId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08911(this.$preferenceCenterId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08911) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PreferenceCenterProxy preferenceCenter = AirshipModule.this.proxy.getPreferenceCenter();
                String str = this.$preferenceCenterId;
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                this.label = 1;
                obj = preferenceCenter.getPreferenceCenterConfig(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void preferenceCenterGetConfig(@Nullable String preferenceCenterId, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08911(preferenceCenterId, null));
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void preferenceCenterAutoLaunchDefaultPreferenceCenter(@Nullable String preferenceCenterId, boolean autoLaunch) {
        if (preferenceCenterId != null) {
            this.proxy.getPreferenceCenter().setAutoLaunchPreferenceCenter(preferenceCenterId, autoLaunch);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$localeSetLocaleOverride$1, reason: invalid class name and case insensitive filesystem */
    static final class C08801 extends SuspendLambda implements Function1 {
        final /* synthetic */ String $localeIdentifier;
        int label;
        final /* synthetic */ AirshipModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08801(String str, AirshipModule airshipModule, Continuation continuation) {
            super(1, continuation);
            this.$localeIdentifier = str;
            this.this$0 = airshipModule;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new C08801(this.$localeIdentifier, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08801) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = this.$localeIdentifier;
            if (str == null || str.length() == 0) {
                this.this$0.proxy.getLocale().clearLocale();
            } else {
                this.this$0.proxy.getLocale().setCurrentLocale(this.$localeIdentifier);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void localeSetLocaleOverride(@Nullable String localeIdentifier, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08801(localeIdentifier, this, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$localeGetLocale$1, reason: invalid class name and case insensitive filesystem */
    static final class C08791 extends SuspendLambda implements Function1 {
        int label;

        C08791(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08791(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08791) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return AirshipModule.this.proxy.getLocale().getCurrentLocale();
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void localeGetLocale(@NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08791(null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$localeClearLocaleOverride$1, reason: invalid class name and case insensitive filesystem */
    static final class C08781 extends SuspendLambda implements Function1 {
        int label;

        C08781(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08781(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08781) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AirshipModule.this.proxy.getLocale().clearLocale();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void localeClearLocaleOverride(@NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08781(null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$featureFlagManagerFlag$1, reason: invalid class name and case insensitive filesystem */
    static final class C08561 extends SuspendLambda implements Function1 {
        final /* synthetic */ String $flagName;
        final /* synthetic */ boolean $useResultCache;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08561(String str, boolean z, Continuation continuation) {
            super(1, continuation);
            this.$flagName = str;
            this.$useResultCache = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08561(this.$flagName, this.$useResultCache, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08561) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FeatureFlagManagerProxy featureFlagManager = AirshipModule.this.proxy.getFeatureFlagManager();
                String str = this.$flagName;
                boolean z = this.$useResultCache;
                this.label = 1;
                obj = featureFlagManager.flag(str, z, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void featureFlagManagerFlag(@NotNull String flagName, boolean useResultCache, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(flagName, "flagName");
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08561(flagName, useResultCache, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$featureFlagManagerTrackInteraction$1, reason: invalid class name and case insensitive filesystem */
    static final class C08601 extends SuspendLambda implements Function1 {
        final /* synthetic */ ReadableMap $flag;
        int label;
        final /* synthetic */ AirshipModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08601(ReadableMap readableMap, AirshipModule airshipModule, Continuation continuation) {
            super(1, continuation);
            this.$flag = readableMap;
            this.this$0 = airshipModule;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new C08601(this.$flag, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08601) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            JsonValue jsonValue = Utils.convertMap(this.$flag).toJsonValue();
            Intrinsics.checkNotNullExpressionValue(jsonValue, "toJsonValue(...)");
            this.this$0.proxy.getFeatureFlagManager().trackInteraction(new FeatureFlagProxy(jsonValue));
            return Unit.INSTANCE;
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void featureFlagManagerTrackInteraction(@NotNull ReadableMap flag, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(flag, "flag");
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08601(flag, this, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$featureFlagManagerResultCacheGetFlag$1, reason: invalid class name and case insensitive filesystem */
    static final class C08571 extends SuspendLambda implements Function1 {
        final /* synthetic */ String $flagName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08571(String str, Continuation continuation) {
            super(1, continuation);
            this.$flagName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08571(this.$flagName, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08571) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FeatureFlagManagerProxy.ResultCacheProxy resultCache = AirshipModule.this.proxy.getFeatureFlagManager().getResultCache();
                String str = this.$flagName;
                this.label = 1;
                obj = resultCache.flag(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void featureFlagManagerResultCacheGetFlag(@NotNull String flagName, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(flagName, "flagName");
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08571(flagName, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$featureFlagManagerResultCacheSetFlag$1, reason: invalid class name and case insensitive filesystem */
    static final class C08591 extends SuspendLambda implements Function1 {
        final /* synthetic */ ReadableMap $flag;
        final /* synthetic */ double $ttl;
        int label;
        final /* synthetic */ AirshipModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08591(ReadableMap readableMap, AirshipModule airshipModule, double d, Continuation continuation) {
            super(1, continuation);
            this.$flag = readableMap;
            this.this$0 = airshipModule;
            this.$ttl = d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new C08591(this.$flag, this.this$0, this.$ttl, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08591) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                JsonValue jsonValue = Utils.convertMap(this.$flag).toJsonValue();
                Intrinsics.checkNotNullExpressionValue(jsonValue, "toJsonValue(...)");
                FeatureFlagProxy featureFlagProxy = new FeatureFlagProxy(jsonValue);
                FeatureFlagManagerProxy.ResultCacheProxy resultCache = this.this$0.proxy.getFeatureFlagManager().getResultCache();
                Duration.Companion companion = Duration.Companion;
                long duration = DurationKt.toDuration(this.$ttl, DurationUnit.MILLISECONDS);
                this.label = 1;
                if (resultCache.cache-8Mi8wO0(featureFlagProxy, duration, this) == coroutine_suspended) {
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
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void featureFlagManagerResultCacheSetFlag(@NotNull ReadableMap flag, double ttl, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(flag, "flag");
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08591(flag, this, ttl, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$featureFlagManagerResultCacheRemoveFlag$1, reason: invalid class name and case insensitive filesystem */
    static final class C08581 extends SuspendLambda implements Function1 {
        final /* synthetic */ String $flagName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08581(String str, Continuation continuation) {
            super(1, continuation);
            this.$flagName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08581(this.$flagName, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08581) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FeatureFlagManagerProxy.ResultCacheProxy resultCache = AirshipModule.this.proxy.getFeatureFlagManager().getResultCache();
                String str = this.$flagName;
                this.label = 1;
                if (resultCache.removeCachedFlag(str, this) == coroutine_suspended) {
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
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void featureFlagManagerResultCacheRemoveFlag(@NotNull String flagName, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(flagName, "flagName");
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08581(flagName, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$liveActivityListAll$1, reason: invalid class name and case insensitive filesystem */
    static final class C08691 extends SuspendLambda implements Function1 {
        int label;

        C08691(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new C08691(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08691) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new IllegalStateException("Not supported on Android");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void liveActivityListAll(@NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08691(null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$liveActivityList$1, reason: invalid class name and case insensitive filesystem */
    static final class C08681 extends SuspendLambda implements Function1 {
        int label;

        C08681(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new C08681(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08681) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new IllegalStateException("Not supported on Android");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void liveActivityList(@Nullable ReadableMap request, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08681(null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$liveActivityStart$1, reason: invalid class name and case insensitive filesystem */
    static final class C08701 extends SuspendLambda implements Function1 {
        int label;

        C08701(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new C08701(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08701) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new IllegalStateException("Not supported on Android");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void liveActivityStart(@Nullable ReadableMap request, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08701(null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$liveActivityUpdate$1, reason: invalid class name and case insensitive filesystem */
    static final class C08711 extends SuspendLambda implements Function1 {
        int label;

        C08711(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new C08711(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08711) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new IllegalStateException("Not supported on Android");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void liveActivityUpdate(@Nullable ReadableMap request, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08711(null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$liveActivityEnd$1, reason: invalid class name and case insensitive filesystem */
    static final class C08671 extends SuspendLambda implements Function1 {
        int label;

        C08671(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new C08671(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08671) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new IllegalStateException("Not supported on Android");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void liveActivityEnd(@Nullable ReadableMap request, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08671(null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$liveUpdateListAll$1, reason: invalid class name and case insensitive filesystem */
    static final class C08751 extends SuspendLambda implements Function1 {
        int label;

        C08751(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08751(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08751) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LiveUpdatesManagerProxy liveUpdateManager = AirshipModule.this.proxy.getLiveUpdateManager();
                this.label = 1;
                obj = liveUpdateManager.listAll(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void liveUpdateListAll(@NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08751(null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$liveUpdateList$1, reason: invalid class name and case insensitive filesystem */
    static final class C08741 extends SuspendLambda implements Function1 {
        final /* synthetic */ ReadableMap $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08741(ReadableMap readableMap, Continuation continuation) {
            super(1, continuation);
            this.$request = readableMap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08741(this.$request, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08741) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LiveUpdatesManagerProxy liveUpdateManager = AirshipModule.this.proxy.getLiveUpdateManager();
                LiveUpdateRequest.List.Companion companion = LiveUpdateRequest.List.Companion;
                ReadableMap readableMap = this.$request;
                if (readableMap != null) {
                    JsonValue jsonValue = Utils.convertMap(readableMap).toJsonValue();
                    Intrinsics.checkNotNullExpressionValue(jsonValue, "toJsonValue(...)");
                    LiveUpdateRequest.List listFromJson = companion.fromJson(jsonValue);
                    this.label = 1;
                    obj = liveUpdateManager.list(listFromJson, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    throw new IllegalArgumentException("Required value was null.");
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void liveUpdateList(@Nullable ReadableMap request, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08741(request, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$liveUpdateStart$1, reason: invalid class name and case insensitive filesystem */
    static final class C08761 extends SuspendLambda implements Function1 {
        final /* synthetic */ ReadableMap $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08761(ReadableMap readableMap, Continuation continuation) {
            super(1, continuation);
            this.$request = readableMap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08761(this.$request, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08761) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                LiveUpdatesManagerProxy liveUpdateManager = AirshipModule.this.proxy.getLiveUpdateManager();
                LiveUpdateRequest.Start.Companion companion = LiveUpdateRequest.Start.Companion;
                ReadableMap readableMap = this.$request;
                if (readableMap != null) {
                    JsonValue jsonValue = Utils.convertMap(readableMap).toJsonValue();
                    Intrinsics.checkNotNullExpressionValue(jsonValue, "toJsonValue(...)");
                    liveUpdateManager.start(companion.fromJson(jsonValue));
                    return Unit.INSTANCE;
                }
                throw new IllegalArgumentException("Required value was null.");
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void liveUpdateStart(@Nullable ReadableMap request, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08761(request, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$liveUpdateUpdate$1, reason: invalid class name and case insensitive filesystem */
    static final class C08771 extends SuspendLambda implements Function1 {
        final /* synthetic */ ReadableMap $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08771(ReadableMap readableMap, Continuation continuation) {
            super(1, continuation);
            this.$request = readableMap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08771(this.$request, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08771) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                LiveUpdatesManagerProxy liveUpdateManager = AirshipModule.this.proxy.getLiveUpdateManager();
                LiveUpdateRequest.Update.Companion companion = LiveUpdateRequest.Update.Companion;
                ReadableMap readableMap = this.$request;
                if (readableMap != null) {
                    JsonValue jsonValue = Utils.convertMap(readableMap).toJsonValue();
                    Intrinsics.checkNotNullExpressionValue(jsonValue, "toJsonValue(...)");
                    liveUpdateManager.update(companion.fromJson(jsonValue));
                    return Unit.INSTANCE;
                }
                throw new IllegalArgumentException("Required value was null.");
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void liveUpdateUpdate(@Nullable ReadableMap request, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08771(request, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$liveUpdateEnd$1, reason: invalid class name and case insensitive filesystem */
    static final class C08731 extends SuspendLambda implements Function1 {
        final /* synthetic */ ReadableMap $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08731(ReadableMap readableMap, Continuation continuation) {
            super(1, continuation);
            this.$request = readableMap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08731(this.$request, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08731) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                LiveUpdatesManagerProxy liveUpdateManager = AirshipModule.this.proxy.getLiveUpdateManager();
                LiveUpdateRequest.End.Companion companion = LiveUpdateRequest.End.Companion;
                ReadableMap readableMap = this.$request;
                if (readableMap != null) {
                    JsonValue jsonValue = Utils.convertMap(readableMap).toJsonValue();
                    Intrinsics.checkNotNullExpressionValue(jsonValue, "toJsonValue(...)");
                    liveUpdateManager.end(companion.fromJson(jsonValue));
                    return Unit.INSTANCE;
                }
                throw new IllegalArgumentException("Required value was null.");
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void liveUpdateEnd(@Nullable ReadableMap request, @NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08731(request, null));
    }

    /* JADX INFO: renamed from: com.urbanairship.reactnative.AirshipModule$liveUpdateClearAll$1, reason: invalid class name and case insensitive filesystem */
    static final class C08721 extends SuspendLambda implements Function1 {
        int label;

        C08721(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AirshipModule.this.new C08721(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C08721) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AirshipModule.this.proxy.getLiveUpdateManager().clearAll();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.urbanairship.reactnative.NativeRNAirshipSpec
    @ReactMethod
    public void liveUpdateClearAll(@NotNull Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        AirshipModuleKt.resolve(promise, this.scope, new C08721(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyPending() {
        if (this.context.hasActiveReactInstance()) {
            this.context.getJSModule(RCTNativeAppEventEmitter.class).emit("com.airship.pending_events", (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyForegroundDisplayRequest(JsonMap body) {
        if (this.context.hasActiveReactInstance()) {
            this.context.getJSModule(RCTNativeAppEventEmitter.class).emit("com.airship.android.override_foreground_display", AirshipModuleKt.toReactType(body));
        }
    }
}
