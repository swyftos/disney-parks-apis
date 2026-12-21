package com.segment.analytics.kotlin.core;

import com.microsoft.appcenter.utils.PrefStorageConstants;
import com.segment.analytics.kotlin.core.platform.DestinationPlugin;
import com.segment.analytics.kotlin.core.platform.EventPlugin;
import com.segment.analytics.kotlin.core.platform.Plugin;
import com.segment.analytics.kotlin.core.platform.Timeline;
import com.segment.analytics.kotlin.core.platform.plugins.ContextPlugin;
import com.segment.analytics.kotlin.core.platform.plugins.StartupQueue;
import com.segment.analytics.kotlin.core.platform.plugins.UserInfoPlugin;
import com.segment.analytics.kotlin.core.platform.plugins.logger.ConsoleLogger;
import com.segment.analytics.kotlin.core.platform.plugins.logger.Logger;
import com.segment.analytics.kotlin.core.platform.plugins.logger.LoggerKt;
import com.segment.analytics.kotlin.core.utilities.AnySerializerKt;
import com.urbanairship.analytics.CustomEvent;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.modules.SerializersModule;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sovran.kotlin.Store;
import sovran.kotlin.Subscriber;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 s2\u00020\u00012\u00020\u0002:\u0001sB\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0017\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0002\u0010\u0007J\u000e\u00102\u001a\u00020\u00002\u0006\u00103\u001a\u000204J?\u00105\u001a\u0002062\u0006\u00107\u001a\u0002082/\b\u0002\u00109\u001a)\u0012\u0015\u0012\u0013\u0018\u00010;¢\u0006\f\b<\u0012\b\b=\u0012\u0004\b\b(>\u0012\u0006\u0012\u0004\u0018\u00010;\u0018\u00010:j\u0004\u0018\u0001`?J\u0006\u0010@\u001a\u000208J\b\u0010A\u001a\u000208H\u0007J\u001a\u0010B\u001a\u0002062\u0012\u0010C\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u0002060:J\r\u0010D\u001a\u000206H\u0000¢\u0006\u0002\bEJ\u0010\u0010F\u001a\u0004\u0018\u00010G2\u0006\u0010H\u001a\u000208J%\u0010F\u001a\u0004\u0018\u0001HI\"\b\b\u0000\u0010I*\u0002042\f\u00103\u001a\b\u0012\u0004\u0012\u0002HI0J¢\u0006\u0002\u0010KJ$\u0010L\u001a\b\u0012\u0004\u0012\u0002HI0M\"\b\b\u0000\u0010I*\u0002042\f\u00103\u001a\b\u0012\u0004\u0012\u0002HI0JJ\u0006\u0010N\u001a\u000206JZ\u0010O\u001a\u000206\"\u0006\b\u0000\u0010I\u0018\u00012\u0006\u0010P\u001a\u0002082\u0006\u0010Q\u001a\u0002HI2/\b\n\u00109\u001a)\u0012\u0015\u0012\u0013\u0018\u00010;¢\u0006\f\b<\u0012\b\b=\u0012\u0004\b\b(>\u0012\u0006\u0012\u0004\u0018\u00010;\u0018\u00010:j\u0004\u0018\u0001`?H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010RJ`\u0010O\u001a\u000206\"\u0004\b\u0000\u0010I2\u0006\u0010P\u001a\u0002082\u0006\u0010Q\u001a\u0002HI2\f\u0010S\u001a\b\u0012\u0004\u0012\u0002HI0T2/\b\u0002\u00109\u001a)\u0012\u0015\u0012\u0013\u0018\u00010;¢\u0006\f\b<\u0012\b\b=\u0012\u0004\b\b(>\u0012\u0006\u0012\u0004\u0018\u00010;\u0018\u00010:j\u0004\u0018\u0001`?¢\u0006\u0002\u0010UJK\u0010O\u001a\u0002062\u0006\u0010P\u001a\u0002082\b\b\u0002\u0010Q\u001a\u00020V2/\b\u0002\u00109\u001a)\u0012\u0015\u0012\u0013\u0018\u00010;¢\u0006\f\b<\u0012\b\b=\u0012\u0004\b\b(>\u0012\u0006\u0012\u0004\u0018\u00010;\u0018\u00010:j\u0004\u0018\u0001`?H\u0007JR\u0010W\u001a\u000206\"\u0006\b\u0000\u0010I\u0018\u00012\u0006\u0010Q\u001a\u0002HI2/\b\n\u00109\u001a)\u0012\u0015\u0012\u0013\u0018\u00010;¢\u0006\f\b<\u0012\b\b=\u0012\u0004\b\b(>\u0012\u0006\u0012\u0004\u0018\u00010;\u0018\u00010:j\u0004\u0018\u0001`?H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010XJX\u0010W\u001a\u000206\"\u0004\b\u0000\u0010I2\u0006\u0010Q\u001a\u0002HI2\f\u0010S\u001a\b\u0012\u0004\u0012\u0002HI0T2/\b\u0002\u00109\u001a)\u0012\u0015\u0012\u0013\u0018\u00010;¢\u0006\f\b<\u0012\b\b=\u0012\u0004\b\b(>\u0012\u0006\u0012\u0004\u0018\u00010;\u0018\u00010:j\u0004\u0018\u0001`?¢\u0006\u0002\u0010YJZ\u0010W\u001a\u000206\"\u0006\b\u0000\u0010I\u0018\u00012\u0006\u0010Z\u001a\u0002082\u0006\u0010Q\u001a\u0002HI2/\b\n\u00109\u001a)\u0012\u0015\u0012\u0013\u0018\u00010;¢\u0006\f\b<\u0012\b\b=\u0012\u0004\b\b(>\u0012\u0006\u0012\u0004\u0018\u00010;\u0018\u00010:j\u0004\u0018\u0001`?H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010RJ`\u0010W\u001a\u000206\"\u0004\b\u0000\u0010I2\u0006\u0010Z\u001a\u0002082\u0006\u0010Q\u001a\u0002HI2\f\u0010S\u001a\b\u0012\u0004\u0012\u0002HI0T2/\b\u0002\u00109\u001a)\u0012\u0015\u0012\u0013\u0018\u00010;¢\u0006\f\b<\u0012\b\b=\u0012\u0004\b\b(>\u0012\u0006\u0012\u0004\u0018\u00010;\u0018\u00010:j\u0004\u0018\u0001`?¢\u0006\u0002\u0010UJK\u0010W\u001a\u0002062\u0006\u0010Z\u001a\u0002082\b\b\u0002\u0010Q\u001a\u00020V2/\b\u0002\u00109\u001a)\u0012\u0015\u0012\u0013\u0018\u00010;¢\u0006\f\b<\u0012\b\b=\u0012\u0004\b\b(>\u0012\u0006\u0012\u0004\u0018\u00010;\u0018\u00010:j\u0004\u0018\u0001`?H\u0007JC\u0010W\u001a\u0002062\b\b\u0002\u0010Q\u001a\u00020V2/\b\u0002\u00109\u001a)\u0012\u0015\u0012\u0013\u0018\u00010;¢\u0006\f\b<\u0012\b\b=\u0012\u0004\b\b(>\u0012\u0006\u0012\u0004\u0018\u00010;\u0018\u00010:j\u0004\u0018\u0001`?H\u0007J\f\u0010[\u001a\b\u0012\u0004\u0012\u0002080MJ?\u0010\\\u001a\u0002062\u0006\u0010>\u001a\u00020;2/\b\u0002\u00109\u001a)\u0012\u0015\u0012\u0013\u0018\u00010;¢\u0006\f\b<\u0012\b\b=\u0012\u0004\b\b(>\u0012\u0006\u0012\u0004\u0018\u00010;\u0018\u00010:j\u0004\u0018\u0001`?J\u0006\u0010]\u001a\u000206J\u000e\u0010]\u001a\u0002062\u0006\u0010^\u001a\u000208J\u000e\u0010_\u001a\u00020\u00002\u0006\u00103\u001a\u000204J\u0006\u0010`\u001a\u000206Jd\u0010a\u001a\u000206\"\u0006\b\u0000\u0010I\u0018\u00012\u0006\u0010b\u001a\u0002082\u0006\u0010c\u001a\u0002HI2\b\b\u0002\u0010d\u001a\u0002082/\b\n\u00109\u001a)\u0012\u0015\u0012\u0013\u0018\u00010;¢\u0006\f\b<\u0012\b\b=\u0012\u0004\b\b(>\u0012\u0006\u0012\u0004\u0018\u00010;\u0018\u00010:j\u0004\u0018\u0001`?H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010eJj\u0010a\u001a\u000206\"\u0004\b\u0000\u0010I2\u0006\u0010b\u001a\u0002082\u0006\u0010c\u001a\u0002HI2\f\u0010S\u001a\b\u0012\u0004\u0012\u0002HI0T2\b\b\u0002\u0010d\u001a\u0002082/\b\u0002\u00109\u001a)\u0012\u0015\u0012\u0013\u0018\u00010;¢\u0006\f\b<\u0012\b\b=\u0012\u0004\b\b(>\u0012\u0006\u0012\u0004\u0018\u00010;\u0018\u00010:j\u0004\u0018\u0001`?¢\u0006\u0002\u0010fJU\u0010a\u001a\u0002062\u0006\u0010b\u001a\u0002082\b\b\u0002\u0010c\u001a\u00020V2\b\b\u0002\u0010d\u001a\u0002082/\b\u0002\u00109\u001a)\u0012\u0015\u0012\u0013\u0018\u00010;¢\u0006\f\b<\u0012\b\b=\u0012\u0004\b\b(>\u0012\u0006\u0012\u0004\u0018\u00010;\u0018\u00010:j\u0004\u0018\u0001`?H\u0007J\n\u0010g\u001a\u0004\u0018\u00010hH\u0007J\u0013\u0010i\u001a\u0004\u0018\u00010hH\u0086@ø\u0001\u0001¢\u0006\u0002\u0010jJ\u0006\u0010k\u001a\u000206JZ\u0010l\u001a\u000206\"\u0006\b\u0000\u0010I\u0018\u00012\u0006\u0010=\u001a\u0002082\u0006\u0010c\u001a\u0002HI2/\b\n\u00109\u001a)\u0012\u0015\u0012\u0013\u0018\u00010;¢\u0006\f\b<\u0012\b\b=\u0012\u0004\b\b(>\u0012\u0006\u0012\u0004\u0018\u00010;\u0018\u00010:j\u0004\u0018\u0001`?H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010RJ`\u0010l\u001a\u000206\"\u0004\b\u0000\u0010I2\u0006\u0010=\u001a\u0002082\u0006\u0010c\u001a\u0002HI2\f\u0010S\u001a\b\u0012\u0004\u0012\u0002HI0T2/\b\u0002\u00109\u001a)\u0012\u0015\u0012\u0013\u0018\u00010;¢\u0006\f\b<\u0012\b\b=\u0012\u0004\b\b(>\u0012\u0006\u0012\u0004\u0018\u00010;\u0018\u00010:j\u0004\u0018\u0001`?¢\u0006\u0002\u0010UJK\u0010l\u001a\u0002062\u0006\u0010=\u001a\u0002082\b\b\u0002\u0010c\u001a\u00020V2/\b\u0002\u00109\u001a)\u0012\u0015\u0012\u0013\u0018\u00010;¢\u0006\f\b<\u0012\b\b=\u0012\u0004\b\b(>\u0012\u0006\u0012\u0004\u0018\u00010;\u0018\u00010:j\u0004\u0018\u0001`?H\u0007J\b\u0010Q\u001a\u0004\u0018\u00010VJ(\u0010Q\u001a\u0004\u0018\u0001HI\"\u0006\b\u0000\u0010I\u0018\u00012\u000e\b\u0002\u0010m\u001a\b\u0012\u0004\u0012\u0002HI0nH\u0086\b¢\u0006\u0002\u0010oJ\n\u0010p\u001a\u0004\u0018\u00010VH\u0007J(\u0010p\u001a\u0004\u0018\u0001HI\"\u0006\b\u0000\u0010I\u0018\u00012\u000e\b\u0002\u0010m\u001a\b\u0012\u0004\u0012\u0002HI0nH\u0087\b¢\u0006\u0002\u0010oJ\b\u0010Z\u001a\u0004\u0018\u000108J\n\u0010q\u001a\u0004\u0018\u000108H\u0007J\u0006\u0010r\u001a\u000208R\u0012\u0010\b\u001a\u00020\tX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\rX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R$\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0013@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0012\u0010\u0019\u001a\u00020\tX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u000bR\u0012\u0010\u001b\u001a\u00020\tX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u000bR\u001b\u0010\u001d\u001a\u00020\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 R\u0012\u0010#\u001a\u00020$X\u0096\u0005¢\u0006\u0006\u001a\u0004\b%\u0010&R\u001b\u0010'\u001a\u00020(8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\"\u001a\u0004\b)\u0010*R\u001a\u0010,\u001a\u00020-X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101\u0082\u0002\u000b\n\u0005\b\u009920\u0001\n\u0002\b\u0019¨\u0006t"}, d2 = {"Lcom/segment/analytics/kotlin/core/Analytics;", "Lsovran/kotlin/Subscriber;", "Lcom/segment/analytics/kotlin/core/CoroutineConfiguration;", "configuration", "Lcom/segment/analytics/kotlin/core/Configuration;", "(Lcom/segment/analytics/kotlin/core/Configuration;)V", "coroutineConfig", "(Lcom/segment/analytics/kotlin/core/Configuration;Lcom/segment/analytics/kotlin/core/CoroutineConfiguration;)V", "analyticsDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "getAnalyticsDispatcher", "()Lkotlinx/coroutines/CoroutineDispatcher;", "analyticsScope", "Lkotlinx/coroutines/CoroutineScope;", "getAnalyticsScope", "()Lkotlinx/coroutines/CoroutineScope;", "getConfiguration", "()Lcom/segment/analytics/kotlin/core/Configuration;", "value", "", PrefStorageConstants.KEY_ENABLED, "getEnabled", "()Z", "setEnabled", "(Z)V", "fileIODispatcher", "getFileIODispatcher", "networkIODispatcher", "getNetworkIODispatcher", "storage", "Lcom/segment/analytics/kotlin/core/Storage;", "getStorage", "()Lcom/segment/analytics/kotlin/core/Storage;", "storage$delegate", "Lkotlin/Lazy;", "store", "Lsovran/kotlin/Store;", "getStore", "()Lsovran/kotlin/Store;", "timeline", "Lcom/segment/analytics/kotlin/core/platform/Timeline;", "getTimeline$core", "()Lcom/segment/analytics/kotlin/core/platform/Timeline;", "timeline$delegate", "userInfo", "Lcom/segment/analytics/kotlin/core/UserInfo;", "getUserInfo$core", "()Lcom/segment/analytics/kotlin/core/UserInfo;", "setUserInfo$core", "(Lcom/segment/analytics/kotlin/core/UserInfo;)V", "add", "plugin", "Lcom/segment/analytics/kotlin/core/platform/Plugin;", "alias", "", "newId", "", "enrichment", "Lkotlin/Function1;", "Lcom/segment/analytics/kotlin/core/BaseEvent;", "Lkotlin/ParameterName;", "name", "event", "Lcom/segment/analytics/kotlin/core/platform/EnrichmentClosure;", "anonymousId", "anonymousIdAsync", "applyClosureToPlugins", "closure", "build", "build$core", "find", "Lcom/segment/analytics/kotlin/core/platform/DestinationPlugin;", "destinationKey", "T", "Lkotlin/reflect/KClass;", "(Lkotlin/reflect/KClass;)Lcom/segment/analytics/kotlin/core/platform/Plugin;", "findAll", "", "flush", "group", "groupId", "traits", "(Ljava/lang/String;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "serializationStrategy", "Lkotlinx/serialization/SerializationStrategy;", "(Ljava/lang/String;Ljava/lang/Object;Lkotlinx/serialization/SerializationStrategy;Lkotlin/jvm/functions/Function1;)V", "Lkotlinx/serialization/json/JsonObject;", "identify", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "(Ljava/lang/Object;Lkotlinx/serialization/SerializationStrategy;Lkotlin/jvm/functions/Function1;)V", "userId", "pendingUploads", "process", "purgeStorage", "filePath", "remove", "reset", "screen", "title", CustomEvent.PROPERTIES, "category", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "(Ljava/lang/String;Ljava/lang/Object;Lkotlinx/serialization/SerializationStrategy;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "settings", "Lcom/segment/analytics/kotlin/core/Settings;", "settingsAsync", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shutdown", "track", "deserializationStrategy", "Lkotlinx/serialization/DeserializationStrategy;", "(Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;", "traitsAsync", "userIdAsync", "version", "Companion", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnalytics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Analytics.kt\ncom/segment/analytics/kotlin/core/Analytics\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,784:1\n658#1,2:786\n1#2:785\n*S KotlinDebug\n*F\n+ 1 Analytics.kt\ncom/segment/analytics/kotlin/core/Analytics\n*L\n671#1:786,2\n*E\n"})
public class Analytics implements Subscriber, CoroutineConfiguration {
    private static boolean debugLogsEnabled;
    private final /* synthetic */ CoroutineConfiguration $$delegate_0;
    private final Configuration configuration;
    private boolean enabled;

    /* JADX INFO: renamed from: storage$delegate, reason: from kotlin metadata */
    private final Lazy storage;

    /* JADX INFO: renamed from: timeline$delegate, reason: from kotlin metadata */
    private final Lazy timeline;
    private UserInfo userInfo;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static Logger logger = new ConsoleLogger();

    /* JADX INFO: renamed from: com.segment.analytics.kotlin.core.Analytics$settingsAsync$1, reason: invalid class name and case insensitive filesystem */
    static final class C00581 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00581(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Analytics.this.settingsAsync(this);
        }
    }

    @Override // com.segment.analytics.kotlin.core.CoroutineConfiguration
    @NotNull
    public CoroutineDispatcher getAnalyticsDispatcher() {
        return this.$$delegate_0.getAnalyticsDispatcher();
    }

    @Override // com.segment.analytics.kotlin.core.CoroutineConfiguration
    @NotNull
    public CoroutineScope getAnalyticsScope() {
        return this.$$delegate_0.getAnalyticsScope();
    }

    @Override // com.segment.analytics.kotlin.core.CoroutineConfiguration
    @NotNull
    public CoroutineDispatcher getFileIODispatcher() {
        return this.$$delegate_0.getFileIODispatcher();
    }

    @Override // com.segment.analytics.kotlin.core.CoroutineConfiguration
    @NotNull
    public CoroutineDispatcher getNetworkIODispatcher() {
        return this.$$delegate_0.getNetworkIODispatcher();
    }

    @Override // com.segment.analytics.kotlin.core.CoroutineConfiguration
    @NotNull
    public Store getStore() {
        return this.$$delegate_0.getStore();
    }

    @JvmOverloads
    public final void group(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "groupId");
        group$default(this, str, (JsonObject) null, (Function1) null, 6, (Object) null);
    }

    @JvmOverloads
    public final void group(@NotNull String str, @NotNull JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(str, "groupId");
        Intrinsics.checkNotNullParameter(jsonObject, "traits");
        group$default(this, str, jsonObject, (Function1) null, 4, (Object) null);
    }

    @JvmOverloads
    public final void identify() {
        identify$default(this, (JsonObject) null, (Function1) null, 3, (Object) null);
    }

    @JvmOverloads
    public final void identify(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "userId");
        identify$default(this, str, (JsonObject) null, (Function1) null, 6, (Object) null);
    }

    @JvmOverloads
    public final void identify(@NotNull String str, @NotNull JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(str, "userId");
        Intrinsics.checkNotNullParameter(jsonObject, "traits");
        identify$default(this, str, jsonObject, (Function1) null, 4, (Object) null);
    }

    @JvmOverloads
    public final void identify(@NotNull JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "traits");
        identify$default(this, jsonObject, (Function1) null, 2, (Object) null);
    }

    @JvmOverloads
    public final void screen(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "title");
        screen$default(this, str, (JsonObject) null, (String) null, (Function1) null, 14, (Object) null);
    }

    @JvmOverloads
    public final void screen(@NotNull String str, @NotNull JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(jsonObject, CustomEvent.PROPERTIES);
        screen$default(this, str, jsonObject, (String) null, (Function1) null, 12, (Object) null);
    }

    @JvmOverloads
    public final void screen(@NotNull String str, @NotNull JsonObject jsonObject, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(jsonObject, CustomEvent.PROPERTIES);
        Intrinsics.checkNotNullParameter(str2, "category");
        screen$default(this, str, jsonObject, str2, (Function1) null, 8, (Object) null);
    }

    @JvmOverloads
    public final void track(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        track$default(this, str, (JsonObject) null, (Function1) null, 6, (Object) null);
    }

    @JvmOverloads
    public final void track(@NotNull String str, @NotNull JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(jsonObject, CustomEvent.PROPERTIES);
        track$default(this, str, jsonObject, (Function1) null, 4, (Object) null);
    }

    protected Analytics(@NotNull Configuration configuration, @NotNull CoroutineConfiguration coroutineConfiguration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(coroutineConfiguration, "coroutineConfig");
        this.configuration = configuration;
        this.$$delegate_0 = coroutineConfiguration;
        this.timeline = LazyKt.lazy(new Function0() { // from class: com.segment.analytics.kotlin.core.Analytics$timeline$2
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Timeline m477invoke() {
                Timeline timeline = new Timeline();
                timeline.setAnalytics(this.this$0);
                return timeline;
            }
        });
        this.storage = LazyKt.lazy(new Function0() { // from class: com.segment.analytics.kotlin.core.Analytics$storage$2
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Storage m476invoke() {
                StorageProvider storageProvider = this.this$0.getConfiguration().getStorageProvider();
                String writeKey = this.this$0.getConfiguration().getWriteKey();
                CoroutineDispatcher fileIODispatcher = this.this$0.getFileIODispatcher();
                Store store = this.this$0.getStore();
                Object application = this.this$0.getConfiguration().getApplication();
                Intrinsics.checkNotNull(application);
                return storageProvider.getStorage(this.this$0, store, writeKey, fileIODispatcher, application);
            }
        });
        this.userInfo = UserInfo.INSTANCE.defaultState(getStorage());
        this.enabled = true;
        if (!configuration.isValid()) {
            throw new IllegalArgumentException("invalid configuration");
        }
        build$core();
    }

    @NotNull
    public final Configuration getConfiguration() {
        return this.configuration;
    }

    @NotNull
    public final Timeline getTimeline$core() {
        return (Timeline) this.timeline.getValue();
    }

    @NotNull
    public final Storage getStorage() {
        return (Storage) this.storage.getValue();
    }

    @NotNull
    /* JADX INFO: renamed from: getUserInfo$core, reason: from getter */
    public final UserInfo getUserInfo() {
        return this.userInfo;
    }

    public final void setUserInfo$core(@NotNull UserInfo userInfo) {
        Intrinsics.checkNotNullParameter(userInfo, "<set-?>");
        this.userInfo = userInfo;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final void setEnabled(boolean z) {
        this.enabled = z;
        BuildersKt.launch$default(getAnalyticsScope(), getAnalyticsDispatcher(), (CoroutineStart) null, new Analytics$enabled$1(this, z, null), 2, (Object) null);
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u0011\u001a\u00020\u0012R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/segment/analytics/kotlin/core/Analytics$Companion;", "", "()V", "debugLogsEnabled", "", "getDebugLogsEnabled", "()Z", "setDebugLogsEnabled", "(Z)V", "logger", "Lcom/segment/analytics/kotlin/core/platform/plugins/logger/Logger;", "getLogger$core", "()Lcom/segment/analytics/kotlin/core/platform/plugins/logger/Logger;", "setLogger$core", "(Lcom/segment/analytics/kotlin/core/platform/plugins/logger/Logger;)V", "setLogger", "", "version", "", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean getDebugLogsEnabled() {
            return Analytics.debugLogsEnabled;
        }

        public final void setDebugLogsEnabled(boolean z) {
            Analytics.debugLogsEnabled = z;
        }

        @NotNull
        public final Logger getLogger$core() {
            return Analytics.logger;
        }

        public final void setLogger$core(@NotNull Logger logger) {
            Intrinsics.checkNotNullParameter(logger, "<set-?>");
            Analytics.logger = logger;
        }

        public final void setLogger(@NotNull Logger logger) {
            Intrinsics.checkNotNullParameter(logger, "logger");
            Analytics.INSTANCE.setLogger$core(logger);
        }

        @NotNull
        public final String version() {
            return "1.18.2";
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Analytics(@NotNull Configuration configuration) {
        this(configuration, new CoroutineConfiguration() { // from class: com.segment.analytics.kotlin.core.Analytics.2
            private final ExecutorCoroutineDispatcher analyticsDispatcher;
            private final CoroutineScope analyticsScope;
            private final CoroutineExceptionHandler exceptionHandler;
            private final ExecutorCoroutineDispatcher fileIODispatcher;
            private final ExecutorCoroutineDispatcher networkIODispatcher;
            private final Store store = new Store();

            {
                Analytics$2$special$$inlined$CoroutineExceptionHandler$1 analytics$2$special$$inlined$CoroutineExceptionHandler$1 = new Analytics$2$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key);
                this.exceptionHandler = analytics$2$special$$inlined$CoroutineExceptionHandler$1;
                this.analyticsScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(analytics$2$special$$inlined$CoroutineExceptionHandler$1));
                ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
                Intrinsics.checkNotNullExpressionValue(executorServiceNewCachedThreadPool, "newCachedThreadPool()");
                this.analyticsDispatcher = ExecutorsKt.from(executorServiceNewCachedThreadPool);
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor()");
                this.networkIODispatcher = ExecutorsKt.from(executorServiceNewSingleThreadExecutor);
                ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(2);
                Intrinsics.checkNotNullExpressionValue(executorServiceNewFixedThreadPool, "newFixedThreadPool(2)");
                this.fileIODispatcher = ExecutorsKt.from(executorServiceNewFixedThreadPool);
            }

            @Override // com.segment.analytics.kotlin.core.CoroutineConfiguration
            @NotNull
            public Store getStore() {
                return this.store;
            }

            @NotNull
            public final CoroutineExceptionHandler getExceptionHandler() {
                return this.exceptionHandler;
            }

            @Override // com.segment.analytics.kotlin.core.CoroutineConfiguration
            @NotNull
            public CoroutineScope getAnalyticsScope() {
                return this.analyticsScope;
            }

            @Override // com.segment.analytics.kotlin.core.CoroutineConfiguration
            @NotNull
            public ExecutorCoroutineDispatcher getAnalyticsDispatcher() {
                return this.analyticsDispatcher;
            }

            @Override // com.segment.analytics.kotlin.core.CoroutineConfiguration
            @NotNull
            public ExecutorCoroutineDispatcher getNetworkIODispatcher() {
                return this.networkIODispatcher;
            }

            @Override // com.segment.analytics.kotlin.core.CoroutineConfiguration
            @NotNull
            public ExecutorCoroutineDispatcher getFileIODispatcher() {
                return this.fileIODispatcher;
            }
        });
        Intrinsics.checkNotNullParameter(configuration, "configuration");
    }

    public final void build$core() {
        add(new StartupQueue());
        add(new ContextPlugin());
        add(new UserInfoPlugin());
        Telemetry.INSTANCE.increment(Telemetry.INVOKE_METRIC, new Function1() { // from class: com.segment.analytics.kotlin.core.Analytics$build$1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Map) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Map map) {
                Intrinsics.checkNotNullParameter(map, "it");
                map.put("message", "configured");
                map.put("apihost", this.this$0.getConfiguration().getApiHost());
                map.put("cdnhost", this.this$0.getConfiguration().getCdnHost());
                map.put("flush", "at:" + this.this$0.getConfiguration().getFlushAt() + " int:" + this.this$0.getConfiguration().getFlushInterval() + " pol:" + this.this$0.getConfiguration().getFlushPolicies().size());
                StringBuilder sb = new StringBuilder();
                sb.append("seg:");
                sb.append(this.this$0.getConfiguration().getAutoAddSegmentDestination());
                map.put("config", sb.toString());
            }
        });
        BuildersKt.launch$default(getAnalyticsScope(), getAnalyticsDispatcher(), (CoroutineStart) null, new Analytics$build$2(this, null), 2, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void track$default(Analytics analytics, String str, JsonObject jsonObject, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: track");
        }
        if ((i & 2) != 0) {
            jsonObject = EventsKt.getEmptyJsonObject();
        }
        if ((i & 4) != 0) {
            function1 = null;
        }
        analytics.track(str, jsonObject, (Function1<? super BaseEvent, ? extends BaseEvent>) function1);
    }

    @JvmOverloads
    public final void track(@NotNull String name, @NotNull JsonObject properties, @Nullable Function1<? super BaseEvent, ? extends BaseEvent> enrichment) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(properties, CustomEvent.PROPERTIES);
        process(new TrackEvent(properties, name), enrichment);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void track$default(Analytics analytics, String str, Object obj, SerializationStrategy serializationStrategy, Function1 function1, int i, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: track");
        }
        if ((i & 8) != 0) {
            function1 = null;
        }
        analytics.track(str, obj, serializationStrategy, function1);
    }

    public final <T> void track(@NotNull String name, T properties, @NotNull SerializationStrategy<? super T> serializationStrategy, @Nullable Function1<? super BaseEvent, ? extends BaseEvent> enrichment) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(serializationStrategy, "serializationStrategy");
        track(name, JsonElementKt.getJsonObject(Json.Default.encodeToJsonElement(serializationStrategy, properties)), enrichment);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void track$default(Analytics analytics, String str, Object obj, Function1 function1, int i, Object obj2) {
        if (obj2 == null) {
            if ((i & 4) != 0) {
                function1 = null;
            }
            Intrinsics.checkNotNullParameter(str, "name");
            SerializersModule serializersModule = AnySerializerKt.getJsonAnySerializer().getSerializersModule();
            Intrinsics.reifiedOperationMarker(6, "T");
            MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
            analytics.track(str, obj, SerializersKt.serializer(serializersModule, (KType) null), function1);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: track");
    }

    public final /* synthetic */ <T> void track(String name, T properties, Function1<? super BaseEvent, ? extends BaseEvent> enrichment) {
        Intrinsics.checkNotNullParameter(name, "name");
        SerializersModule serializersModule = AnySerializerKt.getJsonAnySerializer().getSerializersModule();
        Intrinsics.reifiedOperationMarker(6, "T");
        MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
        track(name, properties, SerializersKt.serializer(serializersModule, (KType) null), enrichment);
    }

    /* JADX INFO: renamed from: com.segment.analytics.kotlin.core.Analytics$identify$1, reason: invalid class name and case insensitive filesystem */
    static final class C00511 extends SuspendLambda implements Function2 {
        final /* synthetic */ JsonObject $traits;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00511(String str, JsonObject jsonObject, Continuation continuation) {
            super(2, continuation);
            this.$userId = str;
            this.$traits = jsonObject;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return Analytics.this.new C00511(this.$userId, this.$traits, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Store store = Analytics.this.getStore();
                UserInfo.SetUserIdAndTraitsAction setUserIdAndTraitsAction = new UserInfo.SetUserIdAndTraitsAction(this.$userId, this.$traits);
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UserInfo.class);
                this.label = 1;
                if (store.dispatch(setUserIdAndTraitsAction, orCreateKotlinClass, this) == coroutine_suspended) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void identify$default(Analytics analytics, String str, JsonObject jsonObject, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: identify");
        }
        if ((i & 2) != 0) {
            jsonObject = EventsKt.getEmptyJsonObject();
        }
        if ((i & 4) != 0) {
            function1 = null;
        }
        analytics.identify(str, jsonObject, (Function1<? super BaseEvent, ? extends BaseEvent>) function1);
    }

    @JvmOverloads
    public final void identify(@NotNull String userId, @NotNull JsonObject traits, @Nullable Function1<? super BaseEvent, ? extends BaseEvent> enrichment) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(traits, "traits");
        BuildersKt.launch$default(getAnalyticsScope(), getAnalyticsDispatcher(), (CoroutineStart) null, new C00511(userId, traits, null), 2, (Object) null);
        process(new IdentifyEvent(userId, traits), enrichment);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void identify$default(Analytics analytics, String str, Object obj, SerializationStrategy serializationStrategy, Function1 function1, int i, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: identify");
        }
        if ((i & 8) != 0) {
            function1 = null;
        }
        analytics.identify(str, obj, serializationStrategy, function1);
    }

    public final <T> void identify(@NotNull String userId, T traits, @NotNull SerializationStrategy<? super T> serializationStrategy, @Nullable Function1<? super BaseEvent, ? extends BaseEvent> enrichment) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(serializationStrategy, "serializationStrategy");
        identify(userId, JsonElementKt.getJsonObject(Json.Default.encodeToJsonElement(serializationStrategy, traits)), enrichment);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void identify$default(Analytics analytics, Object obj, Function1 function1, int i, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: identify");
        }
        if ((i & 2) != 0) {
            function1 = null;
        }
        SerializersModule serializersModule = AnySerializerKt.getJsonAnySerializer().getSerializersModule();
        Intrinsics.reifiedOperationMarker(6, "T");
        MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
        analytics.identify(obj, (SerializationStrategy<? super Object>) SerializersKt.serializer(serializersModule, (KType) null), (Function1<? super BaseEvent, ? extends BaseEvent>) function1);
    }

    public final /* synthetic */ <T> void identify(T traits, Function1<? super BaseEvent, ? extends BaseEvent> enrichment) {
        SerializersModule serializersModule = AnySerializerKt.getJsonAnySerializer().getSerializersModule();
        Intrinsics.reifiedOperationMarker(6, "T");
        MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
        identify((Object) traits, (SerializationStrategy) SerializersKt.serializer(serializersModule, (KType) null), enrichment);
    }

    /* JADX INFO: renamed from: com.segment.analytics.kotlin.core.Analytics$identify$2, reason: invalid class name and case insensitive filesystem */
    static final class C00522 extends SuspendLambda implements Function2 {
        final /* synthetic */ JsonObject $traits;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00522(JsonObject jsonObject, Continuation continuation) {
            super(2, continuation);
            this.$traits = jsonObject;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return Analytics.this.new C00522(this.$traits, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Store store = Analytics.this.getStore();
                UserInfo.SetTraitsAction setTraitsAction = new UserInfo.SetTraitsAction(this.$traits);
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UserInfo.class);
                this.label = 1;
                if (store.dispatch(setTraitsAction, orCreateKotlinClass, this) == coroutine_suspended) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void identify$default(Analytics analytics, JsonObject jsonObject, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: identify");
        }
        if ((i & 1) != 0) {
            jsonObject = EventsKt.getEmptyJsonObject();
        }
        if ((i & 2) != 0) {
            function1 = null;
        }
        analytics.identify(jsonObject, (Function1<? super BaseEvent, ? extends BaseEvent>) function1);
    }

    @JvmOverloads
    public final void identify(@NotNull JsonObject traits, @Nullable Function1<? super BaseEvent, ? extends BaseEvent> enrichment) {
        Intrinsics.checkNotNullParameter(traits, "traits");
        BuildersKt.launch$default(getAnalyticsScope(), getAnalyticsDispatcher(), (CoroutineStart) null, new C00522(traits, null), 2, (Object) null);
        process(new IdentifyEvent("", traits), enrichment);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void identify$default(Analytics analytics, Object obj, SerializationStrategy serializationStrategy, Function1 function1, int i, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: identify");
        }
        if ((i & 4) != 0) {
            function1 = null;
        }
        analytics.identify(obj, (SerializationStrategy<? super Object>) serializationStrategy, (Function1<? super BaseEvent, ? extends BaseEvent>) function1);
    }

    public final <T> void identify(T traits, @NotNull SerializationStrategy<? super T> serializationStrategy, @Nullable Function1<? super BaseEvent, ? extends BaseEvent> enrichment) {
        Intrinsics.checkNotNullParameter(serializationStrategy, "serializationStrategy");
        identify(JsonElementKt.getJsonObject(Json.Default.encodeToJsonElement(serializationStrategy, traits)), enrichment);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void identify$default(Analytics analytics, String str, Object obj, Function1 function1, int i, Object obj2) {
        if (obj2 == null) {
            if ((i & 4) != 0) {
                function1 = null;
            }
            Intrinsics.checkNotNullParameter(str, "userId");
            SerializersModule serializersModule = AnySerializerKt.getJsonAnySerializer().getSerializersModule();
            Intrinsics.reifiedOperationMarker(6, "T");
            MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
            analytics.identify(str, obj, SerializersKt.serializer(serializersModule, (KType) null), function1);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: identify");
    }

    public final /* synthetic */ <T> void identify(String userId, T traits, Function1<? super BaseEvent, ? extends BaseEvent> enrichment) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        SerializersModule serializersModule = AnySerializerKt.getJsonAnySerializer().getSerializersModule();
        Intrinsics.reifiedOperationMarker(6, "T");
        MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
        identify(userId, traits, SerializersKt.serializer(serializersModule, (KType) null), enrichment);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void screen$default(Analytics analytics, String str, JsonObject jsonObject, String str2, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: screen");
        }
        if ((i & 2) != 0) {
            jsonObject = EventsKt.getEmptyJsonObject();
        }
        if ((i & 4) != 0) {
            str2 = "";
        }
        if ((i & 8) != 0) {
            function1 = null;
        }
        analytics.screen(str, jsonObject, str2, (Function1<? super BaseEvent, ? extends BaseEvent>) function1);
    }

    @JvmOverloads
    public final void screen(@NotNull String title, @NotNull JsonObject properties, @NotNull String category, @Nullable Function1<? super BaseEvent, ? extends BaseEvent> enrichment) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(properties, CustomEvent.PROPERTIES);
        Intrinsics.checkNotNullParameter(category, "category");
        process(new ScreenEvent(title, category, properties), enrichment);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void screen$default(Analytics analytics, String str, Object obj, SerializationStrategy serializationStrategy, String str2, Function1 function1, int i, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: screen");
        }
        if ((i & 8) != 0) {
            str2 = "";
        }
        String str3 = str2;
        if ((i & 16) != 0) {
            function1 = null;
        }
        analytics.screen(str, obj, serializationStrategy, str3, function1);
    }

    public final <T> void screen(@NotNull String title, T properties, @NotNull SerializationStrategy<? super T> serializationStrategy, @NotNull String category, @Nullable Function1<? super BaseEvent, ? extends BaseEvent> enrichment) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(serializationStrategy, "serializationStrategy");
        Intrinsics.checkNotNullParameter(category, "category");
        screen(title, JsonElementKt.getJsonObject(Json.Default.encodeToJsonElement(serializationStrategy, properties)), category, enrichment);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void screen$default(Analytics analytics, String str, Object obj, String str2, Function1 function1, int i, Object obj2) {
        if (obj2 == null) {
            if ((i & 4) != 0) {
                str2 = "";
            }
            String str3 = str2;
            Function1 function2 = (i & 8) != 0 ? null : function1;
            Intrinsics.checkNotNullParameter(str, "title");
            Intrinsics.checkNotNullParameter(str3, "category");
            SerializersModule serializersModule = AnySerializerKt.getJsonAnySerializer().getSerializersModule();
            Intrinsics.reifiedOperationMarker(6, "T");
            MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
            analytics.screen(str, obj, SerializersKt.serializer(serializersModule, (KType) null), str3, function2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: screen");
    }

    public final /* synthetic */ <T> void screen(String title, T properties, String category, Function1<? super BaseEvent, ? extends BaseEvent> enrichment) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(category, "category");
        SerializersModule serializersModule = AnySerializerKt.getJsonAnySerializer().getSerializersModule();
        Intrinsics.reifiedOperationMarker(6, "T");
        MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
        screen(title, properties, SerializersKt.serializer(serializersModule, (KType) null), category, enrichment);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void group$default(Analytics analytics, String str, JsonObject jsonObject, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: group");
        }
        if ((i & 2) != 0) {
            jsonObject = EventsKt.getEmptyJsonObject();
        }
        if ((i & 4) != 0) {
            function1 = null;
        }
        analytics.group(str, jsonObject, (Function1<? super BaseEvent, ? extends BaseEvent>) function1);
    }

    @JvmOverloads
    public final void group(@NotNull String groupId, @NotNull JsonObject traits, @Nullable Function1<? super BaseEvent, ? extends BaseEvent> enrichment) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(traits, "traits");
        process(new GroupEvent(groupId, traits), enrichment);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void group$default(Analytics analytics, String str, Object obj, SerializationStrategy serializationStrategy, Function1 function1, int i, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: group");
        }
        if ((i & 8) != 0) {
            function1 = null;
        }
        analytics.group(str, obj, serializationStrategy, function1);
    }

    public final <T> void group(@NotNull String groupId, T traits, @NotNull SerializationStrategy<? super T> serializationStrategy, @Nullable Function1<? super BaseEvent, ? extends BaseEvent> enrichment) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(serializationStrategy, "serializationStrategy");
        group(groupId, JsonElementKt.getJsonObject(Json.Default.encodeToJsonElement(serializationStrategy, traits)), enrichment);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void group$default(Analytics analytics, String str, Object obj, Function1 function1, int i, Object obj2) {
        if (obj2 == null) {
            if ((i & 4) != 0) {
                function1 = null;
            }
            Intrinsics.checkNotNullParameter(str, "groupId");
            SerializersModule serializersModule = AnySerializerKt.getJsonAnySerializer().getSerializersModule();
            Intrinsics.reifiedOperationMarker(6, "T");
            MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
            analytics.group(str, obj, SerializersKt.serializer(serializersModule, (KType) null), function1);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: group");
    }

    public final /* synthetic */ <T> void group(String groupId, T traits, Function1<? super BaseEvent, ? extends BaseEvent> enrichment) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        SerializersModule serializersModule = AnySerializerKt.getJsonAnySerializer().getSerializersModule();
        Intrinsics.reifiedOperationMarker(6, "T");
        MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
        group(groupId, traits, SerializersKt.serializer(serializersModule, (KType) null), enrichment);
    }

    /* JADX INFO: renamed from: com.segment.analytics.kotlin.core.Analytics$alias$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $enrichment;
        final /* synthetic */ String $newId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$newId = str;
            this.$enrichment = function1;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = Analytics.this.new AnonymousClass1(this.$newId, this.$enrichment, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                Store store = Analytics.this.getStore();
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UserInfo.class);
                this.L$0 = coroutineScope2;
                this.label = 1;
                Object objCurrentState = store.currentState(orCreateKotlinClass, this);
                if (objCurrentState == coroutine_suspended) {
                    return coroutine_suspended;
                }
                coroutineScope = coroutineScope2;
                obj = objCurrentState;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            UserInfo userInfo = (UserInfo) obj;
            if (userInfo != null) {
                String str = this.$newId;
                String userId = userInfo.getUserId();
                if (userId == null) {
                    userId = userInfo.getAnonymousId();
                }
                AliasEvent aliasEvent = new AliasEvent(str, userId);
                BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C00311(Analytics.this, this.$newId, null), 3, (Object) null);
                Analytics.this.process(aliasEvent, this.$enrichment);
            } else {
                LoggerKt.log$default(Analytics.this, "failed to fetch current UserInfo state", null, 2, null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.segment.analytics.kotlin.core.Analytics$alias$1$1, reason: invalid class name and collision with other inner class name */
        static final class C00311 extends SuspendLambda implements Function2 {
            final /* synthetic */ String $newId;
            int label;
            final /* synthetic */ Analytics this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00311(Analytics analytics, String str, Continuation continuation) {
                super(2, continuation);
                this.this$0 = analytics;
                this.$newId = str;
            }

            public final Continuation create(Object obj, Continuation continuation) {
                return new C00311(this.this$0, this.$newId, continuation);
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Store store = this.this$0.getStore();
                    UserInfo.SetUserIdAction setUserIdAction = new UserInfo.SetUserIdAction(this.$newId);
                    KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UserInfo.class);
                    this.label = 1;
                    if (store.dispatch(setUserIdAction, orCreateKotlinClass, this) == coroutine_suspended) {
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
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void alias$default(Analytics analytics, String str, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: alias");
        }
        if ((i & 2) != 0) {
            function1 = null;
        }
        analytics.alias(str, function1);
    }

    public final void alias(@NotNull String newId, @Nullable Function1<? super BaseEvent, ? extends BaseEvent> enrichment) {
        Intrinsics.checkNotNullParameter(newId, "newId");
        BuildersKt.launch$default(getAnalyticsScope(), getAnalyticsDispatcher(), (CoroutineStart) null, new AnonymousClass1(newId, enrichment, null), 2, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void process$default(Analytics analytics, BaseEvent baseEvent, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: process");
        }
        if ((i & 2) != 0) {
            function1 = null;
        }
        analytics.process(baseEvent, function1);
    }

    public final void process(@NotNull BaseEvent event, @Nullable Function1<? super BaseEvent, ? extends BaseEvent> enrichment) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.enabled) {
            event.applyBaseData$core();
            LoggerKt.log$default(this, "applying base attributes on " + Thread.currentThread().getName(), null, 2, null);
            BuildersKt.launch$default(getAnalyticsScope(), getAnalyticsDispatcher(), (CoroutineStart) null, new C00531(event, this, enrichment, null), 2, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.segment.analytics.kotlin.core.Analytics$process$1, reason: invalid class name and case insensitive filesystem */
    static final class C00531 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $enrichment;
        final /* synthetic */ BaseEvent $event;
        int label;
        final /* synthetic */ Analytics this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00531(BaseEvent baseEvent, Analytics analytics, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$event = baseEvent;
            this.this$0 = analytics;
            this.$enrichment = function1;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return new C00531(this.$event, this.this$0, this.$enrichment, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BaseEvent baseEvent = this.$event;
                Store store = this.this$0.getStore();
                this.label = 1;
                if (baseEvent.applyBaseEventData$core(store, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            LoggerKt.log$default(this.this$0, "processing event on " + Thread.currentThread().getName(), null, 2, null);
            this.this$0.getTimeline$core().process(this.$event, this.$enrichment);
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public final Analytics add(@NotNull Plugin plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        getTimeline$core().add(plugin);
        return this;
    }

    @Nullable
    public final <T extends Plugin> T find(@NotNull KClass<T> plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        return (T) getTimeline$core().find(plugin);
    }

    @Nullable
    public final DestinationPlugin find(@NotNull String destinationKey) {
        Intrinsics.checkNotNullParameter(destinationKey, "destinationKey");
        return getTimeline$core().find(destinationKey);
    }

    @NotNull
    public final <T extends Plugin> List<T> findAll(@NotNull KClass<T> plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        return getTimeline$core().findAll(plugin);
    }

    @NotNull
    public final Analytics remove(@NotNull Plugin plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        getTimeline$core().remove(plugin);
        return this;
    }

    public final void applyClosureToPlugins(@NotNull Function1<? super Plugin, Unit> closure) {
        Intrinsics.checkNotNullParameter(closure, "closure");
        getTimeline$core().applyClosure(closure);
    }

    public final void flush() {
        getTimeline$core().applyClosure(new Function1() { // from class: com.segment.analytics.kotlin.core.Analytics.flush.1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Plugin) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Plugin plugin) {
                Intrinsics.checkNotNullParameter(plugin, "it");
                EventPlugin eventPlugin = plugin instanceof EventPlugin ? (EventPlugin) plugin : null;
                if (eventPlugin != null) {
                    eventPlugin.flush();
                }
            }
        });
    }

    public final void reset() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        this.userInfo = new UserInfo(string, null, null);
        BuildersKt.launch$default(getAnalyticsScope(), getAnalyticsDispatcher(), (CoroutineStart) null, new C00561(string, null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.segment.analytics.kotlin.core.Analytics$reset$1, reason: invalid class name and case insensitive filesystem */
    static final class C00561 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $newAnonymousId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00561(String str, Continuation continuation) {
            super(2, continuation);
            this.$newAnonymousId = str;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return Analytics.this.new C00561(this.$newAnonymousId, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Store store = Analytics.this.getStore();
                UserInfo.ResetAction resetAction = new UserInfo.ResetAction(this.$newAnonymousId);
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UserInfo.class);
                this.label = 1;
                if (store.dispatch(resetAction, orCreateKotlinClass, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Analytics.this.getTimeline$core().applyClosure(new Function1() { // from class: com.segment.analytics.kotlin.core.Analytics.reset.1.1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((Plugin) obj2);
                    return Unit.INSTANCE;
                }

                public final void invoke(Plugin plugin) {
                    Intrinsics.checkNotNullParameter(plugin, "it");
                    EventPlugin eventPlugin = plugin instanceof EventPlugin ? (EventPlugin) plugin : null;
                    if (eventPlugin != null) {
                        eventPlugin.reset();
                    }
                }
            });
            return Unit.INSTANCE;
        }
    }

    public final void shutdown() {
        ExecutorCoroutineDispatcher analyticsDispatcher = getAnalyticsDispatcher();
        Intrinsics.checkNotNull(analyticsDispatcher, "null cannot be cast to non-null type kotlinx.coroutines.ExecutorCoroutineDispatcher{ kotlinx.coroutines.ExecutorsKt.CloseableCoroutineDispatcher }");
        analyticsDispatcher.close();
        ExecutorCoroutineDispatcher networkIODispatcher = getNetworkIODispatcher();
        Intrinsics.checkNotNull(networkIODispatcher, "null cannot be cast to non-null type kotlinx.coroutines.ExecutorCoroutineDispatcher{ kotlinx.coroutines.ExecutorsKt.CloseableCoroutineDispatcher }");
        networkIODispatcher.close();
        ExecutorCoroutineDispatcher fileIODispatcher = getFileIODispatcher();
        Intrinsics.checkNotNull(fileIODispatcher, "null cannot be cast to non-null type kotlinx.coroutines.ExecutorCoroutineDispatcher{ kotlinx.coroutines.ExecutorsKt.CloseableCoroutineDispatcher }");
        fileIODispatcher.close();
        getStore().shutdown();
    }

    @Nullable
    public final String userId() {
        return this.userInfo.getUserId();
    }

    @Deprecated(message = "This function no longer serves a purpose and internally calls `userId()`.", replaceWith = @ReplaceWith(expression = "userId()", imports = {}))
    @Nullable
    public final String userIdAsync() {
        return userId();
    }

    @Nullable
    public final JsonObject traits() {
        return this.userInfo.getTraits();
    }

    @Deprecated(message = "This function no longer serves a purpose and internally calls `traits()`.", replaceWith = @ReplaceWith(expression = "traits()", imports = {}))
    @Nullable
    public final JsonObject traitsAsync() {
        return traits();
    }

    public static /* synthetic */ Object traits$default(Analytics analytics, DeserializationStrategy deserializationStrategy, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: traits");
        }
        if ((i & 1) != 0) {
            SerializersModule serializersModule = Json.Default.getSerializersModule();
            Intrinsics.reifiedOperationMarker(6, "T");
            MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
            deserializationStrategy = SerializersKt.serializer(serializersModule, (KType) null);
        }
        Intrinsics.checkNotNullParameter(deserializationStrategy, "deserializationStrategy");
        JsonObject jsonObjectTraits = analytics.traits();
        if (jsonObjectTraits != null) {
            return Json.Default.decodeFromJsonElement(deserializationStrategy, jsonObjectTraits);
        }
        return null;
    }

    public final /* synthetic */ <T> T traits(DeserializationStrategy<? extends T> deserializationStrategy) {
        Intrinsics.checkNotNullParameter(deserializationStrategy, "deserializationStrategy");
        JsonObject jsonObjectTraits = traits();
        if (jsonObjectTraits != null) {
            return (T) Json.Default.decodeFromJsonElement(deserializationStrategy, jsonObjectTraits);
        }
        return null;
    }

    @Deprecated(message = "This function no longer serves a purpose and internally calls `traits(deserializationStrategy: DeserializationStrategy<T>)`.", replaceWith = @ReplaceWith(expression = "traits(deserializationStrategy: DeserializationStrategy<T>)", imports = {}))
    public final /* synthetic */ <T> T traitsAsync(DeserializationStrategy<? extends T> deserializationStrategy) {
        Intrinsics.checkNotNullParameter(deserializationStrategy, "deserializationStrategy");
        JsonObject jsonObjectTraits = traits();
        if (jsonObjectTraits != null) {
            return (T) Json.Default.decodeFromJsonElement(deserializationStrategy, jsonObjectTraits);
        }
        return null;
    }

    public static /* synthetic */ Object traitsAsync$default(Analytics analytics, DeserializationStrategy deserializationStrategy, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                SerializersModule serializersModule = Json.Default.getSerializersModule();
                Intrinsics.reifiedOperationMarker(6, "T");
                MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
                deserializationStrategy = SerializersKt.serializer(serializersModule, (KType) null);
            }
            Intrinsics.checkNotNullParameter(deserializationStrategy, "deserializationStrategy");
            JsonObject jsonObjectTraits = analytics.traits();
            if (jsonObjectTraits != null) {
                return Json.Default.decodeFromJsonElement(deserializationStrategy, jsonObjectTraits);
            }
            return null;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: traitsAsync");
    }

    /* JADX INFO: renamed from: com.segment.analytics.kotlin.core.Analytics$settings$1, reason: invalid class name and case insensitive filesystem */
    static final class C00571 extends SuspendLambda implements Function2 {
        int label;

        C00571(Continuation continuation) {
            super(2, continuation);
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return Analytics.this.new C00571(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Analytics analytics = Analytics.this;
                this.label = 1;
                obj = analytics.settingsAsync(this);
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

    @BlockingApi
    @Nullable
    public final Settings settings() {
        return (Settings) BuildersKt.runBlocking$default((CoroutineContext) null, new C00571(null), 1, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object settingsAsync(@NotNull Continuation<? super Settings> continuation) {
        C00581 c00581;
        if (continuation instanceof C00581) {
            c00581 = (C00581) continuation;
            int i = c00581.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00581.label = i - Integer.MIN_VALUE;
            } else {
                c00581 = new C00581(continuation);
            }
        } else {
            c00581 = new C00581(continuation);
        }
        Object objCurrentState = c00581.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00581.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objCurrentState);
            Store store = getStore();
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(System.class);
            c00581.label = 1;
            objCurrentState = store.currentState(orCreateKotlinClass, c00581);
            if (objCurrentState == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objCurrentState);
        }
        System system = (System) objCurrentState;
        if (system != null) {
            return system.getSettings();
        }
        return null;
    }

    @NotNull
    public final String anonymousId() {
        return this.userInfo.getAnonymousId();
    }

    @Deprecated(message = "This function no longer serves a purpose and internally calls `anonymousId()`.", replaceWith = @ReplaceWith(expression = "anonymousId()", imports = {}))
    @NotNull
    public final String anonymousIdAsync() {
        return anonymousId();
    }

    @NotNull
    public final String version() {
        return INSTANCE.version();
    }

    @NotNull
    public final List<String> pendingUploads() {
        return StorageKt.parseFilePaths(getStorage().read(Storage.Constants.Events));
    }

    /* JADX INFO: renamed from: com.segment.analytics.kotlin.core.Analytics$purgeStorage$1, reason: invalid class name and case insensitive filesystem */
    static final class C00541 extends SuspendLambda implements Function2 {
        int label;

        C00541(Continuation continuation) {
            super(2, continuation);
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return Analytics.this.new C00541(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Iterator<String> it = Analytics.this.pendingUploads().iterator();
            while (it.hasNext()) {
                try {
                    Analytics.this.getStorage().removeFile(it.next());
                } catch (Exception unused) {
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void purgeStorage() {
        BuildersKt.launch$default(getAnalyticsScope(), getFileIODispatcher(), (CoroutineStart) null, new C00541(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.segment.analytics.kotlin.core.Analytics$purgeStorage$2, reason: invalid class name and case insensitive filesystem */
    static final class C00552 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $filePath;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00552(String str, Continuation continuation) {
            super(2, continuation);
            this.$filePath = str;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return Analytics.this.new C00552(this.$filePath, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                Analytics.this.getStorage().removeFile(this.$filePath);
            } catch (Exception unused) {
            }
            return Unit.INSTANCE;
        }
    }

    public final void purgeStorage(@NotNull String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        BuildersKt.launch$default(getAnalyticsScope(), getFileIODispatcher(), (CoroutineStart) null, new C00552(filePath, null), 2, (Object) null);
    }
}
