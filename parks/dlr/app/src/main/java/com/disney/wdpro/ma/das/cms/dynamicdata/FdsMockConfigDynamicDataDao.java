package com.disney.wdpro.ma.das.cms.dynamicdata;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.cms.dynamicdata.FdsMockConfigDynamicDataDao;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;
import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.InputStreamReader;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B-\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0002\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\nH\u0002J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0002H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/FdsMockConfigDynamicDataDao;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/FdsConfigDocument;", "context", "Landroid/content/Context;", "sharedPreferences", "Landroid/content/SharedPreferences;", "documentChangeNotifier", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;", "gson", "Lcom/google/gson/Gson;", "<init>", "(Landroid/content/Context;Landroid/content/SharedPreferences;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;Lcom/google/gson/Gson;)V", "document", "getDocumentId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "refreshDocument", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "notifyListeners", "(Lcom/disney/wdpro/ma/das/cms/dynamicdata/FdsConfigDocument;)Lkotlin/Unit;", "getMockedDocumentFromAssets", "getDocument", "Companion", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class FdsMockConfigDynamicDataDao implements MagicAccessDynamicData<FdsConfigDocument> {

    @NotNull
    private static final String KEY_MOCKED_JSON = "key_mocked_config_json";

    @NotNull
    private static final String MOCKED_FILE_NAME = "mocked_config.json";

    @NotNull
    private final Context context;

    @Nullable
    private volatile FdsConfigDocument document;

    @NotNull
    private final MagicAccessDynamicDataChangeNotifier<FdsConfigDocument> documentChangeNotifier;

    @NotNull
    private final Gson gson;

    @NotNull
    private final SharedPreferences sharedPreferences;

    public FdsMockConfigDynamicDataDao(@NotNull Context context, @NotNull SharedPreferences sharedPreferences, @NotNull MagicAccessDynamicDataChangeNotifier<FdsConfigDocument> magicAccessDynamicDataChangeNotifier, @NotNull Gson gson) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(magicAccessDynamicDataChangeNotifier, "documentChangeNotifier");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.context = context;
        this.sharedPreferences = sharedPreferences;
        this.documentChangeNotifier = magicAccessDynamicDataChangeNotifier;
        this.gson = gson;
    }

    private final FdsConfigDocument getMockedDocumentFromAssets(Gson gson) {
        InputStreamReader inputStreamReader = new InputStreamReader(this.context.getAssets().open(MOCKED_FILE_NAME));
        try {
            JsonReader jsonReader = new JsonReader(inputStreamReader);
            FdsConfigDocument fdsConfigDocument = (FdsConfigDocument) (gson == null ? gson.fromJson(jsonReader, FdsConfigDocument.class) : GsonInstrumentation.fromJson(gson, jsonReader, FdsConfigDocument.class));
            CloseableKt.closeFinally(inputStreamReader, (Throwable) null);
            Intrinsics.checkNotNullExpressionValue(fdsConfigDocument, "use(...)");
            return fdsConfigDocument;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(inputStreamReader, th);
                throw th2;
            }
        }
    }

    private final Unit notifyListeners(FdsConfigDocument document) {
        if (document == null) {
            return null;
        }
        this.documentChangeNotifier.onRefresh(document);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshDocument$lambda$0(FdsMockConfigDynamicDataDao fdsMockConfigDynamicDataDao) {
        Toast.makeText(fdsMockConfigDynamicDataDao.context, "Invalid Mocked JSON. Double-check json structure or reset mock", 1).show();
    }

    @NotNull
    public String getDocumentId() {
        return "mockedDocument";
    }

    public synchronized void refreshDocument() {
        FdsConfigDocument mockedDocumentFromAssets;
        try {
            try {
                String string = this.sharedPreferences.getString(KEY_MOCKED_JSON, null);
                if (string != null) {
                    Gson gson = this.gson;
                    mockedDocumentFromAssets = (FdsConfigDocument) (gson == null ? gson.fromJson(string, FdsConfigDocument.class) : GsonInstrumentation.fromJson(gson, string, FdsConfigDocument.class));
                } else {
                    mockedDocumentFromAssets = getMockedDocumentFromAssets(this.gson);
                }
                this.document = mockedDocumentFromAssets;
                notifyListeners(this.document);
            } catch (Exception e) {
                e.printStackTrace();
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: vy.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        FdsMockConfigDynamicDataDao.refreshDocument$lambda$0(this.a);
                    }
                });
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: getDocument, reason: merged with bridge method [inline-methods] */
    public synchronized FdsConfigDocument m205getDocument() {
        try {
            if (this.document == null) {
                refreshDocument();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.document;
    }
}
