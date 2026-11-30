package bo.app;

import android.content.Context;
import android.content.SharedPreferences;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.support.StringUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
public final class q6 implements y2 {
    public static final a d = new a(null);
    private final SharedPreferences a;
    private final Map b;
    private final Map c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static final class b extends Lambda implements Function0 {
        final /* synthetic */ z2 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(z2 z2Var) {
            super(0);
            this.b = z2Var;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Triggered action id " + this.b.getId() + " always eligible via configuration. Returning true for eligibility status";
        }
    }

    static final class c extends Lambda implements Function0 {
        final /* synthetic */ z2 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(z2 z2Var) {
            super(0);
            this.b = z2Var;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Triggered action id " + this.b.getId() + " always eligible via never having been triggered. Returning true for eligibility status";
        }
    }

    static final class d extends Lambda implements Function0 {
        final /* synthetic */ z2 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(z2 z2Var) {
            super(0);
            this.b = z2Var;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Triggered action id " + this.b.getId() + " no longer eligible due to having been triggered in the past and is only eligible once.";
        }
    }

    static final class e extends Lambda implements Function0 {
        final /* synthetic */ long b;
        final /* synthetic */ m2 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(long j, m2 m2Var) {
            super(0);
            this.b = j;
            this.c = m2Var;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Trigger action is re-eligible for display since " + (DateTimeUtils.nowInSeconds() - this.b) + " seconds have passed since the last time it was triggered (minimum interval: " + this.c.g() + ").";
        }
    }

    static final class f extends Lambda implements Function0 {
        final /* synthetic */ long b;
        final /* synthetic */ m2 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(long j, m2 m2Var) {
            super(0);
            this.b = j;
            this.c = m2Var;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Trigger action is not re-eligible for display since only " + (DateTimeUtils.nowInSeconds() - this.b) + " seconds have passed since the last time it was triggered (minimum interval: " + this.c.g() + ").";
        }
    }

    static final class g extends Lambda implements Function0 {
        final /* synthetic */ z2 b;
        final /* synthetic */ long c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(z2 z2Var, long j) {
            super(0);
            this.b = z2Var;
            this.c = j;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Updating re-eligibility for action Id " + this.b.getId() + " to time " + this.c + '.';
        }
    }

    static final class h extends Lambda implements Function0 {
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(String str) {
            super(0);
            this.b = str;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Deleting outdated triggered action id " + this.b + " from stored re-eligibility list. In-memory re-eligibility list is unchanged.";
        }
    }

    static final class i extends Lambda implements Function0 {
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(String str) {
            super(0);
            this.b = str;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Retaining triggered action " + this.b + " in re-eligibility list.";
        }
    }

    static final class j extends Lambda implements Function0 {
        final /* synthetic */ z2 b;
        final /* synthetic */ long c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(z2 z2Var, long j) {
            super(0);
            this.b = z2Var;
            this.c = j;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Resetting re-eligibility for action Id " + this.b.getId() + " to " + this.c;
        }
    }

    static final class k extends Lambda implements Function0 {
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(String str) {
            super(0);
            this.b = str;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Retrieving triggered action id " + this.b + " eligibility information from local storage.";
        }
    }

    static final class l extends Lambda implements Function0 {
        public static final l b = new l();

        l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Encountered unexpected exception while parsing stored re-eligibility information.";
        }
    }

    public q6(Context context, String str, String apiKey) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.appboy.storage.triggers.re_eligibility" + StringUtils.getCacheFileSuffix(context, str, apiKey), 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…ontext.MODE_PRIVATE\n    )");
        this.a = sharedPreferences;
        this.b = a();
        this.c = new LinkedHashMap();
    }

    @Override // bo.app.y2
    public void a(z2 triggeredAction, long j2) {
        Intrinsics.checkNotNullParameter(triggeredAction, "triggeredAction");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, new g(triggeredAction, j2), 3, (Object) null);
        Map map = this.c;
        String id = triggeredAction.getId();
        Long l2 = (Long) this.b.get(triggeredAction.getId());
        map.put(id, Long.valueOf(l2 != null ? l2.longValue() : 0L));
        this.b.put(triggeredAction.getId(), Long.valueOf(j2));
        this.a.edit().putLong(triggeredAction.getId(), j2).apply();
    }

    @Override // bo.app.y2
    public boolean b(z2 triggeredAction) {
        Intrinsics.checkNotNullParameter(triggeredAction, "triggeredAction");
        m2 m2VarI = triggeredAction.n().i();
        if (m2VarI.e()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, new b(triggeredAction), 3, (Object) null);
            return true;
        }
        if (!this.b.containsKey(triggeredAction.getId())) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, new c(triggeredAction), 3, (Object) null);
            return true;
        }
        if (m2VarI.h()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, new d(triggeredAction), 3, (Object) null);
            return false;
        }
        Long l2 = (Long) this.b.get(triggeredAction.getId());
        long jLongValue = l2 != null ? l2.longValue() : 0L;
        long jNowInSeconds = DateTimeUtils.nowInSeconds() + ((long) triggeredAction.n().o());
        Integer numG = m2VarI.g();
        if (jNowInSeconds >= ((long) (numG != null ? numG.intValue() : 0)) + jLongValue) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, new e(jLongValue, m2VarI), 3, (Object) null);
            return true;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, new f(jLongValue, m2VarI), 3, (Object) null);
        return false;
    }

    @Override // bo.app.y2
    public void c(z2 triggeredAction) {
        Intrinsics.checkNotNullParameter(triggeredAction, "triggeredAction");
        if (triggeredAction.n().i().h()) {
            this.b.remove(triggeredAction.getId());
            this.a.edit().remove(triggeredAction.getId()).apply();
            return;
        }
        Long l2 = (Long) this.c.get(triggeredAction.getId());
        long jLongValue = l2 != null ? l2.longValue() : 0L;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, new j(triggeredAction, jLongValue), 3, (Object) null);
        this.b.put(triggeredAction.getId(), Long.valueOf(jLongValue));
        this.a.edit().putLong(triggeredAction.getId(), jLongValue).apply();
    }

    private final Map a() {
        q6 q6Var;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        try {
            for (String actionId : this.a.getAll().keySet()) {
                long j2 = this.a.getLong(actionId, 0L);
                q6Var = this;
                try {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, q6Var, (BrazeLogger.Priority) null, (Throwable) null, new k(actionId), 3, (Object) null);
                    Long lValueOf = Long.valueOf(j2);
                    Intrinsics.checkNotNullExpressionValue(actionId, "actionId");
                    concurrentHashMap.put(actionId, lValueOf);
                    this = q6Var;
                } catch (Exception e2) {
                    e = e2;
                    BrazeLogger.INSTANCE.brazelog(q6Var, BrazeLogger.Priority.E, e, l.b);
                    return concurrentHashMap;
                }
            }
            return concurrentHashMap;
        } catch (Exception e3) {
            e = e3;
            q6Var = this;
        }
    }

    @Override // bo.app.x2
    public void a(List triggeredActions) {
        Intrinsics.checkNotNullParameter(triggeredActions, "triggeredActions");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(triggeredActions, 10));
        Iterator it = triggeredActions.iterator();
        while (it.hasNext()) {
            arrayList.add(((z2) it.next()).getId());
        }
        SharedPreferences.Editor editorEdit = this.a.edit();
        for (String str : CollectionsKt.toSet(this.b.keySet())) {
            if (!arrayList.contains(str)) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, new h(str), 3, (Object) null);
                editorEdit.remove(str);
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, new i(str), 3, (Object) null);
            }
        }
        editorEdit.apply();
    }
}
