package com.disney.id.android.telemetry.persistence;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/id/android/telemetry/persistence/TelemetryDatabase_AutoMigration_4_5_Impl;", "Lb9/b;", "<init>", "()V", "Lj9/b;", "connection", "", "migrate", "(Lj9/b;)V", "Lb9/a;", "callback", "Lb9/a;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TelemetryDatabase_AutoMigration_4_5_Impl extends b9.b {
    public static final int $stable = 8;
    private final b9.a callback;

    public TelemetryDatabase_AutoMigration_4_5_Impl() {
        super(4, 5);
        this.callback = new TelemetryDatabase.Migration4To5DropAnon();
    }

    public void migrate(j9.b connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        j9.a.a(connection, "CREATE TABLE IF NOT EXISTS `_new_TelemetryEvent` (`action_name` TEXT NOT NULL, `browser` TEXT, `event_id` TEXT NOT NULL, `client_id` TEXT NOT NULL, `connection_type` TEXT, `conversation_id` TEXT NOT NULL, `detected_country` TEXT, `device_id` TEXT, `error_category` TEXT, `error_codes` TEXT, `event_end_time` TEXT, `event_start_time` TEXT, `info` TEXT, `make_model` TEXT, `mobile_launch_id` TEXT, `os` TEXT, `process_time` TEXT NOT NULL, `sdk_install_id` TEXT, `sdk_version` TEXT, `swid` TEXT, `throttle_level` TEXT, `timestamp` TEXT, `transaction_id` TEXT, `eventCompleted` INTEGER NOT NULL, `reporting` TEXT, `context` TEXT, `source` TEXT, `scope` TEXT, `tags` TEXT, `language` TEXT, PRIMARY KEY(`event_id`))");
        j9.a.a(connection, "INSERT INTO `_new_TelemetryEvent` (`action_name`,`browser`,`event_id`,`client_id`,`connection_type`,`conversation_id`,`detected_country`,`device_id`,`error_category`,`error_codes`,`event_end_time`,`event_start_time`,`info`,`make_model`,`mobile_launch_id`,`os`,`process_time`,`sdk_install_id`,`sdk_version`,`swid`,`throttle_level`,`timestamp`,`transaction_id`,`eventCompleted`,`reporting`,`context`,`source`,`scope`,`tags`,`language`) SELECT `action_name`,`browser`,`event_id`,`client_id`,`connection_type`,`conversation_id`,`detected_country`,`device_id`,`error_category`,`error_codes`,`event_end_time`,`event_start_time`,`info`,`make_model`,`mobile_launch_id`,`os`,`process_time`,`sdk_install_id`,`sdk_version`,`swid`,`throttle_level`,`timestamp`,`transaction_id`,`eventCompleted`,`reporting`,`context`,`source`,`scope`,`tags`,`language` FROM `TelemetryEvent`");
        j9.a.a(connection, "DROP TABLE `TelemetryEvent`");
        j9.a.a(connection, "ALTER TABLE `_new_TelemetryEvent` RENAME TO `TelemetryEvent`");
        this.callback.onPostMigrate(connection);
    }
}
