package com.disney.dpep_core.utils;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.commons.utils.x;
import com.disney.wdpro.dash.userEvent.a;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/disney/dpep_core/utils/AppInstanceIdProvider;", "Lcom/disney/wdpro/dash/userEvent/a;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "", "qualifier", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "getAppIdFromSharedPreferences", "()Ljava/lang/String;", "getAppIdFromFile", "createAndSaveAppId", MethodChannelParams.ID, "", "saveId", "(Ljava/lang/String;)V", "getAppId", "Landroid/content/Context;", "Ljava/lang/String;", "appInstanceId", "Companion", "dpep_core_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nAppInstanceIdProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppInstanceIdProvider.kt\ncom/disney/dpep_core/utils/AppInstanceIdProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,67:1\n1#2:68\n*E\n"})
public final class AppInstanceIdProvider implements a {

    @NotNull
    public static final String APP_INSTANCE_ID_FILE_NAME = "APP_INSTANCE_ID";

    @NotNull
    public static final String APP_INSTANCE_ID_KEY = "APP_INSTANCE_ID";

    @Nullable
    private String appInstanceId;

    @NotNull
    private final Context context;

    @NotNull
    private final String qualifier;

    public AppInstanceIdProvider(@NotNull Context context, @NotNull String str) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(str, "qualifier");
        this.context = context;
        this.qualifier = str;
    }

    private final String createAndSaveAppId() {
        String str = this.qualifier + APCommerceConstants.DATE_SEPARATOR + UUID.randomUUID();
        saveId(str);
        return str;
    }

    private final String getAppIdFromFile() {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(new File(this.context.getFilesDir(), "APP_INSTANCE_ID"), "r");
            byte[] bArr = new byte[(int) randomAccessFile.length()];
            randomAccessFile.readFully(bArr);
            randomAccessFile.close();
            String str = new String(bArr, Charsets.UTF_8);
            saveId(str);
            return str;
        } catch (IOException e) {
            e.getMessage();
            return null;
        }
    }

    private final String getAppIdFromSharedPreferences() {
        String strL = x.l(this.context, "APP_INSTANCE_ID", (String) null);
        String str = strL.length() > 0 ? strL : null;
        this.appInstanceId = str;
        return str;
    }

    private final void saveId(String id) {
        x.s(this.context, "APP_INSTANCE_ID", id);
        this.appInstanceId = id;
    }

    @NotNull
    public synchronized String getAppId() {
        String appIdFromSharedPreferences;
        appIdFromSharedPreferences = this.appInstanceId;
        if (appIdFromSharedPreferences == null && (appIdFromSharedPreferences = getAppIdFromSharedPreferences()) == null && (appIdFromSharedPreferences = getAppIdFromFile()) == null) {
            appIdFromSharedPreferences = createAndSaveAppId();
        }
        return appIdFromSharedPreferences;
    }
}
