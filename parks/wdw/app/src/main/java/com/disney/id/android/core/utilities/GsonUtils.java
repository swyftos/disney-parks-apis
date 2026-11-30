package com.disney.id.android.core.utilities;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.serializers.ScheduleSerializer;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/id/android/core/utilities/GsonUtils;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class GsonUtils {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007¨\u0006\n"}, d2 = {"Lcom/disney/id/android/core/utilities/GsonUtils$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "createStandardGson", "Lcom/google/gson/Gson;", "prettyPrint", C4Constants.LogDomain.DEFAULT, "disableHtmlEscaping", "serializeNulls", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Gson createStandardGson$default(Companion companion, boolean z, boolean z2, boolean z3, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            if ((i & 2) != 0) {
                z2 = false;
            }
            if ((i & 4) != 0) {
                z3 = true;
            }
            return companion.createStandardGson(z, z2, z3);
        }

        @NotNull
        public final Gson createStandardGson(boolean prettyPrint, boolean disableHtmlEscaping, boolean serializeNulls) {
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.setDateFormat(ScheduleSerializer.IOS_DATE_TIME_FORMAT);
            if (serializeNulls) {
                gsonBuilder.serializeNulls();
            }
            if (prettyPrint) {
                gsonBuilder.setPrettyPrinting();
            }
            if (disableHtmlEscaping) {
                gsonBuilder.disableHtmlEscaping();
            }
            Gson gsonCreate = gsonBuilder.create();
            Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
            return gsonCreate;
        }

        private Companion() {
        }
    }
}
