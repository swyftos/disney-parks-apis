package com.contentsquare.android.survey;

import android.app.Application;
import android.content.Context;
import cj.c;
import ck.a;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import dk.d;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0016\u001a\u0004\u0018\u00010\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R$\u0010\u001d\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u0018\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/contentsquare/android/survey/SurveyModule;", "Lqi/b;", "<init>", "()V", "Landroid/content/Context;", "context", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Landroid/content/Context;)V", "f", "Lcj/c;", "Lcj/c;", "logger", "Lck/a;", "b", "Lck/a;", "activityProvider", "Ldk/d;", "c", "Lkotlin/Lazy;", "getSurveyEligibilityChecker", "()Ldk/d;", "surveyEligibilityChecker", ResidentOffersDataFactory.EMPTY_STRING, "d", "Ljava/lang/String;", "getSessionReplayLink", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "sessionReplayLink", "e", "survey_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SurveyModule implements qi.b {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private static SurveyModule f;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final c logger = new c("CSQSurveyModule");

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final a activityProvider = new a();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final Lazy surveyEligibilityChecker = LazyKt.lazy(b.l);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private String sessionReplayLink;

    /* JADX INFO: renamed from: com.contentsquare.android.survey.SurveyModule$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/contentsquare/android/survey/SurveyModule$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lcom/contentsquare/android/survey/SurveyModule;", "a", "()Lcom/contentsquare/android/survey/SurveyModule;", "instance", "Lcom/contentsquare/android/survey/SurveyModule;", "survey_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSurveyModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SurveyModule.kt\ncom/contentsquare/android/survey/SurveyModule$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,126:1\n1#2:127\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final synchronized SurveyModule a() {
            SurveyModule surveyModule;
            surveyModule = SurveyModule.f;
            if (surveyModule == null) {
                surveyModule = new SurveyModule();
                SurveyModule.f = surveyModule;
            }
            return surveyModule;
        }

        private Companion() {
        }
    }

    public static final class b extends Lambda implements Function0<d> {
        public static final b l = new b();

        public b() {
            super(0);
        }

        public final Object invoke() {
            dj.d preferencesStore;
            pi.a aVarA = pi.a.INSTANCE.a();
            if (aVarA == null || (preferencesStore = aVarA.getPreferencesStore()) == null) {
                return null;
            }
            return new d(null, new dk.c(new bk.a(preferencesStore)), 1, null);
        }
    }

    @Override // qi.b
    public void a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(this.activityProvider);
    }

    public final void d(String str) {
        this.sessionReplayLink = str;
    }

    @Override // qi.b
    public void f(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).unregisterActivityLifecycleCallbacks(this.activityProvider);
        this.activityProvider.a();
        this.sessionReplayLink = null;
    }
}
