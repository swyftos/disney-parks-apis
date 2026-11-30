package com.disney.wdpro.park.analytics;

import android.content.Context;
import com.disney.wdpro.commons.utils.x;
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

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u000bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/park/analytics/i;", "Lcom/disney/wdpro/dash/userEvent/a;", "Landroid/content/Context;", "context", "", "qualifier", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "c", "()Ljava/lang/String;", "b", "a", "id", "", "d", "(Ljava/lang/String;)V", "getAppId", "Landroid/content/Context;", "Ljava/lang/String;", com.disney.wdpro.park.dashboard.utils.e.APP_INSTANCE_ID, "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppInstanceIdProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppInstanceIdProvider.kt\ncom/disney/wdpro/park/analytics/AppInstanceIdProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,76:1\n1#2:77\n*E\n"})
public final class i implements com.disney.wdpro.dash.userEvent.a {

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
    public static final int $stable = 8;

    public i(@NotNull Context context, @NotNull String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "qualifier");
        this.context = context;
        this.qualifier = str;
    }

    private final String a() {
        String str = this.qualifier + "-" + UUID.randomUUID();
        d(str);
        return str;
    }

    private final String b() {
        try {
            File file = new File(this.context.getFilesDir(), "APP_INSTANCE_ID");
            if (!file.exists()) {
                return null;
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            byte[] bArr = new byte[(int) randomAccessFile.length()];
            randomAccessFile.readFully(bArr);
            randomAccessFile.close();
            String str = new String(bArr, Charsets.UTF_8);
            d(str);
            return str;
        } catch (IOException e) {
            e.getMessage();
            return null;
        }
    }

    private final String c() {
        String strL = x.l(this.context, "APP_INSTANCE_ID", (String) null);
        String str = strL.length() > 0 ? strL : null;
        this.appInstanceId = str;
        return str;
    }

    private final void d(String id) {
        x.s(this.context, "APP_INSTANCE_ID", id);
        this.appInstanceId = id;
    }

    @NotNull
    public synchronized String getAppId() {
        String strC;
        strC = this.appInstanceId;
        if (strC == null && (strC = c()) == null && (strC = b()) == null) {
            strC = a();
        }
        return strC;
    }
}
