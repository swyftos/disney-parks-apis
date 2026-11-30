package com.disney.dpep_database.ffi;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.managers.DashManagerUtils;
import com.disney.dpep_database.util.objects.Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.wdpro.dash.couchbase.g;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0007J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/dpep_database/ffi/DpepDatabaseFFIBridge;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "gson", "Lcom/google/gson/Gson;", "TAG", C4Constants.LogDomain.DEFAULT, "fetchDocument", MethodChannelParams.CHANNEL_NAME, "docId", "fetchPrivateDocument", "dpep_database_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
public final class DpepDatabaseFFIBridge {

    @NotNull
    private static final String TAG = "DpepDatabaseFFI";

    @NotNull
    public static final DpepDatabaseFFIBridge INSTANCE = new DpepDatabaseFFIBridge();

    @NotNull
    private static final Gson gson = new Gson();

    private DpepDatabaseFFIBridge() {
    }

    @JvmStatic
    @Nullable
    public static final String fetchDocument(@NotNull String channelName, @NotNull String docId) throws Exception {
        Intrinsics.checkNotNullParameter(channelName, MethodChannelParams.CHANNEL_NAME);
        Intrinsics.checkNotNullParameter(docId, "docId");
        try {
            DashManagerUtils dashManagerUtils = DashManagerUtils.INSTANCE;
            g<LinkedHashMap<?, ?>> publicDocument = dashManagerUtils.getPublicDocument(channelName, docId);
            LinkedHashMap<?, ?> linkedHashMap = publicDocument != null ? (LinkedHashMap) CollectionsKt.firstOrNull(publicDocument) : null;
            if (linkedHashMap == null) {
                return null;
            }
            Object obj = dashManagerUtils.parseDoc$dpep_database_release(linkedHashMap).get(Constants.INSTANCE.getDEFAULT());
            Map map = obj instanceof Map ? (Map) obj : null;
            if (map == null) {
                return null;
            }
            Map mutableMap = MapsKt.toMutableMap(map);
            mutableMap.remove("_id");
            mutableMap.remove("_rev");
            Gson gson2 = gson;
            return gson2 == null ? gson2.toJson(mutableMap) : GsonInstrumentation.toJson(gson2, mutableMap);
        } catch (Exception e) {
            e.getMessage();
            throw e;
        }
    }

    @JvmStatic
    @Nullable
    public static final String fetchPrivateDocument(@NotNull String channelName, @NotNull String docId) throws Exception {
        Intrinsics.checkNotNullParameter(channelName, MethodChannelParams.CHANNEL_NAME);
        Intrinsics.checkNotNullParameter(docId, "docId");
        try {
            DashManagerUtils dashManagerUtils = DashManagerUtils.INSTANCE;
            g<LinkedHashMap<?, ?>> privateDocument = dashManagerUtils.getPrivateDocument(channelName, docId);
            LinkedHashMap<?, ?> linkedHashMap = privateDocument != null ? (LinkedHashMap) CollectionsKt.firstOrNull(privateDocument) : null;
            if (linkedHashMap == null) {
                return null;
            }
            Object obj = dashManagerUtils.parseDoc$dpep_database_release(linkedHashMap).get(Constants.INSTANCE.getDEFAULT());
            Map map = obj instanceof Map ? (Map) obj : null;
            if (map == null) {
                return null;
            }
            Map mutableMap = MapsKt.toMutableMap(map);
            mutableMap.remove("_id");
            mutableMap.remove("_rev");
            Gson gson2 = gson;
            return gson2 == null ? gson2.toJson(mutableMap) : GsonInstrumentation.toJson(gson2, mutableMap);
        } catch (Exception e) {
            e.getMessage();
            throw e;
        }
    }
}
