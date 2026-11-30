package com.disney.id.android.telemetry.persistence;

import androidx.room.RoomDatabase;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: TelemetryDatabase.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b!\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/disney/id/android/telemetry/persistence/TelemetryDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "telemetryDao", "Lcom/disney/id/android/telemetry/persistence/TelemetryEventDAO;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public abstract class TelemetryDatabase extends RoomDatabase {
    public static final int $stable = 8;

    public abstract TelemetryEventDAO telemetryDao();
}
