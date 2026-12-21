package com.allegion.accesssdk.utilities;

import android.app.Application;
import android.content.Context;
import com.allegion.accesssdk.exceptions.MobileAccessException;
import com.allegion.accesssdk.exceptions.MobileAccessExceptionType;
import com.allegion.logging.AlLog;
import com.amplitude.android.migration.DatabaseConstants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/allegion/accesssdk/utilities/StringHelper;", "", "()V", "Companion", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class StringHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private static Application application;

    @JvmStatic
    @NotNull
    public static final String getString(int i) {
        return INSTANCE.getString(i);
    }

    @JvmStatic
    @NotNull
    public static final String getString(int i, @NotNull Object... objArr) {
        return INSTANCE.getString(i, objArr);
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007J)\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000e\"\u00020\u0001H\u0007¢\u0006\u0002\u0010\u000fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/allegion/accesssdk/utilities/StringHelper$Companion;", "", "()V", "application", "Landroid/app/Application;", "getApplication", "()Landroid/app/Application;", "setApplication", "(Landroid/app/Application;)V", "getString", "", DatabaseConstants.ID_FIELD, "", "formatArgs", "", "(I[Ljava/lang/Object;)Ljava/lang/String;", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Nullable
        public final Application getApplication() {
            return StringHelper.application;
        }

        public final void setApplication(@Nullable Application application) {
            StringHelper.application = application;
        }

        @JvmStatic
        @NotNull
        public final String getString(int id) {
            try {
                Application application = getApplication();
                Context applicationContext = application != null ? application.getApplicationContext() : null;
                if (applicationContext == null) {
                    throw new MobileAccessException(new NullPointerException(), MobileAccessExceptionType.GENERAL_ERROR, "String localization failed due to lack of application context", "An application context was not provided to the SDK", "Please contact support", null, 32, null);
                }
                String string = applicationContext.getString(id);
                Intrinsics.checkNotNull(string);
                return string;
            } catch (Exception e) {
                AlLog.w("String retrieval failed due to lack of an Application context", e);
                return "String retrieval failed due to lack of an Application context";
            }
        }

        @JvmStatic
        @NotNull
        public final String getString(int id, @NotNull Object... formatArgs) {
            Intrinsics.checkNotNullParameter(formatArgs, "formatArgs");
            try {
                Application application = getApplication();
                Context applicationContext = application != null ? application.getApplicationContext() : null;
                if (applicationContext == null) {
                    throw new MobileAccessException(new NullPointerException(), MobileAccessExceptionType.GENERAL_ERROR, "String localization failed due to lack of application context", "An application context was not provided to the SDK", "Please contact support", null, 32, null);
                }
                String string = applicationContext.getString(id, Arrays.copyOf(formatArgs, formatArgs.length));
                Intrinsics.checkNotNull(string);
                return string;
            } catch (Exception e) {
                AlLog.w("String retrieval failed due to lack of an Application context", e);
                return "String retrieval failed due to lack of an Application context";
            }
        }
    }
}
