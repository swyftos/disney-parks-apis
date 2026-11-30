package com.disney.id.android;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import androidx.work.Constraints;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.ListenableWorker;
import androidx.work.NetworkType;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.disney.id.android.bundler.Bundler;
import com.disney.id.android.dagger.OneIDComponent;
import com.disney.id.android.dagger.OneIDDagger;
import com.disney.id.android.lightbox.LightboxActivity;
import com.disney.id.android.lightbox.LightboxWebView;
import com.disney.id.android.lightbox.OneIDWebViewFactory;
import com.disney.id.android.localdata.ExposedStorage;
import com.disney.id.android.localdata.LocalStorage;
import com.disney.id.android.logging.Logger;
import com.disney.id.android.services.GCService;
import com.disney.id.android.tracker.EventAction;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.tracker.Tracker;
import com.disney.id.android.tracker.TrackerEventKey;
import com.disney.id.android.utils.ActivityFlagParser;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.android.gms.common.Scopes;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.inmobile.MMEConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt__JobKt;
import org.jivesoftware.smackx.blocking.element.BlockContactsIQ;
import org.jivesoftware.smackx.bookmarks.Bookmarks;
import org.jivesoftware.smackx.delay.packet.DelayInformation;
import org.jivesoftware.smackx.xdatalayout.packet.DataLayout;
import org.json.JSONObject;

/* JADX INFO: compiled from: OneID.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¸\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 ì\u00012\u00020\u0001:\fì\u0001í\u0001î\u0001ï\u0001ð\u0001ñ\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\f\u001a\u00020\n2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0002¢\u0006\u0004\b\f\u0010\rJa\u0010\u001b\u001a\u00020\n\"\b\b\u0000\u0010\u000f*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ7\u0010$\u001a\u00020#2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b$\u0010%JE\u0010*\u001a\u00020\n2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020&0\u00152\b\b\u0002\u0010'\u001a\u00020#2\b\b\u0002\u0010(\u001a\u00020#2\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\n2\u0006\u0010,\u001a\u00020!H\u0002¢\u0006\u0004\b-\u0010.J;\u00101\u001a\u00020\n2\u0006\u0010/\u001a\u00020\t2\b\u00100\u001a\u0004\u0018\u00010!2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020&0\u00152\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\nH\u0002¢\u0006\u0004\b3\u00104J\u0017\u00108\u001a\u00020\n2\u0006\u00105\u001a\u00020#H\u0000¢\u0006\u0004\b6\u00107J7\u0010>\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u000f2\f\u0010:\u001a\b\u0012\u0004\u0012\u00028\u0000092\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010;\u001a\u00020#H\u0000¢\u0006\u0004\b<\u0010=J#\u0010B\u001a\u00020?2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010;\u001a\u00020#H\u0000¢\u0006\u0004\b@\u0010AJ\r\u0010C\u001a\u00020#¢\u0006\u0004\bC\u0010DJ\r\u0010E\u001a\u00020!¢\u0006\u0004\bE\u0010FJ#\u0010J\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010G\u001a\u0004\u0018\u00010!H\u0000¢\u0006\u0004\bH\u0010IJ1\u0010K\u001a\u00020\n2\u0006\u0010/\u001a\u00020\t2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020&0\u00152\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\bK\u0010LJ1\u0010M\u001a\u00020\n2\u0006\u0010/\u001a\u00020\t2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020&0\u00152\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\bM\u0010LJ\u001b\u0010N\u001a\u00020\n2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\bN\u0010OJ\r\u0010P\u001a\u00020#¢\u0006\u0004\bP\u0010DJ\u001d\u0010Q\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\bQ\u0010RJE\u0010Q\u001a\u00020\n2\u0006\u0010/\u001a\u00020\t2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020&0\u00152\b\b\u0002\u0010'\u001a\u00020#2\b\b\u0002\u0010(\u001a\u00020#2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\bQ\u0010SJ3\u0010V\u001a\u00020\n2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020T0\u00152\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010U\u001a\u00020#H\u0007¢\u0006\u0004\bV\u0010WJ1\u0010Y\u001a\u00020\n2\u0006\u0010/\u001a\u00020\t2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020X0\u00152\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\bY\u0010LJ1\u0010Z\u001a\u00020\n2\u0006\u0010/\u001a\u00020\t2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020&0\u00152\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\bZ\u0010LR\"\u0010\\\u001a\u00020[8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010c\u001a\u00020b8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010j\u001a\u00020i8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\"\u0010q\u001a\u00020p8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\"\u0010x\u001a\u00020w8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R'\u0010\u007f\u001a\u00020~8\u0000@\u0000X\u0081.¢\u0006\u0017\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R*\u0010\u0086\u0001\u001a\u00030\u0085\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R*\u0010\u008d\u0001\u001a\u00030\u008c\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R*\u0010\u0094\u0001\u001a\u00030\u0093\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001R,\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u009a\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001\"\u0006\b\u009f\u0001\u0010 \u0001R*\u0010¢\u0001\u001a\u00030¡\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b¢\u0001\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001R*\u0010©\u0001\u001a\u00030¨\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0006\b\u00ad\u0001\u0010®\u0001R*\u0010°\u0001\u001a\u00030¯\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b°\u0001\u0010±\u0001\u001a\u0006\b²\u0001\u0010³\u0001\"\u0006\b´\u0001\u0010µ\u0001R*\u0010·\u0001\u001a\u00030¶\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b·\u0001\u0010¸\u0001\u001a\u0006\b¹\u0001\u0010º\u0001\"\u0006\b»\u0001\u0010¼\u0001R*\u0010¾\u0001\u001a\u00030½\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b¾\u0001\u0010¿\u0001\u001a\u0006\bÀ\u0001\u0010Á\u0001\"\u0006\bÂ\u0001\u0010Ã\u0001R*\u0010Å\u0001\u001a\u00030Ä\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bÅ\u0001\u0010Æ\u0001\u001a\u0006\bÇ\u0001\u0010È\u0001\"\u0006\bÉ\u0001\u0010Ê\u0001R1\u0010Ì\u0001\u001a\u00030Ë\u00018\u0000@\u0000X\u0081.¢\u0006\u001f\n\u0006\bÌ\u0001\u0010Í\u0001\u0012\u0005\bÒ\u0001\u00104\u001a\u0006\bÎ\u0001\u0010Ï\u0001\"\u0006\bÐ\u0001\u0010Ñ\u0001R*\u0010Ô\u0001\u001a\u00030Ó\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bÔ\u0001\u0010Õ\u0001\u001a\u0006\bÖ\u0001\u0010×\u0001\"\u0006\bØ\u0001\u0010Ù\u0001R\u001c\u0010Û\u0001\u001a\u00070Ú\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÛ\u0001\u0010Ü\u0001R8\u0010ß\u0001\u001a\u0005\u0018\u00010Ý\u00012\n\u0010Þ\u0001\u001a\u0005\u0018\u00010Ý\u00018G@FX\u0086\u000e¢\u0006\u0018\n\u0006\bß\u0001\u0010à\u0001\u001a\u0006\bß\u0001\u0010á\u0001\"\u0006\bâ\u0001\u0010ã\u0001R*\u0010ä\u0001\u001a\u0004\u0018\u00010\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bä\u0001\u0010å\u0001\u001a\u0006\bæ\u0001\u0010ç\u0001\"\u0005\bè\u0001\u0010OR\u001c\u0010ê\u0001\u001a\u00070é\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\bê\u0001\u0010ë\u0001¨\u0006ò\u0001"}, d2 = {"Lcom/disney/id/android/OneID;", "", "Lcom/disney/id/android/dagger/OneIDComponent;", "oneidComponent", "<init>", "(Lcom/disney/id/android/dagger/OneIDComponent;)V", "Lcom/disney/id/android/tracker/TrackerEventKey;", "trackerEventKey", "Lkotlin/Function1;", "Landroid/content/Context;", "", BlockContactsIQ.ELEMENT, "appContext", "(Lcom/disney/id/android/tracker/TrackerEventKey;Lkotlin/jvm/functions/Function1;)V", "Lcom/disney/id/android/OneIDCallbackData;", "T", "context", "Lcom/disney/id/android/lightbox/LightboxWebView$LightboxPage;", DataLayout.ELEMENT, "Lcom/disney/id/android/OptionalConfigs;", "mergedOptionalConfigs", "Lcom/disney/id/android/OneIDCallback;", "callback", "Lcom/disney/id/android/CallbackType;", "callbackType", "Lorg/json/JSONObject;", "params", "launchLightbox", "(Landroid/content/Context;Lcom/disney/id/android/lightbox/LightboxWebView$LightboxPage;Lcom/disney/id/android/OptionalConfigs;Lcom/disney/id/android/tracker/TrackerEventKey;Lcom/disney/id/android/OneIDCallback;Lcom/disney/id/android/CallbackType;Lorg/json/JSONObject;)V", "Lcom/disney/id/android/Guest;", "guest", "Lcom/disney/id/android/NewslettersResult;", "newslettersResult", "", "emailVerificationErrorCode", "", "isSuccess", "(Lcom/disney/id/android/Guest;Lcom/disney/id/android/NewslettersResult;Ljava/lang/String;Lcom/disney/id/android/CallbackType;)Z", "Lcom/disney/id/android/GuestCallbackData;", "fullPayload", "forceRefresh", "optionalConfigs", "getGuestInternal", "(Lcom/disney/id/android/OneIDCallback;ZZLcom/disney/id/android/tracker/TrackerEventKey;Lcom/disney/id/android/OptionalConfigs;)V", "refreshToken", "reloadGuest", "(Ljava/lang/String;)V", "activityContext", "guestEmail", "launchExpiredSessionFlow", "(Landroid/content/Context;Ljava/lang/String;Lcom/disney/id/android/OneIDCallback;Lcom/disney/id/android/OptionalConfigs;)V", "notifyIfMigrationFailed", "()V", DelayInformation.ELEMENT, "startPeriodicWorker$OneID_release", "(Z)V", "startPeriodicWorker", "Ljava/lang/ref/WeakReference;", "weakRef", "disableThrottling", "resolveCallbackWeakReference$OneID_release", "(Ljava/lang/ref/WeakReference;Lcom/disney/id/android/tracker/TrackerEventKey;Z)Ljava/lang/Object;", "resolveCallbackWeakReference", "Lcom/disney/id/android/OneIDError;", "createAndLogMissingGuestError$OneID_release", "(Lcom/disney/id/android/tracker/TrackerEventKey;Z)Lcom/disney/id/android/OneIDError;", "createAndLogMissingGuestError", "isLoggedIn", "()Z", "getSWID", "()Ljava/lang/String;", "conversationId", "launchPPU$OneID_release", "(Lorg/json/JSONObject;Ljava/lang/String;)V", "launchPPU", "launchLogin", "(Landroid/content/Context;Lcom/disney/id/android/OneIDCallback;Lcom/disney/id/android/OptionalConfigs;)V", "launchRegistration", AnalyticsConstants.LOG_OUT, "(Lcom/disney/id/android/OptionalConfigs;)V", AnalyticsConstants.LOW_TRUST_NAME, "getGuest", "(Lcom/disney/id/android/OptionalConfigs;)Lcom/disney/id/android/Guest;", "(Landroid/content/Context;Lcom/disney/id/android/OneIDCallback;ZZLcom/disney/id/android/OptionalConfigs;)V", "Lcom/disney/id/android/TokenCallbackData;", "serverUpdate", "getToken", "(Lcom/disney/id/android/OneIDCallback;Lcom/disney/id/android/OptionalConfigs;Z)V", "Lcom/disney/id/android/UpdateProfileCallbackData;", "launchProfile", "launchReauth", "Lcom/disney/id/android/Connectivity;", AnalyticsConstants.CONNECTIVITY, "Lcom/disney/id/android/Connectivity;", "getConnectivity$OneID_release", "()Lcom/disney/id/android/Connectivity;", "setConnectivity$OneID_release", "(Lcom/disney/id/android/Connectivity;)V", "Lcom/disney/id/android/ConfigHandler;", "configHandler", "Lcom/disney/id/android/ConfigHandler;", "getConfigHandler$OneID_release", "()Lcom/disney/id/android/ConfigHandler;", "setConfigHandler$OneID_release", "(Lcom/disney/id/android/ConfigHandler;)V", "Lcom/disney/id/android/logging/Logger;", "logger", "Lcom/disney/id/android/logging/Logger;", "getLogger$OneID_release", "()Lcom/disney/id/android/logging/Logger;", "setLogger$OneID_release", "(Lcom/disney/id/android/logging/Logger;)V", "Lcom/disney/id/android/SWID;", "swid", "Lcom/disney/id/android/SWID;", "getSwid$OneID_release", "()Lcom/disney/id/android/SWID;", "setSwid$OneID_release", "(Lcom/disney/id/android/SWID;)V", "Lcom/disney/id/android/GuestHandler;", "guestHandler", "Lcom/disney/id/android/GuestHandler;", "getGuestHandler$OneID_release", "()Lcom/disney/id/android/GuestHandler;", "setGuestHandler$OneID_release", "(Lcom/disney/id/android/GuestHandler;)V", "Lcom/disney/id/android/MigrationHandler;", "migrationHandler", "Lcom/disney/id/android/MigrationHandler;", "getMigrationHandler$OneID_release", "()Lcom/disney/id/android/MigrationHandler;", "setMigrationHandler$OneID_release", "(Lcom/disney/id/android/MigrationHandler;)V", "Lcom/disney/id/android/tracker/Tracker;", "tracker", "Lcom/disney/id/android/tracker/Tracker;", "getTracker$OneID_release", "()Lcom/disney/id/android/tracker/Tracker;", "setTracker$OneID_release", "(Lcom/disney/id/android/tracker/Tracker;)V", "Lcom/disney/id/android/Session;", "session", "Lcom/disney/id/android/Session;", "getSession$OneID_release", "()Lcom/disney/id/android/Session;", "setSession$OneID_release", "(Lcom/disney/id/android/Session;)V", "Lcom/disney/id/android/SCALPController;", "scalpController", "Lcom/disney/id/android/SCALPController;", "getScalpController$OneID_release", "()Lcom/disney/id/android/SCALPController;", "setScalpController$OneID_release", "(Lcom/disney/id/android/SCALPController;)V", "Lcom/disney/id/android/lightbox/LightboxWebView;", "oneIDWebView", "Lcom/disney/id/android/lightbox/LightboxWebView;", "getOneIDWebView$OneID_release", "()Lcom/disney/id/android/lightbox/LightboxWebView;", "setOneIDWebView$OneID_release", "(Lcom/disney/id/android/lightbox/LightboxWebView;)V", "Lcom/disney/id/android/lightbox/OneIDWebViewFactory;", "oneIDWebViewFactory", "Lcom/disney/id/android/lightbox/OneIDWebViewFactory;", "getOneIDWebViewFactory$OneID_release", "()Lcom/disney/id/android/lightbox/OneIDWebViewFactory;", "setOneIDWebViewFactory$OneID_release", "(Lcom/disney/id/android/lightbox/OneIDWebViewFactory;)V", "Lcom/disney/id/android/bundler/Bundler;", "bundler", "Lcom/disney/id/android/bundler/Bundler;", "getBundler$OneID_release", "()Lcom/disney/id/android/bundler/Bundler;", "setBundler$OneID_release", "(Lcom/disney/id/android/bundler/Bundler;)V", "Lcom/disney/id/android/services/GCService;", "gcService", "Lcom/disney/id/android/services/GCService;", "getGcService$OneID_release", "()Lcom/disney/id/android/services/GCService;", "setGcService$OneID_release", "(Lcom/disney/id/android/services/GCService;)V", "Lcom/disney/id/android/localdata/LocalStorage;", Bookmarks.ELEMENT, "Lcom/disney/id/android/localdata/LocalStorage;", "getStorage$OneID_release", "()Lcom/disney/id/android/localdata/LocalStorage;", "setStorage$OneID_release", "(Lcom/disney/id/android/localdata/LocalStorage;)V", "Lcom/disney/id/android/localdata/ExposedStorage;", "oneIdStorage", "Lcom/disney/id/android/localdata/ExposedStorage;", "getOneIdStorage$OneID_release", "()Lcom/disney/id/android/localdata/ExposedStorage;", "setOneIdStorage$OneID_release", "(Lcom/disney/id/android/localdata/ExposedStorage;)V", "Lcom/disney/id/android/InitializationCallbackHolder;", "initializationCallbackHolder", "Lcom/disney/id/android/InitializationCallbackHolder;", "getInitializationCallbackHolder$OneID_release", "()Lcom/disney/id/android/InitializationCallbackHolder;", "setInitializationCallbackHolder$OneID_release", "(Lcom/disney/id/android/InitializationCallbackHolder;)V", "Lcom/disney/id/android/HeadlessListenerHolder;", "headlessListenerHolder", "Lcom/disney/id/android/HeadlessListenerHolder;", "getHeadlessListenerHolder$OneID_release", "()Lcom/disney/id/android/HeadlessListenerHolder;", "setHeadlessListenerHolder$OneID_release", "(Lcom/disney/id/android/HeadlessListenerHolder;)V", "getHeadlessListenerHolder$OneID_release$annotations", "Lcom/disney/id/android/SCALPBundle;", "scalpBundleDownloader", "Lcom/disney/id/android/SCALPBundle;", "getScalpBundleDownloader$OneID_release", "()Lcom/disney/id/android/SCALPBundle;", "setScalpBundleDownloader$OneID_release", "(Lcom/disney/id/android/SCALPBundle;)V", "Lcom/disney/id/android/OneID$OneIDSessionOwner;", "sessionOwner", "Lcom/disney/id/android/OneID$OneIDSessionOwner;", "Lcom/disney/id/android/OneIDListener;", "value", "delegate", "Lcom/disney/id/android/OneIDListener;", "()Lcom/disney/id/android/OneIDListener;", "setDelegate", "(Lcom/disney/id/android/OneIDListener;)V", "internalDefaultOptions", "Lcom/disney/id/android/OptionalConfigs;", "getInternalDefaultOptions$OneID_release", "()Lcom/disney/id/android/OptionalConfigs;", "setInternalDefaultOptions$OneID_release", "Lcom/disney/id/android/OneID$OneIDWebViewOwner;", "webViewOwner", "Lcom/disney/id/android/OneID$OneIDWebViewOwner;", "Companion", "Environment", "LogLevel", "OneIDSessionOwner", "OneIDWebViewOwner", "RefreshTokenCallback", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOneID.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OneID.kt\ncom/disney/id/android/OneID\n+ 2 PeriodicWorkRequest.kt\nandroidx/work/PeriodicWorkRequestKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,4484:1\n272#2:4485\n1#3:4486\n32#4,2:4487\n1855#5,2:4489\n*S KotlinDebug\n*F\n+ 1 OneID.kt\ncom/disney/id/android/OneID\n*L\n714#1:4485\n2527#1:4487,2\n3395#1:4489,2\n*E\n"})
public final class OneID {
    private static Context appContext;
    private static OneID instance;

    @Inject
    public Bundler bundler;

    @Inject
    public ConfigHandler configHandler;

    @Inject
    public Connectivity connectivity;
    private OneIDListener delegate;

    @Inject
    public GCService gcService;

    @Inject
    public GuestHandler guestHandler;

    @Inject
    public HeadlessListenerHolder headlessListenerHolder;

    @Inject
    public InitializationCallbackHolder initializationCallbackHolder;
    private OptionalConfigs internalDefaultOptions;

    @Inject
    public Logger logger;

    @Inject
    public MigrationHandler migrationHandler;
    private LightboxWebView oneIDWebView;

    @Inject
    public OneIDWebViewFactory oneIDWebViewFactory;

    @Inject
    public ExposedStorage oneIdStorage;

    @Inject
    public SCALPBundle scalpBundleDownloader;

    @Inject
    public SCALPController scalpController;

    @Inject
    public Session session;
    private final OneIDSessionOwner sessionOwner;

    @Inject
    public LocalStorage storage;

    @Inject
    public SWID swid;

    @Inject
    public Tracker tracker;
    private final OneIDWebViewOwner webViewOwner;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = OneID.class.getSimpleName();
    private static final Lazy<OneIDConfigHandler> configHandler$delegate = LazyKt.lazy(new Function0<OneIDConfigHandler>() { // from class: com.disney.id.android.OneID$Companion$configHandler$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final OneIDConfigHandler invoke() {
            return new OneIDConfigHandler();
        }
    });
    private static final CoroutineScope mainScope = CoroutineScopeKt.CoroutineScope(JobKt__JobKt.Job$default(null, 1, null).plus(Dispatchers.getMain().getImmediate()));
    private static final CoroutineScope ioScope = CoroutineScopeKt.CoroutineScope(JobKt__JobKt.Job$default(null, 1, null).plus(Dispatchers.getIO()));
    private static final CoroutineScope defaultScope = CoroutineScopeKt.CoroutineScope(JobKt__JobKt.Job$default(null, 1, null).plus(Dispatchers.getDefault()));

    /* JADX INFO: compiled from: OneID.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007"}, d2 = {"Lcom/disney/id/android/OneID$RefreshTokenCallback;", "", "onFailure", "", "error", "Lcom/disney/id/android/OneIDError;", "onSuccess", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface RefreshTokenCallback {
        void onFailure(OneIDError error);

        void onSuccess();
    }

    /* JADX INFO: compiled from: OneID.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CallbackType.values().length];
            try {
                iArr[CallbackType.LOGIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CallbackType.PPU.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CallbackType.REGISTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CallbackType.EXPIRED_SESSION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CallbackType.PROFILE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CallbackType.NEWSLETTERS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[CallbackType.EMAIL_VERIFICATION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public OneID(OneIDComponent oneidComponent) {
        Intrinsics.checkNotNullParameter(oneidComponent, "oneidComponent");
        oneidComponent.inject(this);
        this.sessionOwner = new OneIDSessionOwner();
        this.webViewOwner = new OneIDWebViewOwner();
    }

    /* JADX INFO: compiled from: OneID.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/id/android/OneID$Environment;", "", AssuranceConstants.DeeplinkURLKeys.START_URL_QUERY_KEY_ENVIRONMENT, "", "(Ljava/lang/String;ILjava/lang/String;)V", "getEnv", "()Ljava/lang/String;", "QA", "STG", "VAL", "PROD", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum Environment {
        QA("QA"),
        STG("STG"),
        VAL("VAL"),
        PROD("PROD");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String env;

        Environment(String str) {
            this.env = str;
        }

        public final String getEnv() {
            return this.env;
        }
    }

    /* JADX INFO: compiled from: OneID.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/disney/id/android/OneID$LogLevel;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", MMEConstants.ERROR, "WARN", "INFO", "DEBUG", "TRACE", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum LogLevel {
        ERROR(0),
        WARN(1),
        INFO(2),
        DEBUG(3),
        TRACE(4);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final int value;

        LogLevel(int i) {
            this.value = i;
        }
    }

    public final Connectivity getConnectivity$OneID_release() {
        Connectivity connectivity = this.connectivity;
        if (connectivity != null) {
            return connectivity;
        }
        Intrinsics.throwUninitializedPropertyAccessException(AnalyticsConstants.CONNECTIVITY);
        return null;
    }

    public final Logger getLogger$OneID_release() {
        Logger logger = this.logger;
        if (logger != null) {
            return logger;
        }
        Intrinsics.throwUninitializedPropertyAccessException("logger");
        return null;
    }

    public final SWID getSwid$OneID_release() {
        SWID swid = this.swid;
        if (swid != null) {
            return swid;
        }
        Intrinsics.throwUninitializedPropertyAccessException("swid");
        return null;
    }

    public final GuestHandler getGuestHandler$OneID_release() {
        GuestHandler guestHandler = this.guestHandler;
        if (guestHandler != null) {
            return guestHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("guestHandler");
        return null;
    }

    public final MigrationHandler getMigrationHandler$OneID_release() {
        MigrationHandler migrationHandler = this.migrationHandler;
        if (migrationHandler != null) {
            return migrationHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("migrationHandler");
        return null;
    }

    public final Tracker getTracker$OneID_release() {
        Tracker tracker = this.tracker;
        if (tracker != null) {
            return tracker;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tracker");
        return null;
    }

    public final Session getSession$OneID_release() {
        Session session = this.session;
        if (session != null) {
            return session;
        }
        Intrinsics.throwUninitializedPropertyAccessException("session");
        return null;
    }

    public final SCALPController getScalpController$OneID_release() {
        SCALPController sCALPController = this.scalpController;
        if (sCALPController != null) {
            return sCALPController;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scalpController");
        return null;
    }

    /* JADX INFO: renamed from: getOneIDWebView$OneID_release, reason: from getter */
    public final LightboxWebView getOneIDWebView() {
        return this.oneIDWebView;
    }

    public final void setOneIDWebView$OneID_release(LightboxWebView lightboxWebView) {
        this.oneIDWebView = lightboxWebView;
    }

    public final OneIDWebViewFactory getOneIDWebViewFactory$OneID_release() {
        OneIDWebViewFactory oneIDWebViewFactory = this.oneIDWebViewFactory;
        if (oneIDWebViewFactory != null) {
            return oneIDWebViewFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("oneIDWebViewFactory");
        return null;
    }

    public final Bundler getBundler$OneID_release() {
        Bundler bundler = this.bundler;
        if (bundler != null) {
            return bundler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bundler");
        return null;
    }

    public final ExposedStorage getOneIdStorage$OneID_release() {
        ExposedStorage exposedStorage = this.oneIdStorage;
        if (exposedStorage != null) {
            return exposedStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("oneIdStorage");
        return null;
    }

    public final InitializationCallbackHolder getInitializationCallbackHolder$OneID_release() {
        InitializationCallbackHolder initializationCallbackHolder = this.initializationCallbackHolder;
        if (initializationCallbackHolder != null) {
            return initializationCallbackHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("initializationCallbackHolder");
        return null;
    }

    public final HeadlessListenerHolder getHeadlessListenerHolder$OneID_release() {
        HeadlessListenerHolder headlessListenerHolder = this.headlessListenerHolder;
        if (headlessListenerHolder != null) {
            return headlessListenerHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headlessListenerHolder");
        return null;
    }

    public final SCALPBundle getScalpBundleDownloader$OneID_release() {
        SCALPBundle sCALPBundle = this.scalpBundleDownloader;
        if (sCALPBundle != null) {
            return sCALPBundle;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scalpBundleDownloader");
        return null;
    }

    /* JADX INFO: compiled from: OneID.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0015\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0018\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0016\u0010\u0017J?\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u0010\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001c\u0010\u001dR\u001b\u0010 \u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\"\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010&\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b'\u0010%R\u0017\u0010(\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b(\u0010#\u001a\u0004\b)\u0010%R\u001c\u0010+\u001a\n **\u0004\u0018\u00010\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010-\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010,R\u0014\u0010.\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b.\u0010,R\u0014\u0010/\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b/\u0010,R\u0014\u00100\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b0\u0010,R\u0014\u00101\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b1\u0010,R\u0018\u00102\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00104\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00106\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b6\u0010,¨\u00067"}, d2 = {"Lcom/disney/id/android/OneID$Companion;", "", "<init>", "()V", "Lcom/disney/id/android/Config;", ConfigurationDownloader.CONFIG_CACHE_NAME, "", "country", "Lcom/disney/id/android/OneIDListener;", "delegate", "Landroid/content/Context;", "context", "externalRefreshToken", "Lcom/disney/id/android/OneIDStateCallback;", "stateCallback", "", "initialize", "(Lcom/disney/id/android/Config;Ljava/lang/String;Lcom/disney/id/android/OneIDListener;Landroid/content/Context;Ljava/lang/String;Lcom/disney/id/android/OneIDStateCallback;)V", "Lcom/disney/id/android/ConfigHandler;", "getConfigHandler$OneID_release", "()Lcom/disney/id/android/ConfigHandler;", "getConfigHandler", "getAppContext$OneID_release", "()Landroid/content/Context;", "getAppContext", "refreshToken", "(Lcom/disney/id/android/Config;Lcom/disney/id/android/OneIDListener;Landroid/content/Context;Ljava/lang/String;Lcom/disney/id/android/OneIDStateCallback;)V", "Lcom/disney/id/android/OneID;", "shared", "()Lcom/disney/id/android/OneID;", "configHandler$delegate", "Lkotlin/Lazy;", "configHandler", "Lkotlinx/coroutines/CoroutineScope;", "mainScope", "Lkotlinx/coroutines/CoroutineScope;", "getMainScope", "()Lkotlinx/coroutines/CoroutineScope;", "ioScope", "getIoScope", "defaultScope", "getDefaultScope", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "UIVERSION_KEY", "UNID", "UNID_DEPRECATED_REASON", "UNID_DEPRECATED_VALUE", "UNID_REASON", "appContext", "Landroid/content/Context;", "instance", "Lcom/disney/id/android/OneID;", "version", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final ConfigHandler getConfigHandler() {
            return (ConfigHandler) OneID.configHandler$delegate.getValue();
        }

        public final CoroutineScope getMainScope() {
            return OneID.mainScope;
        }

        public final CoroutineScope getIoScope() {
            return OneID.ioScope;
        }

        public final CoroutineScope getDefaultScope() {
            return OneID.defaultScope;
        }

        public final ConfigHandler getConfigHandler$OneID_release() throws NotInitialized {
            if (!getConfigHandler().hasConfig()) {
                throw new NotInitialized("OneID has not been initialized yet. No Config");
            }
            return getConfigHandler();
        }

        public final Context getAppContext$OneID_release() throws NotInitialized {
            Context context = OneID.appContext;
            if (context != null) {
                return context;
            }
            throw new NotInitialized("OneID has not been initialized yet. No Context");
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final synchronized void initialize(Config config, String country, OneIDListener delegate, Context context, String externalRefreshToken, OneIDStateCallback stateCallback) {
            Profile profile;
            Token token$OneID_release;
            try {
                OneID.appContext = context.getApplicationContext();
                getConfigHandler().set(config);
                OneIDDagger.resetComponent();
                OneID oneID = new OneID(OneIDDagger.getComponent());
                OneID.instance = oneID;
                TrackerEventKey trackerEventKeyStartConversationEvent$default = Tracker.DefaultImpls.startConversationEvent$default(oneID.getTracker$OneID_release(), null, EventAction.EVENT_INITIALIZED, oneID.getSwid$OneID_release().get(), null, null, 25, null);
                oneID.getLogger$OneID_release().setLogLevel(config.getLogLevel());
                Companion companion = OneID.INSTANCE;
                BuildersKt__Builders_commonKt.launch$default(companion.getMainScope(), null, null, new OneID$Companion$initialize$2$1(config, oneID, null), 3, null);
                oneID.setDelegate(delegate);
                oneID.getInitializationCallbackHolder$OneID_release().setStateCallback(stateCallback);
                oneID.getInitializationCallbackHolder$OneID_release().reportState(OneIDState.Initializing);
                oneID.getInitializationCallbackHolder$OneID_release().setTrackerEventKey(trackerEventKeyStartConversationEvent$default);
                oneID.getSession$OneID_release().setOwner(oneID.sessionOwner);
                if (externalRefreshToken != null && externalRefreshToken.length() != 0) {
                    oneID.reloadGuest(externalRefreshToken);
                } else {
                    oneID.getSession$OneID_release().loadGuestFromStorage(trackerEventKeyStartConversationEvent$default);
                    oneID.notifyIfMigrationFailed();
                }
                oneID.getScalpController$OneID_release().setAssertedCountry(country);
                String string$default = ExposedStorage.DefaultImpls.getString$default(oneID.getOneIdStorage$OneID_release(), "uiVersion", null, 2, null);
                if (string$default != null) {
                    oneID.getScalpController$OneID_release().setUiVersion(string$default);
                }
                if (oneID.getScalpController$OneID_release().getUiVersion() == null) {
                    ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                    Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
                    SCALPController scalpController$OneID_release = oneID.getScalpController$OneID_release();
                    Bundle bundle = applicationInfo.metaData;
                    scalpController$OneID_release.setUiVersion(bundle != null ? bundle.getString("forceUIVersion") : null);
                }
                if (oneID.getScalpController$OneID_release().getUiVersion() != null) {
                    Logger logger$OneID_release = oneID.getLogger$OneID_release();
                    String str = OneID.TAG;
                    Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
                    Logger.DefaultImpls.e$default(logger$OneID_release, str, "UI version has been overridden. \nPlease remove forceUIVersion metadata before shipping your app. \nforceUIVersion metadata can be found in app manifest xml.", null, 4, null);
                }
                oneID.getTracker$OneID_release().launchCheck(oneID.getScalpController$OneID_release().getUiVersion());
                LightboxWebView oneIDWebView = oneID.getOneIDWebView();
                if (oneIDWebView != null) {
                    oneIDWebView.setOwner(oneID.webViewOwner);
                }
                Logger logger$OneID_release2 = oneID.getLogger$OneID_release();
                String str2 = OneID.TAG;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$cp(...)");
                Logger.DefaultImpls.i$default(logger$OneID_release2, str2, "OneID SDK version: 4.12.5 250431538", null, 4, null);
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                Guest guest = oneID.getGuestHandler$OneID_release().get();
                if (guest != null && (token$OneID_release = guest.getToken$OneID_release()) != null && token$OneID_release.getRefreshToken() != null && oneID.getSession$OneID_release().refreshTokenExpired(trackerEventKeyStartConversationEvent$default)) {
                    oneID.getInitializationCallbackHolder$OneID_release().setCurrentState(OneIDState.Renewing);
                    Profile profile2 = guest.getProfile();
                    String email = profile2 != null ? profile2.getEmail() : null;
                    Session.DefaultImpls.end$default(oneID.getSession$OneID_release(), null, null, 3, null);
                    booleanRef.element = true;
                    BuildersKt__Builders_commonKt.launch$default(companion.getIoScope(), null, null, new OneID$Companion$initialize$2$4$1(oneID, trackerEventKeyStartConversationEvent$default, context, email, delegate, booleanRef, null), 3, null);
                }
                Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                booleanRef2.element = true;
                String ageBand = (guest == null || (profile = guest.getProfile()) == null) ? null : profile.getAgeBand();
                String strHasCachedMobileConfig = oneID.getScalpController$OneID_release().hasCachedMobileConfig(ageBand, oneID.getScalpController$OneID_release().getUiVersion());
                if (strHasCachedMobileConfig != null) {
                    TrackerEventKey trackerEventKeyStartTransactionEvent$default = Tracker.DefaultImpls.startTransactionEvent$default(oneID.getTracker$OneID_release(), trackerEventKeyStartConversationEvent$default.getId(), EventAction.LOG_GET_CONFIG_CACHED, oneID.getSwid$OneID_release().get(), null, null, 24, null);
                    oneID.getScalpController$OneID_release().loadFromCache(strHasCachedMobileConfig, ageBand);
                    BuildersKt__Builders_commonKt.launch$default(companion.getIoScope(), null, null, new OneID$Companion$initialize$2$5(oneID, trackerEventKeyStartTransactionEvent$default, trackerEventKeyStartConversationEvent$default, booleanRef2, null), 3, null);
                } else if (!booleanRef.element) {
                    BuildersKt__Builders_commonKt.launch$default(companion.getIoScope(), null, null, new OneID$Companion$initialize$2$6(oneID, trackerEventKeyStartConversationEvent$default, booleanRef2, null), 3, null);
                } else {
                    oneID.startPeriodicWorker$OneID_release(booleanRef2.element);
                }
                Logger logger$OneID_release3 = oneID.getLogger$OneID_release();
                String str3 = OneID.TAG;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$cp(...)");
                Logger.DefaultImpls.i$default(logger$OneID_release3, str3, "OneID initialization COMPLETE, config/bundle retrieval may still be in progress, Guest login status is: " + (oneID.getSession$OneID_release().isLoggedIn() ? "LOGGED-IN" : "NOT logged-in."), null, 4, null);
            } catch (Throwable th) {
                throw th;
            }
        }

        public static /* synthetic */ void initialize$default(Companion companion, Config config, OneIDListener oneIDListener, Context context, String str, OneIDStateCallback oneIDStateCallback, int i, Object obj) throws InterruptedException {
            if ((i & 8) != 0) {
                str = null;
            }
            if ((i & 16) != 0) {
                oneIDStateCallback = null;
            }
            companion.initialize(config, oneIDListener, context, str, oneIDStateCallback);
        }

        @JvmStatic
        @JvmOverloads
        public final void initialize(Config config, OneIDListener delegate, Context context, String refreshToken, OneIDStateCallback stateCallback) throws InterruptedException {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            Intrinsics.checkNotNullParameter(context, "context");
            BuildersKt.runBlocking(getDefaultScope().getCoroutineContext(), new OneID$Companion$initialize$3(config, delegate, context, refreshToken, stateCallback, null));
        }

        @JvmStatic
        public final OneID shared() throws NotInitialized {
            OneID oneID = OneID.instance;
            if (oneID != null) {
                return oneID;
            }
            throw new NotInitialized("OneID has not been initialized yet. No Instance");
        }
    }

    static /* synthetic */ void appContext$default(OneID oneID, TrackerEventKey trackerEventKey, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            trackerEventKey = null;
        }
        oneID.appContext(trackerEventKey, function1);
    }

    private final void appContext(TrackerEventKey trackerEventKey, Function1<? super Context, Unit> block) {
        Context context = appContext;
        if (context != null) {
            block.invoke(context);
            return;
        }
        Logger logger$OneID_release = getLogger$OneID_release();
        String TAG2 = TAG;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        Logger.DefaultImpls.wtf$default(logger$OneID_release, TAG2, "No appContext", null, 4, null);
        if (trackerEventKey != null) {
            Tracker.DefaultImpls.finishEvent$default(getTracker$OneID_release(), trackerEventKey, true, null, "CLIENT_FAILURE", "missing(appContext)", false, 36, null);
        }
    }

    public final void startPeriodicWorker$OneID_release(boolean delay) {
        Constraints constraintsBuild = new Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build();
        TimeUnit timeUnit = TimeUnit.MINUTES;
        PeriodicWorkRequest.Builder constraints = new PeriodicWorkRequest.Builder((Class<? extends ListenableWorker>) PeriodicSCALPBundlerWorker.class, 15L, timeUnit).setConstraints(constraintsBuild);
        if (delay) {
            constraints.setInitialDelay(15L, timeUnit);
        }
        final PeriodicWorkRequest periodicWorkRequestBuild = constraints.build();
        appContext$default(this, null, new Function1<Context, Unit>() { // from class: com.disney.id.android.OneID$startPeriodicWorker$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Context context) {
                invoke2(context);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Context it) {
                Intrinsics.checkNotNullParameter(it, "it");
                WorkManager.getInstance(it).enqueueUniquePeriodicWork("com.oneid.scalpPeriodicWorker", ExistingPeriodicWorkPolicy.REPLACE, periodicWorkRequestBuild);
            }
        }, 1, null);
    }

    public final <T> T resolveCallbackWeakReference$OneID_release(WeakReference<T> weakRef, TrackerEventKey trackerEventKey, boolean disableThrottling) {
        Intrinsics.checkNotNullParameter(weakRef, "weakRef");
        Intrinsics.checkNotNullParameter(trackerEventKey, "trackerEventKey");
        T t = weakRef.get();
        if (t == null) {
            Logger logger$OneID_release = getLogger$OneID_release();
            String TAG2 = TAG;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            logger$OneID_release.w(TAG2, "Callback missing", new Throwable());
            getTracker$OneID_release().finishEvent(trackerEventKey, false, "WEAK_REFERENCE_MISSING", "FAILURE_BY_DESIGN", "missing(Callback)", disableThrottling);
        }
        return t;
    }

    public static /* synthetic */ OneIDError createAndLogMissingGuestError$OneID_release$default(OneID oneID, TrackerEventKey trackerEventKey, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return oneID.createAndLogMissingGuestError$OneID_release(trackerEventKey, z);
    }

    public final OneIDError createAndLogMissingGuestError$OneID_release(TrackerEventKey trackerEventKey, boolean disableThrottling) {
        Logger logger$OneID_release = getLogger$OneID_release();
        String TAG2 = TAG;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        logger$OneID_release.wtf(TAG2, "Guest Handler not populated with Guest object", new Throwable());
        if (trackerEventKey != null) {
            getTracker$OneID_release().finishEvent(trackerEventKey, true, "GUEST_HANDLER_ERROR", "CLIENT_FAILURE", "missing(guest)", disableThrottling);
        }
        return new OneIDError(OneIDError.GUEST_MISSING, "Guest Handler not populated with Guest object", null, 4, null);
    }

    /* JADX INFO: compiled from: OneID.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R(\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/disney/id/android/OneID$OneIDSessionOwner;", "Lcom/disney/id/android/Session$Owner;", "<init>", "(Lcom/disney/id/android/OneID;)V", "Lorg/json/JSONObject;", "ppuData", "", "conversationId", "", "tokenRefreshSuccess", "(Lorg/json/JSONObject;Ljava/lang/String;)V", "", "", "ppus", "tokenRefreshPPU", "(Ljava/util/List;)V", "Lcom/disney/id/android/OneIDError;", "error", "tokenRefreshFailure", "(Lcom/disney/id/android/OneIDError;)V", "notifyOfLogout", "()V", "", "Lcom/disney/id/android/OneID$RefreshTokenCallback;", "callbackList", "Ljava/util/List;", "getCallbackList", "()Ljava/util/List;", "setCallbackList", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOneID.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OneID.kt\ncom/disney/id/android/OneID$OneIDSessionOwner\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,4484:1\n1#2:4485\n*E\n"})
    private final class OneIDSessionOwner implements Session.Owner {
        private List<RefreshTokenCallback> callbackList;

        public OneIDSessionOwner() {
            List<RefreshTokenCallback> listSynchronizedList = Collections.synchronizedList(new ArrayList());
            Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(...)");
            this.callbackList = listSynchronizedList;
        }

        public final List<RefreshTokenCallback> getCallbackList() {
            return this.callbackList;
        }

        @Override // com.disney.id.android.Session.Owner
        public void tokenRefreshSuccess(JSONObject ppuData, String conversationId) {
            if (ppuData != null) {
                OneID.this.launchPPU$OneID_release(ppuData, conversationId);
            }
            List<RefreshTokenCallback> list = this.callbackList;
            OneID oneID = OneID.this;
            synchronized (list) {
                try {
                    if (!this.callbackList.isEmpty()) {
                        ArrayList arrayList = new ArrayList();
                        for (RefreshTokenCallback refreshTokenCallback : this.callbackList) {
                            refreshTokenCallback.onSuccess();
                            arrayList.add(refreshTokenCallback);
                        }
                        this.callbackList.removeAll(arrayList);
                    } else {
                        OneIDListener delegate = oneID.getDelegate();
                        if (delegate != null) {
                            delegate.onTokenRefreshSuccess();
                            Unit unit = Unit.INSTANCE;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.disney.id.android.Session.Owner
        @Deprecated(level = DeprecationLevel.WARNING, message = "No longer supported as of 4.10", replaceWith = @ReplaceWith(expression = "", imports = {}))
        public void tokenRefreshPPU(List<Object> ppus) {
            Intrinsics.checkNotNullParameter(ppus, "ppus");
            OneID.this.getHeadlessListenerHolder$OneID_release().getHeadlessListener();
        }

        @Override // com.disney.id.android.Session.Owner
        public void tokenRefreshFailure(OneIDError error) {
            List<RefreshTokenCallback> list = this.callbackList;
            OneID oneID = OneID.this;
            synchronized (list) {
                try {
                    if (!this.callbackList.isEmpty()) {
                        ArrayList arrayList = new ArrayList();
                        for (RefreshTokenCallback refreshTokenCallback : this.callbackList) {
                            refreshTokenCallback.onFailure(error);
                            arrayList.add(refreshTokenCallback);
                        }
                        this.callbackList.removeAll(arrayList);
                    } else {
                        OneIDListener delegate = oneID.getDelegate();
                        if (delegate != null) {
                            delegate.onTokenRefreshFailure();
                            Unit unit = Unit.INSTANCE;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.disney.id.android.Session.Owner
        public void notifyOfLogout() {
            OneIDListener delegate = OneID.this.getDelegate();
            if (delegate != null) {
                delegate.onLogout();
            }
        }
    }

    @JvmName(name = "delegate")
    /* JADX INFO: renamed from: delegate, reason: from getter */
    public final OneIDListener getDelegate() {
        return this.delegate;
    }

    public final void setDelegate(OneIDListener oneIDListener) {
        Tracker.DefaultImpls.trackInstantEvent$default(getTracker$OneID_release(), null, false, EventAction.API_SET_DELEGATE, getSwid$OneID_release().get(), null, null, null, null, false, 499, null);
        this.delegate = oneIDListener;
    }

    /* JADX INFO: renamed from: getInternalDefaultOptions$OneID_release, reason: from getter */
    public final OptionalConfigs getInternalDefaultOptions() {
        return this.internalDefaultOptions;
    }

    public final boolean isLoggedIn() {
        boolean zIsLoggedIn = getSession$OneID_release().isLoggedIn();
        Tracker.DefaultImpls.trackInstantEvent$default(getTracker$OneID_release(), null, false, EventAction.API_GET_LOGGED_IN_STATUS, getSwid$OneID_release().get(), null, null, null, null, false, 499, null);
        return zIsLoggedIn;
    }

    public final String getSWID() {
        String str = getSwid$OneID_release().get();
        Tracker.DefaultImpls.trackInstantEvent$default(getTracker$OneID_release(), null, false, EventAction.API_GET_SWID, str, null, null, null, null, false, 499, null);
        return str;
    }

    static /* synthetic */ void launchLightbox$default(OneID oneID, Context context, LightboxWebView.LightboxPage lightboxPage, OptionalConfigs optionalConfigs, TrackerEventKey trackerEventKey, OneIDCallback oneIDCallback, CallbackType callbackType, JSONObject jSONObject, int i, Object obj) {
        if ((i & 4) != 0) {
            optionalConfigs = null;
        }
        if ((i & 64) != 0) {
            jSONObject = null;
        }
        oneID.launchLightbox(context, lightboxPage, optionalConfigs, trackerEventKey, oneIDCallback, callbackType, jSONObject);
    }

    private final <T extends OneIDCallbackData> void launchLightbox(Context context, LightboxWebView.LightboxPage page, OptionalConfigs mergedOptionalConfigs, TrackerEventKey trackerEventKey, OneIDCallback<T> callback, CallbackType callbackType, JSONObject params) {
        if (!getConnectivity$OneID_release().isConnected()) {
            Logger logger$OneID_release = getLogger$OneID_release();
            String TAG2 = TAG;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            Logger.DefaultImpls.w$default(logger$OneID_release, TAG2, "No connectivity when attempting to launch OneID UI", null, 4, null);
            Tracker.DefaultImpls.finishEvent$default(getTracker$OneID_release(), trackerEventKey, false, OneIDError.NO_CONNECTION, "FAILURE_BY_DESIGN", null, false, 48, null);
            OneIDError oneIDError = new OneIDError(OneIDError.NO_CONNECTION, null, null, 6, null);
            switch (WhenMappings.$EnumSwitchMapping$0[callbackType.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                    if (callback != null) {
                        callback.onFailure(new GuestCallbackData(false, oneIDError, null, null, null, null, 60, null));
                    }
                    break;
                case 5:
                    if (callback != null) {
                        callback.onFailure(new UpdateProfileCallbackData(false, oneIDError, null, null, null, Boolean.FALSE, 28, null));
                    }
                    break;
                case 6:
                    if (callback != null) {
                        callback.onFailure(new NewslettersCallbackData(false, oneIDError, null, 4, null));
                    }
                    break;
                case 7:
                    if (callback != null) {
                        callback.onFailure(new EmailVerificationCallbackData(false, oneIDError));
                    }
                    break;
            }
            return;
        }
        if (this.oneIDWebView == null) {
            OneIDWebViewFactory oneIDWebViewFactory$OneID_release = getOneIDWebViewFactory$OneID_release();
            OneIDTrackerEvent event = getTracker$OneID_release().getEvent(trackerEventKey);
            LightboxWebView oneIDWebView = oneIDWebViewFactory$OneID_release.getOneIDWebView(event != null ? event.getConversationId$OneID_release() : null);
            if (oneIDWebView == null) {
                Logger logger$OneID_release2 = getLogger$OneID_release();
                String TAG3 = TAG;
                Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
                Logger.DefaultImpls.e$default(logger$OneID_release2, TAG3, "Unable to get webView", null, 4, null);
                oneIDWebView = null;
            }
            this.oneIDWebView = oneIDWebView;
            if (oneIDWebView == null) {
                OneIDError oneIDError2 = new OneIDError(OneIDError.INVALID_STATE, "Webview not available", null, 4, null);
                switch (WhenMappings.$EnumSwitchMapping$0[callbackType.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                        if (callback != null) {
                            callback.onFailure(new GuestCallbackData(false, oneIDError2, null, null, null, null, 60, null));
                        }
                        break;
                    case 5:
                        if (callback != null) {
                            callback.onFailure(new UpdateProfileCallbackData(false, oneIDError2, null, null, null, Boolean.FALSE, 28, null));
                        }
                        break;
                    case 6:
                        if (callback != null) {
                            callback.onFailure(new NewslettersCallbackData(false, oneIDError2, null, 4, null));
                        }
                        break;
                    case 7:
                        if (callback != null) {
                            callback.onFailure(new EmailVerificationCallbackData(false, oneIDError2));
                        }
                        break;
                }
                return;
            }
            if (oneIDWebView != null) {
                oneIDWebView.setOwner(this.webViewOwner);
            }
            startPeriodicWorker$OneID_release(false);
        }
        if (!LightboxActivity.INSTANCE.isPresenting$OneID_release().compareAndSet(false, true)) {
            Logger logger$OneID_release3 = getLogger$OneID_release();
            String TAG4 = TAG;
            Intrinsics.checkNotNullExpressionValue(TAG4, "TAG");
            Logger.DefaultImpls.w$default(logger$OneID_release3, TAG4, "Lightbox activity/webview still in use. Due to thread timing, ensure any launch API calls are done outside of any callback handlers.", null, 4, null);
            Tracker.DefaultImpls.finishEvent$default(getTracker$OneID_release(), trackerEventKey, false, "LIGHTBOX_ALREADY_IN_USE", "FAILURE_BY_DESIGN", null, false, 48, null);
            OneIDError oneIDError3 = new OneIDError(OneIDError.INVALID_STATE, "Lightbox activity/webview still in use. Due to thread timing, ensure any launch API calls are done outside of any callback handlers.", null, 4, null);
            switch (WhenMappings.$EnumSwitchMapping$0[callbackType.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                    if (callback != null) {
                        callback.onFailure(new GuestCallbackData(false, oneIDError3, null, null, null, null, 60, null));
                    }
                    break;
                case 5:
                    if (callback != null) {
                        callback.onFailure(new UpdateProfileCallbackData(false, oneIDError3, null, null, null, Boolean.FALSE, 28, null));
                    }
                    break;
                case 6:
                    if (callback != null) {
                        callback.onFailure(new NewslettersCallbackData(false, oneIDError3, null, 4, null));
                    }
                    break;
                case 7:
                    if (callback != null) {
                        callback.onFailure(new EmailVerificationCallbackData(false, oneIDError3));
                    }
                    break;
            }
            return;
        }
        this.webViewOwner.setPageLaunchData(trackerEventKey, callback, callbackType);
        if (params != null) {
            page.setInputData(params);
        }
        page.setOptionalConfigs(mergedOptionalConfigs);
        Intent intent = new Intent(context, (Class<?>) LightboxActivity.class);
        intent.putExtra(DataLayout.ELEMENT, page);
        OptionalConfigs optionalConfigs = page.getOptionalConfigs();
        if (optionalConfigs != null) {
            JSONObject jSON$OneID_release = optionalConfigs.toJSON$OneID_release();
            intent.putExtra("optionalConfigs", jSON$OneID_release == null ? jSON$OneID_release.toString() : JSONObjectInstrumentation.toString(jSON$OneID_release));
        }
        intent.putExtra("eventId", trackerEventKey.getId());
        intent.putExtra("actionName", trackerEventKey.getActionName());
        String uiVersion = getScalpController$OneID_release().getUiVersion();
        if (uiVersion != null) {
            intent.putExtra("uiVersion", uiVersion);
        }
        Integer overrideActivityFlagValue = mergedOptionalConfigs != null ? mergedOptionalConfigs.getOverrideActivityFlagValue() : null;
        if (overrideActivityFlagValue != null) {
            intent.addFlags(overrideActivityFlagValue.intValue());
            String activityFlags = new ActivityFlagParser().getActivityFlags(intent.getFlags());
            Logger logger$OneID_release4 = getLogger$OneID_release();
            String TAG5 = TAG;
            Intrinsics.checkNotNullExpressionValue(TAG5, "TAG");
            Logger.DefaultImpls.d$default(logger$OneID_release4, TAG5, "added activity flags " + activityFlags, null, 4, null);
            OneIDTrackerEvent event2 = getTracker$OneID_release().getEvent(trackerEventKey);
            if (event2 != null) {
                OneIDTrackerEvent.appendCodes$OneID_release$default(event2, null, null, "overrideActivityFlags(" + overrideActivityFlagValue + "), flagNames(" + activityFlags + ")", 3, null);
            }
        } else {
            intent.addFlags(268435456);
            Logger logger$OneID_release5 = getLogger$OneID_release();
            String TAG6 = TAG;
            Intrinsics.checkNotNullExpressionValue(TAG6, "TAG");
            Logger.DefaultImpls.d$default(logger$OneID_release5, TAG6, "activity flag new task", null, 4, null);
        }
        context.startActivity(intent);
    }

    public final void launchPPU$OneID_release(JSONObject params, String conversationId) {
        Intrinsics.checkNotNullParameter(params, "params");
        final TrackerEventKey trackerEventKeyStartConversationEvent$default = Tracker.DefaultImpls.startConversationEvent$default(getTracker$OneID_release(), conversationId, EventAction.EVENT_LAUNCH_PPU, getSwid$OneID_release().get(), null, null, 24, null);
        final LightboxWebView.LightboxPage lightboxPage = LightboxWebView.LightboxPage.PPU;
        lightboxPage.setInputData(params);
        appContext(trackerEventKeyStartConversationEvent$default, new Function1<Context, Unit>() { // from class: com.disney.id.android.OneID$launchPPU$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Context context) {
                invoke2(context);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Context it) {
                Intrinsics.checkNotNullParameter(it, "it");
                OneID oneID = this.this$0;
                OneID.launchLightbox$default(oneID, it, lightboxPage, oneID.getInternalDefaultOptions(), trackerEventKeyStartConversationEvent$default, null, CallbackType.PPU, null, 64, null);
            }
        });
    }

    public static /* synthetic */ void launchLogin$default(OneID oneID, Context context, OneIDCallback oneIDCallback, OptionalConfigs optionalConfigs, int i, Object obj) {
        if ((i & 4) != 0) {
            optionalConfigs = null;
        }
        oneID.launchLogin(context, oneIDCallback, optionalConfigs);
    }

    @JvmOverloads
    public final void launchLogin(Context activityContext, OneIDCallback<GuestCallbackData> callback, OptionalConfigs optionalConfigs) {
        OptionalConfigs optionalConfigsMerge$OneID_release;
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        OptionalConfigs optionalConfigs2 = this.internalDefaultOptions;
        OptionalConfigs optionalConfigs3 = (optionalConfigs2 == null || (optionalConfigsMerge$OneID_release = optionalConfigs2.merge$OneID_release(optionalConfigs)) == null) ? optionalConfigs : optionalConfigsMerge$OneID_release;
        TrackerEventKey trackerEventKeyStartConversationEvent$default = Tracker.DefaultImpls.startConversationEvent$default(getTracker$OneID_release(), null, EventAction.API_LAUNCH_LOGIN, getSwid$OneID_release().get(), null, optionalConfigs3, 9, null);
        Session session$OneID_release = getSession$OneID_release();
        OneIDTrackerEvent event = getTracker$OneID_release().getEvent(trackerEventKeyStartConversationEvent$default);
        session$OneID_release.end(optionalConfigs3, event != null ? event.getConversationId$OneID_release() : null);
        launchLightbox$default(this, activityContext, LightboxWebView.LightboxPage.LOGIN, optionalConfigs3, trackerEventKeyStartConversationEvent$default, callback, CallbackType.LOGIN, null, 64, null);
    }

    public static /* synthetic */ void launchRegistration$default(OneID oneID, Context context, OneIDCallback oneIDCallback, OptionalConfigs optionalConfigs, int i, Object obj) {
        if ((i & 4) != 0) {
            optionalConfigs = null;
        }
        oneID.launchRegistration(context, oneIDCallback, optionalConfigs);
    }

    @JvmOverloads
    public final void launchRegistration(Context activityContext, OneIDCallback<GuestCallbackData> callback, OptionalConfigs optionalConfigs) {
        OptionalConfigs optionalConfigsMerge$OneID_release;
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        OptionalConfigs optionalConfigs2 = this.internalDefaultOptions;
        OptionalConfigs optionalConfigs3 = (optionalConfigs2 == null || (optionalConfigsMerge$OneID_release = optionalConfigs2.merge$OneID_release(optionalConfigs)) == null) ? optionalConfigs : optionalConfigsMerge$OneID_release;
        TrackerEventKey trackerEventKeyStartConversationEvent$default = Tracker.DefaultImpls.startConversationEvent$default(getTracker$OneID_release(), null, EventAction.API_LAUNCH_REGISTRATION, getSwid$OneID_release().get(), null, optionalConfigs3, 9, null);
        Session session$OneID_release = getSession$OneID_release();
        OneIDTrackerEvent event = getTracker$OneID_release().getEvent(trackerEventKeyStartConversationEvent$default);
        session$OneID_release.end(optionalConfigs3, event != null ? event.getConversationId$OneID_release() : null);
        launchLightbox$default(this, activityContext, LightboxWebView.LightboxPage.REGISTER, optionalConfigs3, trackerEventKeyStartConversationEvent$default, callback, CallbackType.REGISTER, null, 64, null);
    }

    public static /* synthetic */ void logout$default(OneID oneID, OptionalConfigs optionalConfigs, int i, Object obj) {
        if ((i & 1) != 0) {
            optionalConfigs = null;
        }
        oneID.logout(optionalConfigs);
    }

    @JvmOverloads
    public final void logout(OptionalConfigs optionalConfigs) {
        OptionalConfigs optionalConfigsMerge$OneID_release;
        OptionalConfigs optionalConfigs2 = this.internalDefaultOptions;
        OptionalConfigs optionalConfigs3 = (optionalConfigs2 == null || (optionalConfigsMerge$OneID_release = optionalConfigs2.merge$OneID_release(optionalConfigs)) == null) ? optionalConfigs : optionalConfigsMerge$OneID_release;
        TrackerEventKey trackerEventKeyStartConversationEvent$default = Tracker.DefaultImpls.startConversationEvent$default(getTracker$OneID_release(), null, EventAction.API_LOGOUT, getSwid$OneID_release().get(), null, optionalConfigs3, 9, null);
        Session session$OneID_release = getSession$OneID_release();
        OneIDTrackerEvent event = getTracker$OneID_release().getEvent(trackerEventKeyStartConversationEvent$default);
        session$OneID_release.end(optionalConfigs3, event != null ? event.getConversationId$OneID_release() : null);
        Tracker.DefaultImpls.finishEvent$default(getTracker$OneID_release(), trackerEventKeyStartConversationEvent$default, false, null, null, null, false, 62, null);
    }

    public final boolean isLowTrust() {
        Tracker.DefaultImpls.trackInstantEvent$default(getTracker$OneID_release(), null, false, EventAction.API_GET_TRUST_STATE_STATUS, getSwid$OneID_release().get(), null, null, null, null, false, 499, null);
        return !getSession$OneID_release().highTrust();
    }

    /* JADX INFO: compiled from: OneID.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0080\u0004\u0018\u00002\u00020\u0001:\u0001\u0014B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J0\u0010\u000b\u001a\u00020\u0007\"\b\b\u0000\u0010\f*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u0002H\f\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0013R\u001c\u0010\u0003\u001a\u0010\u0012\u0002\b\u0003\u0018\u00010\u0004R\u00060\u0000R\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/id/android/OneID$OneIDWebViewOwner;", "Lcom/disney/id/android/lightbox/LightboxWebView$WebViewOwner;", "(Lcom/disney/id/android/OneID;)V", "pageLaunchData", "Lcom/disney/id/android/OneID$OneIDWebViewOwner$PageLaunchData;", "Lcom/disney/id/android/OneID;", "lightboxComplete", "", "lightboxData", "Lcom/disney/id/android/LightboxData;", AnalyticsConstants.LOG_OUT, "setPageLaunchData", "T", "Lcom/disney/id/android/OneIDCallbackData;", "trackerEventKey", "Lcom/disney/id/android/tracker/TrackerEventKey;", "callback", "Lcom/disney/id/android/OneIDCallback;", "callbackType", "Lcom/disney/id/android/CallbackType;", "PageLaunchData", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOneID.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OneID.kt\ncom/disney/id/android/OneID$OneIDWebViewOwner\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,4484:1\n1#2:4485\n*E\n"})
    public final class OneIDWebViewOwner implements LightboxWebView.WebViewOwner {
        private PageLaunchData<?> pageLaunchData;

        /* JADX INFO: compiled from: OneID.kt */
        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[CallbackType.values().length];
                try {
                    iArr[CallbackType.PROFILE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[CallbackType.LOGIN.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[CallbackType.PPU.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[CallbackType.REGISTER.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[CallbackType.EXPIRED_SESSION.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[CallbackType.EMAIL_VERIFICATION.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[CallbackType.NEWSLETTERS.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public OneIDWebViewOwner() {
        }

        /* JADX INFO: compiled from: OneID.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B%\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/OneID$OneIDWebViewOwner$PageLaunchData;", "T", "Lcom/disney/id/android/OneIDCallbackData;", "", "trackerEventKey", "Lcom/disney/id/android/tracker/TrackerEventKey;", "callback", "Lcom/disney/id/android/OneIDCallback;", "callbackType", "Lcom/disney/id/android/CallbackType;", "(Lcom/disney/id/android/OneID$OneIDWebViewOwner;Lcom/disney/id/android/tracker/TrackerEventKey;Lcom/disney/id/android/OneIDCallback;Lcom/disney/id/android/CallbackType;)V", "getCallback", "()Lcom/disney/id/android/OneIDCallback;", "getCallbackType", "()Lcom/disney/id/android/CallbackType;", "getTrackerEventKey", "()Lcom/disney/id/android/tracker/TrackerEventKey;", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        private final class PageLaunchData<T extends OneIDCallbackData> {
            private final OneIDCallback<T> callback;
            private final CallbackType callbackType;
            final /* synthetic */ OneIDWebViewOwner this$0;
            private final TrackerEventKey trackerEventKey;

            public PageLaunchData(OneIDWebViewOwner oneIDWebViewOwner, TrackerEventKey trackerEventKey, OneIDCallback<T> oneIDCallback, CallbackType callbackType) {
                Intrinsics.checkNotNullParameter(trackerEventKey, "trackerEventKey");
                Intrinsics.checkNotNullParameter(callbackType, "callbackType");
                this.this$0 = oneIDWebViewOwner;
                this.trackerEventKey = trackerEventKey;
                this.callback = oneIDCallback;
                this.callbackType = callbackType;
            }

            public final TrackerEventKey getTrackerEventKey() {
                return this.trackerEventKey;
            }

            public final OneIDCallback<T> getCallback() {
                return this.callback;
            }

            public final CallbackType getCallbackType() {
                return this.callbackType;
            }
        }

        public final <T extends OneIDCallbackData> void setPageLaunchData(TrackerEventKey trackerEventKey, OneIDCallback<T> callback, CallbackType callbackType) {
            Intrinsics.checkNotNullParameter(trackerEventKey, "trackerEventKey");
            Intrinsics.checkNotNullParameter(callbackType, "callbackType");
            this.pageLaunchData = new PageLaunchData<>(this, trackerEventKey, callback, callbackType);
        }

        @Override // com.disney.id.android.lightbox.LightboxWebView.WebViewOwner
        public void logout() {
            TrackerEventKey trackerEventKey;
            OneIDTrackerEvent event;
            Session session$OneID_release = OneID.this.getSession$OneID_release();
            OptionalConfigs internalDefaultOptions = OneID.this.getInternalDefaultOptions();
            PageLaunchData<?> pageLaunchData = this.pageLaunchData;
            String conversationId$OneID_release = null;
            if (pageLaunchData != null && (trackerEventKey = pageLaunchData.getTrackerEventKey()) != null && (event = OneID.this.getTracker$OneID_release().getEvent(trackerEventKey)) != null) {
                conversationId$OneID_release = event.getConversationId$OneID_release();
            }
            session$OneID_release.end(internalDefaultOptions, conversationId$OneID_release);
        }

        @Override // com.disney.id.android.lightbox.LightboxWebView.WebViewOwner
        public void lightboxComplete(LightboxData lightboxData) {
            OneIDCallback oneIDCallback;
            TrackerEventKey trackerEventKey;
            OneIDTrackerEvent event;
            OneIDError oneIDError;
            TrackerEventKey trackerEventKey2;
            Intrinsics.checkNotNullParameter(lightboxData, "lightboxData");
            if (lightboxData.getCancelled()) {
                if (lightboxData.getDidLogout()) {
                    oneIDError = new OneIDError(OneIDError.USER_LOGGED_OUT, null, null, 6, null);
                } else {
                    oneIDError = new OneIDError(OneIDError.USER_CANCELLED, null, null, 6, null);
                }
                PageLaunchData<?> pageLaunchData = this.pageLaunchData;
                if (pageLaunchData != null && (trackerEventKey2 = pageLaunchData.getTrackerEventKey()) != null) {
                    OneID oneID = OneID.this;
                    if (lightboxData.getDidLogout()) {
                        Tracker.DefaultImpls.finishEvent$default(oneID.getTracker$OneID_release(), trackerEventKey2, false, null, null, "guest(loggedOut)", false, 44, null);
                    } else {
                        Tracker.DefaultImpls.finishEvent$default(oneID.getTracker$OneID_release(), trackerEventKey2, false, null, null, "guest(cancelled)", false, 44, null);
                    }
                }
                PageLaunchData<?> pageLaunchData2 = this.pageLaunchData;
                if (pageLaunchData2 != null) {
                    switch (WhenMappings.$EnumSwitchMapping$0[pageLaunchData2.getCallbackType().ordinal()]) {
                        case 1:
                            OneIDCallback callback = pageLaunchData2.getCallback();
                            oneIDCallback = callback != null ? callback : null;
                            if (oneIDCallback != null) {
                                oneIDCallback.onFailure(new UpdateProfileCallbackData(false, oneIDError, null, null, Boolean.valueOf(lightboxData.getDidReauth()), Boolean.valueOf(lightboxData.getAccountDeleted()), 8, null));
                                return;
                            }
                            return;
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                            OneIDCallback callback2 = pageLaunchData2.getCallback();
                            oneIDCallback = callback2 != null ? callback2 : null;
                            if (oneIDCallback != null) {
                                oneIDCallback.onFailure(new GuestCallbackData(false, oneIDError, null, Boolean.valueOf(lightboxData.getAccountCreated()), null, Boolean.valueOf(lightboxData.getDidReauth()), 16, null));
                                return;
                            }
                            return;
                        case 6:
                            OneIDCallback callback3 = pageLaunchData2.getCallback();
                            oneIDCallback = callback3 != null ? callback3 : null;
                            if (oneIDCallback != null) {
                                oneIDCallback.onFailure(new EmailVerificationCallbackData(false, oneIDError));
                                return;
                            }
                            return;
                        default:
                            return;
                    }
                }
                return;
            }
            Session session$OneID_release = OneID.this.getSession$OneID_release();
            PageLaunchData<?> pageLaunchData3 = this.pageLaunchData;
            session$OneID_release.loadGuestFromStorage(pageLaunchData3 != null ? pageLaunchData3.getTrackerEventKey() : null);
            Guest guest = OneID.this.getGuestHandler$OneID_release().get();
            OneID oneID2 = OneID.this;
            NewslettersResult newslettersResult = lightboxData.getNewslettersResult();
            String emailVerificationErrorCode = lightboxData.getEmailVerificationErrorCode();
            PageLaunchData<?> pageLaunchData4 = this.pageLaunchData;
            boolean zIsSuccess = oneID2.isSuccess(guest, newslettersResult, emailVerificationErrorCode, pageLaunchData4 != null ? pageLaunchData4.getCallbackType() : null);
            PageLaunchData<?> pageLaunchData5 = this.pageLaunchData;
            if (pageLaunchData5 != null && (trackerEventKey = pageLaunchData5.getTrackerEventKey()) != null) {
                Tracker tracker$OneID_release = OneID.this.getTracker$OneID_release();
                if (!zIsSuccess && (event = tracker$OneID_release.getEvent(trackerEventKey)) != null) {
                    event.appendCodes$OneID_release(null, null, "guest(invalid)");
                }
                Tracker.DefaultImpls.finishEvent$default(tracker$OneID_release, trackerEventKey, false, null, null, null, false, 62, null);
            }
            if (zIsSuccess) {
                PageLaunchData<?> pageLaunchData6 = this.pageLaunchData;
                if (pageLaunchData6 != null) {
                    switch (WhenMappings.$EnumSwitchMapping$0[pageLaunchData6.getCallbackType().ordinal()]) {
                        case 1:
                            OneIDCallback callback4 = pageLaunchData6.getCallback();
                            oneIDCallback = callback4 != null ? callback4 : null;
                            if (oneIDCallback != null) {
                                oneIDCallback.onSuccess(new UpdateProfileCallbackData(true, null, guest, lightboxData.getUpdateProfileDelta(), Boolean.valueOf(lightboxData.getDidReauth()), Boolean.valueOf(lightboxData.getAccountDeleted())));
                                return;
                            }
                            return;
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                            OneIDCallback callback5 = pageLaunchData6.getCallback();
                            oneIDCallback = callback5 != null ? callback5 : null;
                            if (oneIDCallback != null) {
                                oneIDCallback.onSuccess(new GuestCallbackData(true, null, guest, Boolean.valueOf(lightboxData.getAccountCreated()), null, Boolean.valueOf(lightboxData.getDidReauth()), 16, null));
                                return;
                            }
                            return;
                        case 6:
                            OneIDCallback callback6 = pageLaunchData6.getCallback();
                            if (callback6 == null) {
                                callback6 = null;
                            }
                            if (callback6 != null) {
                                callback6.onSuccess(new EmailVerificationCallbackData(true, null));
                                return;
                            }
                            return;
                        case 7:
                            OneIDCallback callback7 = pageLaunchData6.getCallback();
                            if (callback7 == null) {
                                callback7 = null;
                            }
                            if (callback7 != null) {
                                callback7.onSuccess(new NewslettersCallbackData(true, null, lightboxData.getNewslettersResult()));
                                return;
                            }
                            return;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                }
                return;
            }
            PageLaunchData<?> pageLaunchData7 = this.pageLaunchData;
            if (pageLaunchData7 != null) {
                OneID oneID3 = OneID.this;
                switch (WhenMappings.$EnumSwitchMapping$0[pageLaunchData7.getCallbackType().ordinal()]) {
                    case 1:
                        OneIDCallback callback8 = pageLaunchData7.getCallback();
                        if (callback8 == null) {
                            callback8 = null;
                        }
                        if (callback8 != null) {
                            PageLaunchData<?> pageLaunchData8 = this.pageLaunchData;
                            callback8.onFailure(new UpdateProfileCallbackData(false, OneID.createAndLogMissingGuestError$OneID_release$default(oneID3, pageLaunchData8 != null ? pageLaunchData8.getTrackerEventKey() : null, false, 2, null), null, null, Boolean.valueOf(lightboxData.getDidReauth()), Boolean.valueOf(lightboxData.getAccountDeleted()), 8, null));
                            return;
                        }
                        return;
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                        OneIDCallback callback9 = pageLaunchData7.getCallback();
                        if (callback9 == null) {
                            callback9 = null;
                        }
                        if (callback9 != null) {
                            PageLaunchData<?> pageLaunchData9 = this.pageLaunchData;
                            callback9.onFailure(new GuestCallbackData(false, OneID.createAndLogMissingGuestError$OneID_release$default(oneID3, pageLaunchData9 != null ? pageLaunchData9.getTrackerEventKey() : null, false, 2, null), null, Boolean.valueOf(lightboxData.getAccountCreated()), null, Boolean.valueOf(lightboxData.getDidReauth()), 16, null));
                            return;
                        }
                        return;
                    case 6:
                        Logger logger$OneID_release = oneID3.getLogger$OneID_release();
                        String str = OneID.TAG;
                        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
                        logger$OneID_release.wtf(str, "Email Verification Error", new Throwable());
                        String emailVerificationErrorCode2 = lightboxData.getEmailVerificationErrorCode();
                        Tracker.DefaultImpls.finishEvent$default(oneID3.getTracker$OneID_release(), pageLaunchData7.getTrackerEventKey(), false, "EMAIL_VERIFY_ERROR", "FAILURE_BY_DESIGN", "errorcode(" + emailVerificationErrorCode2 + ")", false, 32, null);
                        OneIDError oneIDError2 = new OneIDError(OneIDError.EMAIL_VERIFICATION_FAILURE, String.valueOf(emailVerificationErrorCode2), null, 4, null);
                        OneIDCallback callback10 = pageLaunchData7.getCallback();
                        oneIDCallback = callback10 != null ? callback10 : null;
                        if (oneIDCallback != null) {
                            oneIDCallback.onFailure(new EmailVerificationCallbackData(false, oneIDError2));
                            return;
                        }
                        return;
                    case 7:
                        Logger logger$OneID_release2 = oneID3.getLogger$OneID_release();
                        String str2 = OneID.TAG;
                        Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$cp(...)");
                        logger$OneID_release2.wtf(str2, "The client config does not contain the provided promotion id", new Throwable());
                        Tracker.DefaultImpls.finishEvent$default(oneID3.getTracker$OneID_release(), pageLaunchData7.getTrackerEventKey(), false, OneIDError.INVALID_PROMOTION_ID, "FAILURE_BY_DESIGN", "mismatch(promotionid)", false, 32, null);
                        OneIDError oneIDError3 = new OneIDError(OneIDError.INVALID_PROMOTION_ID, "The client config does not contain the provided promotion id", null, 4, null);
                        OneIDCallback callback11 = pageLaunchData7.getCallback();
                        if (callback11 == null) {
                            callback11 = null;
                        }
                        if (callback11 != null) {
                            callback11.onFailure(new NewslettersCallbackData(false, oneIDError3, null));
                            return;
                        }
                        return;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isSuccess(Guest guest, NewslettersResult newslettersResult, String emailVerificationErrorCode, CallbackType callbackType) {
        if (CallbackType.PROFILE == callbackType || CallbackType.LOGIN == callbackType || CallbackType.PPU == callbackType || (CallbackType.REGISTER == callbackType && guest != null)) {
            return true;
        }
        if (CallbackType.NEWSLETTERS != callbackType || newslettersResult == null) {
            return (CallbackType.EMAIL_VERIFICATION == callbackType && emailVerificationErrorCode == null) || CallbackType.EXPIRED_SESSION == callbackType;
        }
        return true;
    }

    public static /* synthetic */ Guest getGuest$default(OneID oneID, OptionalConfigs optionalConfigs, int i, Object obj) {
        if ((i & 1) != 0) {
            optionalConfigs = null;
        }
        return oneID.getGuest(optionalConfigs);
    }

    @JvmOverloads
    public final Guest getGuest(OptionalConfigs optionalConfigs) {
        OptionalConfigs optionalConfigsMerge$OneID_release;
        OptionalConfigs optionalConfigs2 = this.internalDefaultOptions;
        TrackerEventKey trackerEventKeyStartConversationEvent$default = Tracker.DefaultImpls.startConversationEvent$default(getTracker$OneID_release(), null, EventAction.API_GET_GUEST_SYNC, getSwid$OneID_release().get(), null, (optionalConfigs2 == null || (optionalConfigsMerge$OneID_release = optionalConfigs2.merge$OneID_release(optionalConfigs)) == null) ? optionalConfigs : optionalConfigsMerge$OneID_release, 9, null);
        if (!getSession$OneID_release().isLoggedIn()) {
            Logger logger$OneID_release = getLogger$OneID_release();
            String TAG2 = TAG;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            Logger.DefaultImpls.e$default(logger$OneID_release, TAG2, "Attempt to get guest when not logged in", null, 4, null);
            OneIDTrackerEvent event = getTracker$OneID_release().getEvent(trackerEventKeyStartConversationEvent$default);
            if (event != null) {
                event.appendCodes$OneID_release(OneIDError.NOT_LOGGED_IN, "FAILURE_BY_DESIGN", null);
            }
        }
        Guest guest = getGuestHandler$OneID_release().get();
        Tracker.DefaultImpls.finishEvent$default(getTracker$OneID_release(), trackerEventKeyStartConversationEvent$default, false, null, null, null, false, 62, null);
        return guest;
    }

    public static /* synthetic */ void getGuest$default(OneID oneID, Context context, OneIDCallback oneIDCallback, boolean z, boolean z2, OptionalConfigs optionalConfigs, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        if ((i & 16) != 0) {
            optionalConfigs = null;
        }
        oneID.getGuest(context, oneIDCallback, z, z2, optionalConfigs);
    }

    @JvmOverloads
    public final void getGuest(Context activityContext, OneIDCallback<GuestCallbackData> callback, boolean fullPayload, boolean forceRefresh, OptionalConfigs optionalConfigs) {
        OptionalConfigs optionalConfigsMerge$OneID_release;
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        OptionalConfigs optionalConfigs2 = this.internalDefaultOptions;
        OptionalConfigs optionalConfigs3 = (optionalConfigs2 == null || (optionalConfigsMerge$OneID_release = optionalConfigs2.merge$OneID_release(optionalConfigs)) == null) ? optionalConfigs : optionalConfigsMerge$OneID_release;
        final TrackerEventKey trackerEventKeyStartConversationEvent$default = Tracker.DefaultImpls.startConversationEvent$default(getTracker$OneID_release(), null, EventAction.API_GET_GUEST, getSwid$OneID_release().get(), null, optionalConfigs3, 9, null);
        final boolean z = fullPayload || forceRefresh;
        final WeakReference weakReference = new WeakReference(callback);
        getGuestInternal(new OneIDCallback<GuestCallbackData>() { // from class: com.disney.id.android.OneID$getGuest$innerCallback$1
            @Override // com.disney.id.android.OneIDCallback
            public void onSuccess(GuestCallbackData data) {
                Intrinsics.checkNotNullParameter(data, "data");
                OneIDCallback oneIDCallback = (OneIDCallback) this.this$0.resolveCallbackWeakReference$OneID_release(weakReference, trackerEventKeyStartConversationEvent$default, z);
                if (oneIDCallback != null) {
                    OneID oneID = this.this$0;
                    TrackerEventKey trackerEventKey = trackerEventKeyStartConversationEvent$default;
                    boolean z2 = z;
                    Logger logger$OneID_release = oneID.getLogger$OneID_release();
                    String str = OneID.TAG;
                    Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
                    Logger.DefaultImpls.d$default(logger$OneID_release, str, "getGuest succeeded; invoking success callback", null, 4, null);
                    Tracker.DefaultImpls.finishEvent$default(oneID.getTracker$OneID_release(), trackerEventKey, false, null, null, null, z2, 30, null);
                    oneIDCallback.onSuccess(data);
                }
            }

            @Override // com.disney.id.android.OneIDCallback
            public void onFailure(GuestCallbackData data) {
                Intrinsics.checkNotNullParameter(data, "data");
                OneIDCallback oneIDCallback = (OneIDCallback) this.this$0.resolveCallbackWeakReference$OneID_release(weakReference, trackerEventKeyStartConversationEvent$default, z);
                if (oneIDCallback != null) {
                    OneID oneID = this.this$0;
                    TrackerEventKey trackerEventKey = trackerEventKeyStartConversationEvent$default;
                    boolean z2 = z;
                    Logger logger$OneID_release = oneID.getLogger$OneID_release();
                    String str = OneID.TAG;
                    Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
                    Logger.DefaultImpls.d$default(logger$OneID_release, str, "getGuest failed; invoking failure callback", null, 4, null);
                    Tracker.DefaultImpls.finishEvent$default(oneID.getTracker$OneID_release(), trackerEventKey, false, null, null, null, z2, 30, null);
                    oneIDCallback.onFailure(data);
                }
            }
        }, fullPayload, forceRefresh, trackerEventKeyStartConversationEvent$default, optionalConfigs3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00c4, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r8 != null ? r8.getPayload() : null, "full") == false) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void getGuestInternal(final OneIDCallback<GuestCallbackData> callback, boolean fullPayload, boolean forceRefresh, final TrackerEventKey trackerEventKey, OptionalConfigs optionalConfigs) {
        OneIDTrackerEvent event = getTracker$OneID_release().getEvent(trackerEventKey);
        final boolean z = true;
        if (event != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("fullPayloadRequested(%b)", Arrays.copyOf(new Object[]{Boolean.valueOf(fullPayload)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            event.appendCodes$OneID_release(null, null, str);
            String str2 = String.format("forceRefreshRequested(%b)", Arrays.copyOf(new Object[]{Boolean.valueOf(forceRefresh)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            event.appendCodes$OneID_release(null, null, str2);
        }
        if (!fullPayload && !forceRefresh) {
            z = false;
        }
        if (!getSession$OneID_release().isLoggedIn()) {
            Logger logger$OneID_release = getLogger$OneID_release();
            String TAG2 = TAG;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            Logger.DefaultImpls.e$default(logger$OneID_release, TAG2, "Attempt to get guest when not logged in", null, 4, null);
            OneIDTrackerEvent event2 = getTracker$OneID_release().getEvent(trackerEventKey);
            if (event2 != null) {
                OneIDTrackerEvent.appendCodes$OneID_release$default(event2, OneIDError.NOT_LOGGED_IN, "FAILURE_BY_DESIGN", null, 4, null);
            }
            Object[] objArr = 0 == true ? 1 : 0;
            Object[] objArr2 = 0 == true ? 1 : 0;
            callback.onFailure(new GuestCallbackData(false, new OneIDError(OneIDError.NOT_LOGGED_IN, null, null, 6, null), objArr2, null, objArr, null, 60, null));
            return;
        }
        Guest guest = getGuestHandler$OneID_release().get();
        Session.ResultCallback resultCallback = new Session.ResultCallback() { // from class: com.disney.id.android.OneID$getGuestInternal$refreshGuestCallback$1
            @Override // com.disney.id.android.Session.ResultCallback
            public void onSuccess() {
                Guest guest2 = this.this$0.getGuestHandler$OneID_release().get();
                if (guest2 != null) {
                    OneID oneID = this.this$0;
                    OneIDCallback<GuestCallbackData> oneIDCallback = callback;
                    Logger logger$OneID_release2 = oneID.getLogger$OneID_release();
                    String str3 = OneID.TAG;
                    Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$cp(...)");
                    Logger.DefaultImpls.d$default(logger$OneID_release2, str3, "getGuestInternal succeeded; invoking success callback", null, 4, null);
                    oneIDCallback.onSuccess(new GuestCallbackData(true, null, guest2, null, null, null, 56, null));
                    return;
                }
                callback.onFailure(new GuestCallbackData(false, this.this$0.createAndLogMissingGuestError$OneID_release(trackerEventKey, z), null, null, null, null, 60, null));
            }

            @Override // com.disney.id.android.Session.ResultCallback
            public void onFailure(OneIDError error) {
                OneIDTrackerEvent event3;
                Intrinsics.checkNotNullParameter(error, "error");
                Logger logger$OneID_release2 = this.this$0.getLogger$OneID_release();
                String str3 = OneID.TAG;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$cp(...)");
                Logger.DefaultImpls.d$default(logger$OneID_release2, str3, "getGuestInternal failed; invoking failure callback", null, 4, null);
                Throwable throwable = error.getThrowable();
                if (Intrinsics.areEqual(throwable != null ? throwable.getLocalizedMessage() : null, "timeout") && (event3 = this.this$0.getTracker$OneID_release().getEvent(trackerEventKey)) != null) {
                    event3.appendCodes$OneID_release(null, OneIDError.TIMED_OUT, null);
                }
                callback.onFailure(new GuestCallbackData(false, error, null, null, null, null, 60, null));
            }
        };
        if (!forceRefresh && !getSession$OneID_release().shouldGuestBeRefreshed(trackerEventKey)) {
            if (fullPayload) {
            }
            OneIDTrackerEvent event3 = getTracker$OneID_release().getEvent(trackerEventKey);
            if (event3 != null) {
                OneIDTrackerEvent.appendCodes$OneID_release$default(event3, null, null, "localCopyReturned(true)", 3, null);
            }
            callback.onSuccess(new GuestCallbackData(true, null, guest, null, null, null, 56, null));
            return;
        }
        OneIDTrackerEvent event4 = getTracker$OneID_release().getEvent(trackerEventKey);
        if (event4 != null) {
            OneIDTrackerEvent.appendCodes$OneID_release$default(event4, null, null, "localCopyReturned(false)", 3, null);
        }
        Session session$OneID_release = getSession$OneID_release();
        OneIDTrackerEvent event5 = getTracker$OneID_release().getEvent(trackerEventKey);
        session$OneID_release.refreshGuest(resultCallback, optionalConfigs, event5 != null ? event5.getConversationId$OneID_release() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reloadGuest(String refreshToken) {
        final TrackerEventKey trackerEventKeyStartConversationEvent$default = Tracker.DefaultImpls.startConversationEvent$default(getTracker$OneID_release(), null, EventAction.LOG_EXTERNAL_REFRESH, getSwid$OneID_release().get(), null, null, 25, null);
        OneIDTrackerEvent event = getTracker$OneID_release().getEvent(trackerEventKeyStartConversationEvent$default);
        String conversationId$OneID_release = event != null ? event.getConversationId$OneID_release() : null;
        getGuestHandler$OneID_release().setExternalRefreshToken(refreshToken);
        Session.DefaultImpls.end$default(getSession$OneID_release(), null, conversationId$OneID_release, 1, null);
        this.sessionOwner.getCallbackList().add(new RefreshTokenCallback() { // from class: com.disney.id.android.OneID$reloadGuest$refreshTokenCallback$1
            @Override // com.disney.id.android.OneID.RefreshTokenCallback
            public void onSuccess() {
                JsonObject asJsonObject;
                JsonElement jsonElement;
                String asString;
                final OneID oneID = this.this$0;
                final TrackerEventKey trackerEventKey = trackerEventKeyStartConversationEvent$default;
                Session.ResultCallback resultCallback = new Session.ResultCallback() { // from class: com.disney.id.android.OneID$reloadGuest$refreshTokenCallback$1$onSuccess$refreshGuestCallback$1
                    @Override // com.disney.id.android.Session.ResultCallback
                    public void onSuccess() {
                        Logger logger$OneID_release = oneID.getLogger$OneID_release();
                        String str = OneID.TAG;
                        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
                        Logger.DefaultImpls.d$default(logger$OneID_release, str, "getGuest completed successfully", null, 4, null);
                        oneID.getGuestHandler$OneID_release().clearTransientValues();
                        OneIDListener delegate = oneID.getDelegate();
                        if (delegate != null) {
                            delegate.onTokenRefreshSuccess();
                        }
                        Tracker.DefaultImpls.finishEvent$default(oneID.getTracker$OneID_release(), trackerEventKey, false, null, null, null, false, 62, null);
                    }

                    @Override // com.disney.id.android.Session.ResultCallback
                    public void onFailure(OneIDError error) {
                        Intrinsics.checkNotNullParameter(error, "error");
                        Logger logger$OneID_release = oneID.getLogger$OneID_release();
                        String str = OneID.TAG;
                        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
                        Logger.DefaultImpls.d$default(logger$OneID_release, str, "getGuest failed", null, 4, null);
                        oneID.getGuestHandler$OneID_release().clearTransientValues();
                        OneIDListener delegate = oneID.getDelegate();
                        if (delegate != null) {
                            delegate.onTokenRefreshFailure();
                        }
                        OneIDTrackerEvent event2 = oneID.getTracker$OneID_release().getEvent(trackerEventKey);
                        if (event2 != null) {
                            event2.appendCodes$OneID_release(error.getCode(), "SERVICE_INTERACTION_ERROR", null);
                        }
                        Tracker.DefaultImpls.finishEvent$default(oneID.getTracker$OneID_release(), trackerEventKey, false, null, null, null, false, 62, null);
                    }
                };
                JsonElement transientToken = this.this$0.getGuestHandler$OneID_release().getTransientToken();
                if (transientToken != null && (asJsonObject = transientToken.getAsJsonObject()) != null && (jsonElement = asJsonObject.get("swid")) != null && (asString = jsonElement.getAsString()) != null) {
                    OneID oneID2 = this.this$0;
                    TrackerEventKey trackerEventKey2 = trackerEventKeyStartConversationEvent$default;
                    oneID2.getSwid$OneID_release().set(asString);
                    Session session$OneID_release = oneID2.getSession$OneID_release();
                    OneIDTrackerEvent event2 = oneID2.getTracker$OneID_release().getEvent(trackerEventKey2);
                    session$OneID_release.refreshGuest(resultCallback, null, event2 != null ? event2.getConversationId$OneID_release() : null);
                    return;
                }
                OneID oneID3 = this.this$0;
                TrackerEventKey trackerEventKey3 = trackerEventKeyStartConversationEvent$default;
                Logger logger$OneID_release = oneID3.getLogger$OneID_release();
                String str = OneID.TAG;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
                Logger.DefaultImpls.d$default(logger$OneID_release, str, "Unable to extract swid from refreshToken callback", null, 4, null);
                oneID3.getGuestHandler$OneID_release().clearTransientValues();
                OneIDListener delegate = oneID3.getDelegate();
                if (delegate != null) {
                    delegate.onTokenRefreshFailure();
                }
                OneIDTrackerEvent event3 = oneID3.getTracker$OneID_release().getEvent(trackerEventKey3);
                if (event3 != null) {
                    event3.appendCodes$OneID_release(null, OneIDError.UNKNOWN, null);
                }
                Tracker.DefaultImpls.finishEvent$default(oneID3.getTracker$OneID_release(), trackerEventKey3, false, null, null, null, false, 62, null);
            }

            @Override // com.disney.id.android.OneID.RefreshTokenCallback
            public void onFailure(OneIDError error) {
                Logger logger$OneID_release = this.this$0.getLogger$OneID_release();
                String str = OneID.TAG;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
                Logger.DefaultImpls.w$default(logger$OneID_release, str, "refreshToken with externalToken failed", null, 4, null);
                this.this$0.getGuestHandler$OneID_release().clearTransientValues();
                OneIDListener delegate = this.this$0.getDelegate();
                if (delegate != null) {
                    delegate.onTokenRefreshFailure();
                }
                OneIDTrackerEvent event2 = this.this$0.getTracker$OneID_release().getEvent(trackerEventKeyStartConversationEvent$default);
                if (event2 != null) {
                    event2.appendCodes$OneID_release(error != null ? error.getCode() : null, "SERVICE_INTERACTION_ERROR", null);
                }
                Tracker.DefaultImpls.finishEvent$default(this.this$0.getTracker$OneID_release(), trackerEventKeyStartConversationEvent$default, false, null, null, null, false, 62, null);
            }
        });
        getSession$OneID_release().scheduleTokenRefresh(0L, conversationId$OneID_release, "source(reloadGuest)");
    }

    public static /* synthetic */ void getToken$default(OneID oneID, OneIDCallback oneIDCallback, OptionalConfigs optionalConfigs, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            optionalConfigs = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        oneID.getToken(oneIDCallback, optionalConfigs, z);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r18v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @kotlin.jvm.JvmOverloads
    public final void getToken(com.disney.id.android.OneIDCallback<com.disney.id.android.TokenCallbackData> r27, com.disney.id.android.OptionalConfigs r28, boolean r29) {
        /*
            Method dump skipped, instruction units count: 393
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.OneID.getToken(com.disney.id.android.OneIDCallback, com.disney.id.android.OptionalConfigs, boolean):void");
    }

    public static /* synthetic */ void launchProfile$default(OneID oneID, Context context, OneIDCallback oneIDCallback, OptionalConfigs optionalConfigs, int i, Object obj) {
        if ((i & 4) != 0) {
            optionalConfigs = null;
        }
        oneID.launchProfile(context, oneIDCallback, optionalConfigs);
    }

    @JvmOverloads
    public final void launchProfile(Context activityContext, OneIDCallback<UpdateProfileCallbackData> callback, OptionalConfigs optionalConfigs) {
        OptionalConfigs optionalConfigsMerge$OneID_release;
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        OptionalConfigs optionalConfigs2 = this.internalDefaultOptions;
        OptionalConfigs optionalConfigs3 = optionalConfigs;
        if (optionalConfigs2 != null && (optionalConfigsMerge$OneID_release = optionalConfigs2.merge$OneID_release(optionalConfigs3)) != null) {
            optionalConfigs3 = optionalConfigsMerge$OneID_release;
        }
        TrackerEventKey trackerEventKeyStartConversationEvent$default = Tracker.DefaultImpls.startConversationEvent$default(getTracker$OneID_release(), null, EventAction.API_LAUNCH_PROFILE, getSwid$OneID_release().get(), null, optionalConfigs3, 9, null);
        if (!getSession$OneID_release().isLoggedIn()) {
            Logger logger$OneID_release = getLogger$OneID_release();
            String TAG2 = TAG;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            Logger.DefaultImpls.e$default(logger$OneID_release, TAG2, "Trying to launch profile when user is not logged in", null, 4, null);
            Tracker.DefaultImpls.finishEvent$default(getTracker$OneID_release(), trackerEventKeyStartConversationEvent$default, false, OneIDError.NOT_LOGGED_IN, "FAILURE_BY_DESIGN", null, false, 48, null);
            boolean z = false;
            Guest guest = null;
            Map map = null;
            Boolean bool = null;
            callback.onFailure(new UpdateProfileCallbackData(z, new OneIDError(OneIDError.NOT_LOGGED_IN, "Trying to launch profile when user is not logged in", null, 4, null), guest, map, bool, Boolean.FALSE, 28, null));
            return;
        }
        launchLightbox$default(this, activityContext, LightboxWebView.LightboxPage.UPDATE_PROFILE, optionalConfigs3, trackerEventKeyStartConversationEvent$default, callback, CallbackType.PROFILE, null, 64, null);
    }

    public static /* synthetic */ void launchReauth$default(OneID oneID, Context context, OneIDCallback oneIDCallback, OptionalConfigs optionalConfigs, int i, Object obj) {
        if ((i & 4) != 0) {
            optionalConfigs = null;
        }
        oneID.launchReauth(context, oneIDCallback, optionalConfigs);
    }

    @JvmOverloads
    public final void launchReauth(Context activityContext, OneIDCallback<GuestCallbackData> callback, OptionalConfigs optionalConfigs) {
        OptionalConfigs optionalConfigsMerge$OneID_release;
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        OptionalConfigs optionalConfigs2 = this.internalDefaultOptions;
        OptionalConfigs optionalConfigs3 = optionalConfigs;
        if (optionalConfigs2 != null && (optionalConfigsMerge$OneID_release = optionalConfigs2.merge$OneID_release(optionalConfigs3)) != null) {
            optionalConfigs3 = optionalConfigsMerge$OneID_release;
        }
        TrackerEventKey trackerEventKeyStartConversationEvent$default = Tracker.DefaultImpls.startConversationEvent$default(getTracker$OneID_release(), null, EventAction.API_LAUNCH_REAUTH, getSwid$OneID_release().get(), null, optionalConfigs3, 9, null);
        if (!getSession$OneID_release().isLoggedIn()) {
            Logger logger$OneID_release = getLogger$OneID_release();
            String TAG2 = TAG;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            Logger.DefaultImpls.e$default(logger$OneID_release, TAG2, "Trying to reauth when user is not logged in", null, 4, null);
            Tracker.DefaultImpls.finishEvent$default(getTracker$OneID_release(), trackerEventKeyStartConversationEvent$default, false, OneIDError.NOT_LOGGED_IN, "FAILURE_BY_DESIGN", null, false, 48, null);
            boolean z = false;
            Guest guest = null;
            Boolean bool = null;
            List list = null;
            Boolean bool2 = null;
            callback.onFailure(new GuestCallbackData(z, new OneIDError(OneIDError.NOT_LOGGED_IN, "Trying to launch reauth when user is not logged in", null, 4, null), guest, bool, list, bool2, 60, null));
            return;
        }
        launchLightbox$default(this, activityContext, LightboxWebView.LightboxPage.REAUTH, optionalConfigs3, trackerEventKeyStartConversationEvent$default, callback, CallbackType.LOGIN, null, 64, null);
    }

    static /* synthetic */ void launchExpiredSessionFlow$default(OneID oneID, Context context, String str, OneIDCallback oneIDCallback, OptionalConfigs optionalConfigs, int i, Object obj) {
        if ((i & 8) != 0) {
            optionalConfigs = null;
        }
        oneID.launchExpiredSessionFlow(context, str, oneIDCallback, optionalConfigs);
    }

    private final void launchExpiredSessionFlow(Context activityContext, String guestEmail, OneIDCallback<GuestCallbackData> callback, OptionalConfigs optionalConfigs) {
        OptionalConfigs optionalConfigsMerge$OneID_release;
        OptionalConfigs optionalConfigs2 = this.internalDefaultOptions;
        OptionalConfigs optionalConfigs3 = (optionalConfigs2 == null || (optionalConfigsMerge$OneID_release = optionalConfigs2.merge$OneID_release(optionalConfigs)) == null) ? optionalConfigs : optionalConfigsMerge$OneID_release;
        launchLightbox(activityContext, LightboxWebView.LightboxPage.EXPIRED_SESSION, optionalConfigs3, Tracker.DefaultImpls.startConversationEvent$default(getTracker$OneID_release(), null, EventAction.EVENT_LAUNCH_EXPIRED_SESSION, getSwid$OneID_release().get(), null, optionalConfigs3, 9, null), callback, CallbackType.EXPIRED_SESSION, new JSONObject().put(Scopes.EMAIL, guestEmail));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyIfMigrationFailed() {
        if (getMigrationHandler$OneID_release().getShouldNotifyOfLogout()) {
            getSession$OneID_release().notifyOwnerOfLogout();
        }
        getMigrationHandler$OneID_release().clearState();
    }
}
