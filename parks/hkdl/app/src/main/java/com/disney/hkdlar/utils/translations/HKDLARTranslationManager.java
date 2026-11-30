package com.disney.hkdlar.utils.translations;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/hkdlar/utils/translations/HKDLARTranslationManager;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Companion", "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class HKDLARTranslationManager {
    private static final String TAG = "HKDLARTranslationManager";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static HKDLARTranslations translations = new HKDLARTranslations(CollectionsKt.emptyList());
    private static final Gson gson = new Gson();

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eJ\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/hkdlar/utils/translations/HKDLARTranslationManager$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "TAG", C4Constants.LogDomain.DEFAULT, "translations", "Lcom/disney/hkdlar/utils/translations/HKDLARTranslations;", "gson", "Lcom/google/gson/Gson;", "retrieveTranslations", C4Constants.LogDomain.DEFAULT, "baseURL", "context", "Landroid/content/Context;", "getTranslation", RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_LANGUAGE, "key", "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @Instrumented
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getTranslation(String language, String key) {
            Intrinsics.checkNotNullParameter(language, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_LANGUAGE);
            Intrinsics.checkNotNullParameter(key, "key");
            return HKDLARTranslationManager.translations.getTranslation(language, key);
        }

        public final void retrieveTranslations(String baseURL, Context context) {
            HKDLARTranslations hKDLARTranslations;
            Intrinsics.checkNotNullParameter(baseURL, "baseURL");
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                hKDLARTranslations = (HKDLARTranslations) Executors.newSingleThreadExecutor().submit(new GetTranslation(baseURL, HKDLARTranslationManager.gson)).get();
            } catch (Exception e) {
                e.printStackTrace();
                LogInstrumentation.e(HKDLARTranslationManager.TAG, "retrieveTranslations: " + Unit.INSTANCE);
                InputStream inputStreamOpen = context.getAssets().open("native_translations.json");
                Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charsets.UTF_8), 8192);
                try {
                    String text = TextStreamsKt.readText(bufferedReader);
                    CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                    Gson gson = HKDLARTranslationManager.gson;
                    hKDLARTranslations = (HKDLARTranslations) (gson == null ? gson.fromJson(text, HKDLARTranslations.class) : GsonInstrumentation.fromJson(gson, text, HKDLARTranslations.class));
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(bufferedReader, th);
                        throw th2;
                    }
                }
            }
            Intrinsics.checkNotNull(hKDLARTranslations);
            HKDLARTranslationManager.translations = hKDLARTranslations;
        }

        private Companion() {
        }
    }
}
