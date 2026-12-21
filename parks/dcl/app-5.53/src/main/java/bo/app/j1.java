package bo.app;

import android.content.Context;
import android.content.SharedPreferences;
import com.braze.events.FeatureFlagsUpdatedEvent;
import com.braze.events.IEventSubscriber;
import com.braze.models.FeatureFlag;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.support.StringUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Instrumented
public final class j1 {
    public static final a k = new a(null);
    private i2 a;
    private i2 b;
    private final l5 c;
    private final z1 d;
    private List e;
    private AtomicBoolean f;
    private final SharedPreferences g;
    private final SharedPreferences h;
    private final SharedPreferences i;
    private final AtomicInteger j;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static final class b extends Lambda implements Function0 {
        public static final b b = new b();

        b() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Did not find stored Feature Flags.";
        }
    }

    static final class c extends Lambda implements Function0 {
        public static final c b = new c();

        c() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Failed to find stored Feature Flag keys.";
        }
    }

    static final class d extends Lambda implements Function0 {
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str) {
            super(0);
            this.b = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Received null or blank serialized Feature Flag string for Feature Flag id " + this.b + " from shared preferences. Not parsing.";
        }
    }

    static final class e extends Lambda implements Function0 {
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str) {
            super(0);
            this.b = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Encountered unexpected exception while parsing stored feature flags: " + this.b;
        }
    }

    static final class f extends Lambda implements Function0 {
        final /* synthetic */ FeatureFlag b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(FeatureFlag featureFlag) {
            super(0);
            this.b = featureFlag;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Not logging a Feature Flag impression for Feature Flag with id " + this.b.getId() + ". The Feature Flag already had an impression logged in the current session";
        }
    }

    static final class g extends Lambda implements Function0 {
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(String str) {
            super(0);
            this.b = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Not logging a Feature Flag impression for Feature Flag with id " + this.b + ". The Feature Flag was not part of any matching campaign";
        }
    }

    static final class h extends Lambda implements Function0 {
        h() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Not refreshing Feature Flags since another " + j1.this.b().get() + " request is currently in-flight.";
        }
    }

    static final class i extends Lambda implements Function0 {
        final /* synthetic */ long c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(long j) {
            super(0);
            this.c = j;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Not enough time has passed since last Feature Flags refresh. Not refreshing Feature Flags. " + ((j1.this.e() - this.c) + ((long) j1.this.d().m())) + " seconds remaining until next available flush.";
        }
    }

    static final class j extends Lambda implements Function0 {
        final /* synthetic */ FeatureFlag b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(FeatureFlag featureFlag) {
            super(0);
            this.b = featureFlag;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Error storing Feature Flag: " + this.b + '.';
        }
    }

    static final class k extends Lambda implements Function0 {
        public static final k b = new k();

        k() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Added new Feature Flags to local storage.";
        }
    }

    static final class l extends Lambda implements Function0 {
        final /* synthetic */ long b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(long j) {
            super(0);
            this.b = j;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Updating last Feature Flags refresh time: " + this.b;
        }
    }

    public j1(Context context, String str, String str2, i2 i2Var, i2 i2Var2, l5 l5Var, z1 z1Var) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(i2Var, "internalEventPublisher");
        Intrinsics.checkNotNullParameter(i2Var2, "externalEventPublisher");
        Intrinsics.checkNotNullParameter(l5Var, "serverConfigStorageProvider");
        Intrinsics.checkNotNullParameter(z1Var, "brazeManager");
        this.a = i2Var;
        this.b = i2Var2;
        this.c = l5Var;
        this.d = z1Var;
        this.e = CollectionsKt.emptyList();
        this.f = new AtomicBoolean(false);
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.braze.managers.featureflags.eligibility" + StringUtils.getCacheFileSuffix(context, str2, str), 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…ontext.MODE_PRIVATE\n    )");
        this.g = sharedPreferences;
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.braze.managers.featureflags.storage" + StringUtils.getCacheFileSuffix(context, str2, str), 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences2, "context.getSharedPrefere…ontext.MODE_PRIVATE\n    )");
        this.h = sharedPreferences2;
        SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.braze.managers.featureflags.impressions" + StringUtils.getCacheFileSuffix(context, str2, str), 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences3, "context.getSharedPrefere…ontext.MODE_PRIVATE\n    )");
        this.i = sharedPreferences3;
        this.j = new AtomicInteger(0);
        f();
        this.a.c(w4.class, new IEventSubscriber() { // from class: bo.app.j1$$ExternalSyntheticLambda0
            public final void trigger(Object obj) {
                j1.a(this.f$0, (w4) obj);
            }
        });
        this.a.c(v4.class, new IEventSubscriber() { // from class: bo.app.j1$$ExternalSyntheticLambda1
            public final void trigger(Object obj) {
                j1.a(this.f$0, (v4) obj);
            }
        });
        this.a.c(m1.class, new IEventSubscriber() { // from class: bo.app.j1$$ExternalSyntheticLambda2
            public final void trigger(Object obj) {
                j1.a(this.f$0, (m1) obj);
            }
        });
        this.a.c(l1.class, new IEventSubscriber() { // from class: bo.app.j1$$ExternalSyntheticLambda3
            public final void trigger(Object obj) {
                j1.a(this.f$0, (l1) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long e() {
        return this.g.getLong("last_refresh", 0L);
    }

    private final void f() {
        SharedPreferences sharedPreferences = this.h;
        ArrayList arrayList = new ArrayList();
        Map<String, ?> all = sharedPreferences.getAll();
        if (all == null || all.isEmpty()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, b.b, 3, (Object) null);
            this.e = CollectionsKt.emptyList();
            return;
        }
        Set<String> setKeySet = all.keySet();
        if (setKeySet.isEmpty()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.W, (Throwable) null, c.b, 2, (Object) null);
            this.e = CollectionsKt.emptyList();
            return;
        }
        for (String str : setKeySet) {
            String str2 = (String) all.get(str);
            if (str2 != null) {
                try {
                    if (!StringsKt.isBlank(str2)) {
                        FeatureFlag featureFlagA = com.braze.support.d.a.a(new JSONObject(str2));
                        if (featureFlagA != null) {
                            arrayList.add(featureFlagA);
                        }
                    }
                } catch (Exception e2) {
                    BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.E, e2, new e(str2));
                }
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.W, (Throwable) null, new d(str), 2, (Object) null);
        }
        this.e = arrayList;
    }

    private final void j() {
        long jNowInSeconds = DateTimeUtils.nowInSeconds();
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.I, (Throwable) null, new l(jNowInSeconds), 2, (Object) null);
        this.g.edit().putLong("last_refresh", jNowInSeconds).apply();
    }

    public final AtomicInteger b() {
        return this.j;
    }

    public final List c() {
        List list = this.e;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((FeatureFlag) it.next()).deepcopy$android_sdk_base_release());
        }
        return arrayList;
    }

    public final l5 d() {
        return this.c;
    }

    public final void g() {
        if (this.f.get()) {
            this.b.a(new FeatureFlagsUpdatedEvent(c()), FeatureFlagsUpdatedEvent.class);
        }
    }

    public final void h() {
        if (this.j.get() > 0) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, new h(), 3, (Object) null);
            return;
        }
        long jNowInSeconds = DateTimeUtils.nowInSeconds();
        if (jNowInSeconds - e() >= this.c.m()) {
            a();
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.I, (Throwable) null, new i(jNowInSeconds), 2, (Object) null);
            this.a.a(new l1(), l1.class);
        }
    }

    public final void i() {
        this.i.edit().clear().apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(j1 j1Var, w4 w4Var) {
        Intrinsics.checkNotNullParameter(j1Var, "this$0");
        Intrinsics.checkNotNullParameter(w4Var, "it");
        if (w4Var.a() instanceof n1) {
            j1Var.j.incrementAndGet();
        }
    }

    public final List b(String str) {
        Collection arrayList;
        if (str != null) {
            List list = this.e;
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (Intrinsics.areEqual(((FeatureFlag) obj).getId(), str)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = this.e;
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((FeatureFlag) it.next()).deepcopy$android_sdk_base_release());
        }
        return arrayList2;
    }

    public final boolean d(String str) {
        Set<String> setKeySet;
        Intrinsics.checkNotNullParameter(str, "id");
        Map<String, ?> all = this.i.getAll();
        if (all == null || (setKeySet = all.keySet()) == null) {
            return false;
        }
        return setKeySet.contains(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(j1 j1Var, v4 v4Var) {
        Intrinsics.checkNotNullParameter(j1Var, "this$0");
        Intrinsics.checkNotNullParameter(v4Var, "it");
        if (v4Var.a() instanceof n1) {
            j1Var.j.decrementAndGet();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(j1 j1Var, m1 m1Var) {
        Intrinsics.checkNotNullParameter(j1Var, "this$0");
        Intrinsics.checkNotNullParameter(m1Var, "it");
        j1Var.f.set(true);
        j1Var.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(j1 j1Var, l1 l1Var) {
        Intrinsics.checkNotNullParameter(j1Var, "this$0");
        Intrinsics.checkNotNullParameter(l1Var, "it");
        j1Var.f.set(true);
        j1Var.g();
    }

    public final void a(String str) {
        Intrinsics.checkNotNullParameter(str, "id");
        FeatureFlag featureFlag = (FeatureFlag) CollectionsKt.firstOrNull(b(str));
        if ((featureFlag != null ? featureFlag.getTrackingString$android_sdk_base_release() : null) != null) {
            if (!d(featureFlag.getId())) {
                x1 x1VarA = bo.app.j.h.a(featureFlag);
                if (x1VarA != null) {
                    this.d.a(x1VarA);
                }
                c(featureFlag.getId());
                return;
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.W, (Throwable) null, new f(featureFlag), 2, (Object) null);
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.W, (Throwable) null, new g(str), 2, (Object) null);
    }

    public final void a() {
        this.d.refreshFeatureFlags();
    }

    public final FeatureFlagsUpdatedEvent a(JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(jSONArray, "featureFlagsData");
        this.e = com.braze.support.d.a.a(jSONArray);
        SharedPreferences.Editor editorEdit = this.h.edit();
        editorEdit.clear();
        for (FeatureFlag featureFlag : this.e) {
            try {
                String id = featureFlag.getId();
                JSONObject jSONObjectForJsonPut = featureFlag.forJsonPut();
                editorEdit.putString(id, jSONObjectForJsonPut == null ? jSONObjectForJsonPut.toString() : JSONObjectInstrumentation.toString(jSONObjectForJsonPut));
            } catch (Exception e2) {
                BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.E, e2, new j(featureFlag));
            }
        }
        editorEdit.apply();
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, k.b, 3, (Object) null);
        return new FeatureFlagsUpdatedEvent(c());
    }

    public static /* synthetic */ List a(j1 j1Var, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = null;
        }
        return j1Var.b(str);
    }

    public final void c(String str) {
        Intrinsics.checkNotNullParameter(str, "id");
        this.i.edit().putBoolean(str, true).apply();
    }
}
