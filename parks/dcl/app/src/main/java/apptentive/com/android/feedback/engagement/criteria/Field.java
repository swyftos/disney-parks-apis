package apptentive.com.android.feedback.engagement.criteria;

import apptentive.com.android.feedback.engagement.Event;
import apptentive.com.android.feedback.utils.AppInfoKt;
import com.google.android.gms.common.Scopes;
import com.inmobile.MMEConstants;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.twilio.voice.PublisherMetadata;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.bouncycastle.bcpg.ArmoredOutputStream;

/* JADX INFO: compiled from: Field.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000î\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u000b2\u00020\u0001:\r\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017B\u0017\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u0082\u00015\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKL¨\u0006M"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field;", "", "type", "Lapptentive/com/android/feedback/engagement/criteria/Field$Type;", "description", "", "(Lapptentive/com/android/feedback/engagement/criteria/Field$Type;Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "getType", "()Lapptentive/com/android/feedback/engagement/criteria/Field$Type;", "Companion", "Type", "application", "code_point", "current_time", "device", "interactions", "is_update", "person", "random", "sdk", "time_at_install", "unknown", "Lapptentive/com/android/feedback/engagement/criteria/Field$application$build_type;", "Lapptentive/com/android/feedback/engagement/criteria/Field$application$version_code;", "Lapptentive/com/android/feedback/engagement/criteria/Field$application$version_name;", "Lapptentive/com/android/feedback/engagement/criteria/Field$code_point$invokes$total;", "Lapptentive/com/android/feedback/engagement/criteria/Field$code_point$invokes$version_code;", "Lapptentive/com/android/feedback/engagement/criteria/Field$code_point$invokes$version_name;", "Lapptentive/com/android/feedback/engagement/criteria/Field$code_point$last_invoked_at$total;", "Lapptentive/com/android/feedback/engagement/criteria/Field$current_time;", "Lapptentive/com/android/feedback/engagement/criteria/Field$device$board;", "Lapptentive/com/android/feedback/engagement/criteria/Field$device$bootloader_version;", "Lapptentive/com/android/feedback/engagement/criteria/Field$device$brand;", "Lapptentive/com/android/feedback/engagement/criteria/Field$device$build_id;", "Lapptentive/com/android/feedback/engagement/criteria/Field$device$build_type;", "Lapptentive/com/android/feedback/engagement/criteria/Field$device$carrier;", "Lapptentive/com/android/feedback/engagement/criteria/Field$device$cpu;", "Lapptentive/com/android/feedback/engagement/criteria/Field$device$current_carrier;", "Lapptentive/com/android/feedback/engagement/criteria/Field$device$custom_data;", "Lapptentive/com/android/feedback/engagement/criteria/Field$device$device;", "Lapptentive/com/android/feedback/engagement/criteria/Field$device$hardware;", "Lapptentive/com/android/feedback/engagement/criteria/Field$device$locale_country_code;", "Lapptentive/com/android/feedback/engagement/criteria/Field$device$locale_language_code;", "Lapptentive/com/android/feedback/engagement/criteria/Field$device$locale_raw;", "Lapptentive/com/android/feedback/engagement/criteria/Field$device$manufacturer;", "Lapptentive/com/android/feedback/engagement/criteria/Field$device$model;", "Lapptentive/com/android/feedback/engagement/criteria/Field$device$network_type;", "Lapptentive/com/android/feedback/engagement/criteria/Field$device$os_api_level;", "Lapptentive/com/android/feedback/engagement/criteria/Field$device$os_build;", "Lapptentive/com/android/feedback/engagement/criteria/Field$device$os_name;", "Lapptentive/com/android/feedback/engagement/criteria/Field$device$os_version;", "Lapptentive/com/android/feedback/engagement/criteria/Field$device$product;", "Lapptentive/com/android/feedback/engagement/criteria/Field$device$radio_version;", "Lapptentive/com/android/feedback/engagement/criteria/Field$device$utc_offset;", "Lapptentive/com/android/feedback/engagement/criteria/Field$device$uuid;", "Lapptentive/com/android/feedback/engagement/criteria/Field$interactions$answers$id;", "Lapptentive/com/android/feedback/engagement/criteria/Field$interactions$answers$value;", "Lapptentive/com/android/feedback/engagement/criteria/Field$interactions$current_answer$id;", "Lapptentive/com/android/feedback/engagement/criteria/Field$interactions$current_answer$value;", "Lapptentive/com/android/feedback/engagement/criteria/Field$interactions$invokes$total;", "Lapptentive/com/android/feedback/engagement/criteria/Field$interactions$invokes$version_code;", "Lapptentive/com/android/feedback/engagement/criteria/Field$interactions$invokes$version_name;", "Lapptentive/com/android/feedback/engagement/criteria/Field$interactions$last_invoked_at$total;", "Lapptentive/com/android/feedback/engagement/criteria/Field$is_update$version_code;", "Lapptentive/com/android/feedback/engagement/criteria/Field$is_update$version_name;", "Lapptentive/com/android/feedback/engagement/criteria/Field$person$custom_data;", "Lapptentive/com/android/feedback/engagement/criteria/Field$person$email;", "Lapptentive/com/android/feedback/engagement/criteria/Field$person$name;", "Lapptentive/com/android/feedback/engagement/criteria/Field$random$percent;", "Lapptentive/com/android/feedback/engagement/criteria/Field$random$percent_with_id;", "Lapptentive/com/android/feedback/engagement/criteria/Field$sdk$version;", "Lapptentive/com/android/feedback/engagement/criteria/Field$time_at_install$total;", "Lapptentive/com/android/feedback/engagement/criteria/Field$time_at_install$version_code;", "Lapptentive/com/android/feedback/engagement/criteria/Field$time_at_install$version_name;", "Lapptentive/com/android/feedback/engagement/criteria/Field$unknown;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class Field {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String description;
    private final Type type;

    /* JADX INFO: compiled from: Field.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$Type;", "", "(Ljava/lang/String;I)V", "String", "Boolean", "Number", "DateTime", ArmoredOutputStream.VERSION_HDR, "Any", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum Type {
        String,
        Boolean,
        Number,
        DateTime,
        Version,
        Any
    }

    public /* synthetic */ Field(Type type, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(type, str);
    }

    private Field(Type type, String str) {
        this.type = type;
        this.description = str;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Type getType() {
        return this.type;
    }

    /* JADX INFO: compiled from: Field.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0006"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$application;", "", "()V", "build_type", "version_code", "version_name", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class application {
        public static final application INSTANCE = new application();

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$application$build_type;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class build_type extends Field {
            public static final build_type INSTANCE = new build_type();

            private build_type() {
                super(Type.Boolean, "application build type", null);
            }
        }

        private application() {
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$application$version_code;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class version_code extends Field {
            public static final version_code INSTANCE = new version_code();

            private version_code() {
                super(Type.Number, "application versionCode", null);
            }
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$application$version_name;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class version_name extends Field {
            public static final version_name INSTANCE = new version_name();

            private version_name() {
                super(Type.Version, "application versionName", null);
            }
        }
    }

    /* JADX INFO: compiled from: Field.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$sdk;", "", "()V", "version", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class sdk {
        public static final sdk INSTANCE = new sdk();

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$sdk$version;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class version extends Field {
            public static final version INSTANCE = new version();

            private version() {
                super(Type.Version, "SDK version", null);
            }
        }

        private sdk() {
        }
    }

    /* JADX INFO: compiled from: Field.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$current_time;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class current_time extends Field {
        public static final current_time INSTANCE = new current_time();

        private current_time() {
            super(Type.DateTime, "current time", null);
        }
    }

    /* JADX INFO: compiled from: Field.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$is_update;", "", "()V", "version_code", "version_name", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class is_update {
        public static final is_update INSTANCE = new is_update();

        private is_update() {
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$is_update$version_code;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class version_code extends Field {
            public static final version_code INSTANCE = new version_code();

            private version_code() {
                super(Type.Boolean, "app version code changed", null);
            }
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$is_update$version_name;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class version_name extends Field {
            public static final version_name INSTANCE = new version_name();

            private version_name() {
                super(Type.Boolean, "app version name changed", null);
            }
        }
    }

    /* JADX INFO: compiled from: Field.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0006"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$time_at_install;", "", "()V", "total", "version_code", "version_name", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class time_at_install {
        public static final time_at_install INSTANCE = new time_at_install();

        private time_at_install() {
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$time_at_install$total;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class total extends Field {
            public static final total INSTANCE = new total();

            private total() {
                super(Type.DateTime, "time at install", null);
            }
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$time_at_install$version_code;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class version_code extends Field {
            public static final version_code INSTANCE = new version_code();

            private version_code() {
                super(Type.DateTime, "time at install for version code '" + AppInfoKt.getAppVersionCode() + '\'', null);
            }
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$time_at_install$version_name;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class version_name extends Field {
            public static final version_name INSTANCE = new version_name();

            private version_name() {
                super(Type.DateTime, "time at install for version name '" + AppInfoKt.getAppVersionName() + '\'', null);
            }
        }
    }

    /* JADX INFO: compiled from: Field.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$code_point;", "", "()V", "invokes", "last_invoked_at", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class code_point {
        public static final code_point INSTANCE = new code_point();

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0006"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$code_point$invokes;", "", "()V", "total", "version_code", "version_name", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class invokes {
            public static final invokes INSTANCE = new invokes();

            /* JADX INFO: compiled from: Field.kt */
            @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$code_point$invokes$total;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "event", "Lapptentive/com/android/feedback/engagement/Event;", "(Lapptentive/com/android/feedback/engagement/Event;)V", "getEvent", "()Lapptentive/com/android/feedback/engagement/Event;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final /* data */ class total extends Field {
                private final Event event;

                public static /* synthetic */ total copy$default(total totalVar, Event event, int i, Object obj) {
                    if ((i & 1) != 0) {
                        event = totalVar.event;
                    }
                    return totalVar.copy(event);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final Event getEvent() {
                    return this.event;
                }

                public final total copy(Event event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    return new total(event);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof total) && Intrinsics.areEqual(this.event, ((total) other).event);
                }

                public int hashCode() {
                    return this.event.hashCode();
                }

                public String toString() {
                    return "total(event=" + this.event + ')';
                }

                public final Event getEvent() {
                    return this.event;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public total(Event event) {
                    super(Type.Number, "total number of invokes for event " + event, null);
                    Intrinsics.checkNotNullParameter(event, "event");
                    this.event = event;
                }
            }

            private invokes() {
            }

            /* JADX INFO: compiled from: Field.kt */
            @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$code_point$invokes$version_code;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "event", "Lapptentive/com/android/feedback/engagement/Event;", "(Lapptentive/com/android/feedback/engagement/Event;)V", "getEvent", "()Lapptentive/com/android/feedback/engagement/Event;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final /* data */ class version_code extends Field {
                private final Event event;

                public static /* synthetic */ version_code copy$default(version_code version_codeVar, Event event, int i, Object obj) {
                    if ((i & 1) != 0) {
                        event = version_codeVar.event;
                    }
                    return version_codeVar.copy(event);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final Event getEvent() {
                    return this.event;
                }

                public final version_code copy(Event event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    return new version_code(event);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof version_code) && Intrinsics.areEqual(this.event, ((version_code) other).event);
                }

                public int hashCode() {
                    return this.event.hashCode();
                }

                public String toString() {
                    return "version_code(event=" + this.event + ')';
                }

                public final Event getEvent() {
                    return this.event;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public version_code(Event event) {
                    super(Type.Number, "number of invokes for event '" + event.getName() + "' for version code '" + AppInfoKt.getAppVersionCode() + '\'', null);
                    Intrinsics.checkNotNullParameter(event, "event");
                    this.event = event;
                }
            }

            /* JADX INFO: compiled from: Field.kt */
            @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$code_point$invokes$version_name;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "event", "Lapptentive/com/android/feedback/engagement/Event;", "(Lapptentive/com/android/feedback/engagement/Event;)V", "getEvent", "()Lapptentive/com/android/feedback/engagement/Event;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final /* data */ class version_name extends Field {
                private final Event event;

                public static /* synthetic */ version_name copy$default(version_name version_nameVar, Event event, int i, Object obj) {
                    if ((i & 1) != 0) {
                        event = version_nameVar.event;
                    }
                    return version_nameVar.copy(event);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final Event getEvent() {
                    return this.event;
                }

                public final version_name copy(Event event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    return new version_name(event);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof version_name) && Intrinsics.areEqual(this.event, ((version_name) other).event);
                }

                public int hashCode() {
                    return this.event.hashCode();
                }

                public String toString() {
                    return "version_name(event=" + this.event + ')';
                }

                public final Event getEvent() {
                    return this.event;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public version_name(Event event) {
                    super(Type.Number, "number of invokes for event '" + event.getName() + "' for version name '" + AppInfoKt.getAppVersionName() + '\'', null);
                    Intrinsics.checkNotNullParameter(event, "event");
                    this.event = event;
                }
            }
        }

        private code_point() {
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$code_point$last_invoked_at;", "", "()V", "total", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class last_invoked_at {
            public static final last_invoked_at INSTANCE = new last_invoked_at();

            /* JADX INFO: compiled from: Field.kt */
            @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$code_point$last_invoked_at$total;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "event", "Lapptentive/com/android/feedback/engagement/Event;", "(Lapptentive/com/android/feedback/engagement/Event;)V", "getEvent", "()Lapptentive/com/android/feedback/engagement/Event;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final /* data */ class total extends Field {
                private final Event event;

                public static /* synthetic */ total copy$default(total totalVar, Event event, int i, Object obj) {
                    if ((i & 1) != 0) {
                        event = totalVar.event;
                    }
                    return totalVar.copy(event);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final Event getEvent() {
                    return this.event;
                }

                public final total copy(Event event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    return new total(event);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof total) && Intrinsics.areEqual(this.event, ((total) other).event);
                }

                public int hashCode() {
                    return this.event.hashCode();
                }

                public String toString() {
                    return "total(event=" + this.event + ')';
                }

                public final Event getEvent() {
                    return this.event;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public total(Event event) {
                    super(Type.DateTime, "last time event '" + event.getName() + "' was invoked", null);
                    Intrinsics.checkNotNullParameter(event, "event");
                    this.event = event;
                }
            }

            private last_invoked_at() {
            }
        }
    }

    /* JADX INFO: compiled from: Field.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0007"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$interactions;", "", "()V", "answers", "current_answer", "invokes", "last_invoked_at", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class interactions {
        public static final interactions INSTANCE = new interactions();

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0006"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$interactions$invokes;", "", "()V", "total", "version_code", "version_name", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class invokes {
            public static final invokes INSTANCE = new invokes();

            /* JADX INFO: compiled from: Field.kt */
            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$interactions$invokes$total;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "interactionId", "", "(Ljava/lang/String;)V", "getInteractionId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final /* data */ class total extends Field {
                private final String interactionId;

                public static /* synthetic */ total copy$default(total totalVar, String str, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = totalVar.interactionId;
                    }
                    return totalVar.copy(str);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getInteractionId() {
                    return this.interactionId;
                }

                public final total copy(String interactionId) {
                    Intrinsics.checkNotNullParameter(interactionId, "interactionId");
                    return new total(interactionId);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof total) && Intrinsics.areEqual(this.interactionId, ((total) other).interactionId);
                }

                public int hashCode() {
                    return this.interactionId.hashCode();
                }

                public String toString() {
                    return "total(interactionId=" + this.interactionId + ')';
                }

                public final String getInteractionId() {
                    return this.interactionId;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public total(String interactionId) {
                    super(Type.Number, "total number of invokes for interaction id " + interactionId, null);
                    Intrinsics.checkNotNullParameter(interactionId, "interactionId");
                    this.interactionId = interactionId;
                }
            }

            private invokes() {
            }

            /* JADX INFO: compiled from: Field.kt */
            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$interactions$invokes$version_code;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "interactionId", "", "(Ljava/lang/String;)V", "getInteractionId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final /* data */ class version_code extends Field {
                private final String interactionId;

                public static /* synthetic */ version_code copy$default(version_code version_codeVar, String str, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = version_codeVar.interactionId;
                    }
                    return version_codeVar.copy(str);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getInteractionId() {
                    return this.interactionId;
                }

                public final version_code copy(String interactionId) {
                    Intrinsics.checkNotNullParameter(interactionId, "interactionId");
                    return new version_code(interactionId);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof version_code) && Intrinsics.areEqual(this.interactionId, ((version_code) other).interactionId);
                }

                public int hashCode() {
                    return this.interactionId.hashCode();
                }

                public String toString() {
                    return "version_code(interactionId=" + this.interactionId + ')';
                }

                public final String getInteractionId() {
                    return this.interactionId;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public version_code(String interactionId) {
                    super(Type.Number, "number of invokes for interaction id '" + interactionId + "' for version code '" + AppInfoKt.getAppVersionCode() + '\'', null);
                    Intrinsics.checkNotNullParameter(interactionId, "interactionId");
                    this.interactionId = interactionId;
                }
            }

            /* JADX INFO: compiled from: Field.kt */
            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$interactions$invokes$version_name;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "interactionId", "", "(Ljava/lang/String;)V", "getInteractionId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final /* data */ class version_name extends Field {
                private final String interactionId;

                public static /* synthetic */ version_name copy$default(version_name version_nameVar, String str, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = version_nameVar.interactionId;
                    }
                    return version_nameVar.copy(str);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getInteractionId() {
                    return this.interactionId;
                }

                public final version_name copy(String interactionId) {
                    Intrinsics.checkNotNullParameter(interactionId, "interactionId");
                    return new version_name(interactionId);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof version_name) && Intrinsics.areEqual(this.interactionId, ((version_name) other).interactionId);
                }

                public int hashCode() {
                    return this.interactionId.hashCode();
                }

                public String toString() {
                    return "version_name(interactionId=" + this.interactionId + ')';
                }

                public final String getInteractionId() {
                    return this.interactionId;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public version_name(String interactionId) {
                    super(Type.Number, "number of invokes for interaction id '" + interactionId + "' for version name '" + AppInfoKt.getAppVersionName() + '\'', null);
                    Intrinsics.checkNotNullParameter(interactionId, "interactionId");
                    this.interactionId = interactionId;
                }
            }
        }

        private interactions() {
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$interactions$last_invoked_at;", "", "()V", "total", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class last_invoked_at {
            public static final last_invoked_at INSTANCE = new last_invoked_at();

            /* JADX INFO: compiled from: Field.kt */
            @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0002\u0010\u0005J\r\u0010\b\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\u0017\u0010\t\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$interactions$last_invoked_at$total;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "interactionId", "", "Lapptentive/com/android/feedback/engagement/interactions/InteractionId;", "(Ljava/lang/String;)V", "getInteractionId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final /* data */ class total extends Field {
                private final String interactionId;

                public static /* synthetic */ total copy$default(total totalVar, String str, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = totalVar.interactionId;
                    }
                    return totalVar.copy(str);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getInteractionId() {
                    return this.interactionId;
                }

                public final total copy(String interactionId) {
                    Intrinsics.checkNotNullParameter(interactionId, "interactionId");
                    return new total(interactionId);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof total) && Intrinsics.areEqual(this.interactionId, ((total) other).interactionId);
                }

                public int hashCode() {
                    return this.interactionId.hashCode();
                }

                public String toString() {
                    return "total(interactionId=" + this.interactionId + ')';
                }

                public final String getInteractionId() {
                    return this.interactionId;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public total(String interactionId) {
                    super(Type.DateTime, "last time interaction id '" + interactionId + "' was invoked", null);
                    Intrinsics.checkNotNullParameter(interactionId, "interactionId");
                    this.interactionId = interactionId;
                }
            }

            private last_invoked_at() {
            }
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$interactions$answers;", "", "()V", "id", "value", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class answers {
            public static final answers INSTANCE = new answers();

            /* JADX INFO: compiled from: Field.kt */
            @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0002\u0010\u0005J\r\u0010\b\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\u0017\u0010\t\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$interactions$answers$id;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "responseId", "", "Lapptentive/com/android/feedback/engagement/interactions/InteractionId;", "(Ljava/lang/String;)V", "getResponseId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final /* data */ class id extends Field {
                private final String responseId;

                public static /* synthetic */ id copy$default(id idVar, String str, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = idVar.responseId;
                    }
                    return idVar.copy(str);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getResponseId() {
                    return this.responseId;
                }

                public final id copy(String responseId) {
                    Intrinsics.checkNotNullParameter(responseId, "responseId");
                    return new id(responseId);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof id) && Intrinsics.areEqual(this.responseId, ((id) other).responseId);
                }

                public int hashCode() {
                    return this.responseId.hashCode();
                }

                public String toString() {
                    return "id(responseId=" + this.responseId + ')';
                }

                public final String getResponseId() {
                    return this.responseId;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public id(String responseId) {
                    super(Type.Any, "answer id responseId:" + responseId, null);
                    Intrinsics.checkNotNullParameter(responseId, "responseId");
                    this.responseId = responseId;
                }
            }

            private answers() {
            }

            /* JADX INFO: compiled from: Field.kt */
            @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0002\u0010\u0005J\r\u0010\b\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\u0017\u0010\t\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$interactions$answers$value;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "responseId", "", "Lapptentive/com/android/feedback/engagement/interactions/InteractionId;", "(Ljava/lang/String;)V", "getResponseId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final /* data */ class value extends Field {
                private final String responseId;

                public static /* synthetic */ value copy$default(value valueVar, String str, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = valueVar.responseId;
                    }
                    return valueVar.copy(str);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getResponseId() {
                    return this.responseId;
                }

                public final value copy(String responseId) {
                    Intrinsics.checkNotNullParameter(responseId, "responseId");
                    return new value(responseId);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof value) && Intrinsics.areEqual(this.responseId, ((value) other).responseId);
                }

                public int hashCode() {
                    return this.responseId.hashCode();
                }

                public String toString() {
                    return "value(responseId=" + this.responseId + ')';
                }

                public final String getResponseId() {
                    return this.responseId;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public value(String responseId) {
                    super(Type.Any, "answer value responseId:" + responseId, null);
                    Intrinsics.checkNotNullParameter(responseId, "responseId");
                    this.responseId = responseId;
                }
            }
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$interactions$current_answer;", "", "()V", "id", "value", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class current_answer {
            public static final current_answer INSTANCE = new current_answer();

            /* JADX INFO: compiled from: Field.kt */
            @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0002\u0010\u0005J\r\u0010\b\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\u0017\u0010\t\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$interactions$current_answer$id;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "responseId", "", "Lapptentive/com/android/feedback/engagement/interactions/InteractionId;", "(Ljava/lang/String;)V", "getResponseId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final /* data */ class id extends Field {
                private final String responseId;

                public static /* synthetic */ id copy$default(id idVar, String str, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = idVar.responseId;
                    }
                    return idVar.copy(str);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getResponseId() {
                    return this.responseId;
                }

                public final id copy(String responseId) {
                    Intrinsics.checkNotNullParameter(responseId, "responseId");
                    return new id(responseId);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof id) && Intrinsics.areEqual(this.responseId, ((id) other).responseId);
                }

                public int hashCode() {
                    return this.responseId.hashCode();
                }

                public String toString() {
                    return "id(responseId=" + this.responseId + ')';
                }

                public final String getResponseId() {
                    return this.responseId;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public id(String responseId) {
                    super(Type.Any, "current answer id responseId:" + responseId, null);
                    Intrinsics.checkNotNullParameter(responseId, "responseId");
                    this.responseId = responseId;
                }
            }

            private current_answer() {
            }

            /* JADX INFO: compiled from: Field.kt */
            @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0002\u0010\u0005J\r\u0010\b\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\u0017\u0010\t\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$interactions$current_answer$value;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "responseId", "", "Lapptentive/com/android/feedback/engagement/interactions/InteractionId;", "(Ljava/lang/String;)V", "getResponseId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final /* data */ class value extends Field {
                private final String responseId;

                public static /* synthetic */ value copy$default(value valueVar, String str, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = valueVar.responseId;
                    }
                    return valueVar.copy(str);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getResponseId() {
                    return this.responseId;
                }

                public final value copy(String responseId) {
                    Intrinsics.checkNotNullParameter(responseId, "responseId");
                    return new value(responseId);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof value) && Intrinsics.areEqual(this.responseId, ((value) other).responseId);
                }

                public int hashCode() {
                    return this.responseId.hashCode();
                }

                public String toString() {
                    return "value(responseId=" + this.responseId + ')';
                }

                public final String getResponseId() {
                    return this.responseId;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public value(String responseId) {
                    super(Type.Any, "current answer value responseId:" + responseId, null);
                    Intrinsics.checkNotNullParameter(responseId, "responseId");
                    this.responseId = responseId;
                }
            }
        }
    }

    /* JADX INFO: compiled from: Field.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0006"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$person;", "", "()V", "custom_data", Scopes.EMAIL, "name", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class person {
        public static final person INSTANCE = new person();

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$person$name;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class name extends Field {
            public static final name INSTANCE = new name();

            private name() {
                super(Type.String, "person name", null);
            }
        }

        private person() {
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$person$email;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class email extends Field {
            public static final email INSTANCE = new email();

            private email() {
                super(Type.String, "person email", null);
            }
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$person$custom_data;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "key", "", "(Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final /* data */ class custom_data extends Field {
            private final String key;

            public static /* synthetic */ custom_data copy$default(custom_data custom_dataVar, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = custom_dataVar.key;
                }
                return custom_dataVar.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getKey() {
                return this.key;
            }

            public final custom_data copy(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return new custom_data(key);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof custom_data) && Intrinsics.areEqual(this.key, ((custom_data) other).key);
            }

            public int hashCode() {
                return this.key.hashCode();
            }

            public String toString() {
                return "custom_data(key=" + this.key + ')';
            }

            public final String getKey() {
                return this.key;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public custom_data(String key) {
                super(Type.Any, "person custom_data[" + key + AbstractJsonLexerKt.END_LIST, null);
                Intrinsics.checkNotNullParameter(key, "key");
                this.key = key;
            }
        }
    }

    /* JADX INFO: compiled from: Field.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u001b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0019\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001bB\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u001c"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$device;", "", "()V", "board", "bootloader_version", "brand", "build_id", "build_type", AnalyticsAttribute.CARRIER_ATTRIBUTE, "cpu", "current_carrier", "custom_data", "device", "hardware", "locale_country_code", "locale_language_code", "locale_raw", "manufacturer", MMEConstants.ML_MODEL, "network_type", "os_api_level", "os_build", PublisherMetadata.OS_NAME, "os_version", "product", "radio_version", "utc_offset", "uuid", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class device {
        public static final device INSTANCE = new device();

        private device() {
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$device$os_name;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class os_name extends Field {
            public static final os_name INSTANCE = new os_name();

            private os_name() {
                super(Type.String, "device OS", null);
            }
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$device$os_version;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class os_version extends Field {
            public static final os_version INSTANCE = new os_version();

            private os_version() {
                super(Type.Version, "device OS version", null);
            }
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$device$os_build;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class os_build extends Field {
            public static final os_build INSTANCE = new os_build();

            private os_build() {
                super(Type.String, "device OS build", null);
            }
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$device$manufacturer;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class manufacturer extends Field {
            public static final manufacturer INSTANCE = new manufacturer();

            private manufacturer() {
                super(Type.String, "device manufacturer", null);
            }
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$device$model;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class model extends Field {
            public static final model INSTANCE = new model();

            private model() {
                super(Type.String, "device model", null);
            }
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$device$board;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class board extends Field {
            public static final board INSTANCE = new board();

            private board() {
                super(Type.String, "device board", null);
            }
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$device$product;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class product extends Field {
            public static final product INSTANCE = new product();

            private product() {
                super(Type.String, "device product", null);
            }
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$device$brand;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class brand extends Field {
            public static final brand INSTANCE = new brand();

            private brand() {
                super(Type.String, "device brand", null);
            }
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$device$cpu;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class cpu extends Field {
            public static final cpu INSTANCE = new cpu();

            private cpu() {
                super(Type.String, "device CPU", null);
            }
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$device$hardware;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class hardware extends Field {
            public static final hardware INSTANCE = new hardware();

            private hardware() {
                super(Type.String, "device hardware", null);
            }
        }

        /* JADX INFO: renamed from: apptentive.com.android.feedback.engagement.criteria.Field$device$device, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$device$device;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class C0056device extends Field {
            public static final C0056device INSTANCE = new C0056device();

            private C0056device() {
                super(Type.String, "device", null);
            }
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$device$uuid;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class uuid extends Field {
            public static final uuid INSTANCE = new uuid();

            private uuid() {
                super(Type.String, "device UUID", null);
            }
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$device$carrier;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class carrier extends Field {
            public static final carrier INSTANCE = new carrier();

            private carrier() {
                super(Type.String, "device carrier", null);
            }
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$device$current_carrier;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class current_carrier extends Field {
            public static final current_carrier INSTANCE = new current_carrier();

            private current_carrier() {
                super(Type.String, "device current carrier", null);
            }
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$device$network_type;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class network_type extends Field {
            public static final network_type INSTANCE = new network_type();

            private network_type() {
                super(Type.String, "device network type", null);
            }
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$device$build_type;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class build_type extends Field {
            public static final build_type INSTANCE = new build_type();

            private build_type() {
                super(Type.String, "device build type", null);
            }
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$device$build_id;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class build_id extends Field {
            public static final build_id INSTANCE = new build_id();

            private build_id() {
                super(Type.String, "device build id", null);
            }
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$device$bootloader_version;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class bootloader_version extends Field {
            public static final bootloader_version INSTANCE = new bootloader_version();

            private bootloader_version() {
                super(Type.Version, "device bootloader version", null);
            }
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$device$radio_version;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class radio_version extends Field {
            public static final radio_version INSTANCE = new radio_version();

            private radio_version() {
                super(Type.Version, "device radio version", null);
            }
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$device$locale_country_code;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class locale_country_code extends Field {
            public static final locale_country_code INSTANCE = new locale_country_code();

            private locale_country_code() {
                super(Type.String, "device country code", null);
            }
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$device$locale_language_code;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class locale_language_code extends Field {
            public static final locale_language_code INSTANCE = new locale_language_code();

            private locale_language_code() {
                super(Type.String, "device language code", null);
            }
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$device$locale_raw;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class locale_raw extends Field {
            public static final locale_raw INSTANCE = new locale_raw();

            private locale_raw() {
                super(Type.String, "device locale", null);
            }
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$device$os_api_level;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class os_api_level extends Field {
            public static final os_api_level INSTANCE = new os_api_level();

            private os_api_level() {
                super(Type.String, "device OS API level", null);
            }
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$device$utc_offset;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class utc_offset extends Field {
            public static final utc_offset INSTANCE = new utc_offset();

            private utc_offset() {
                super(Type.String, "device UTC offset", null);
            }
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$device$custom_data;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "key", "", "(Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final /* data */ class custom_data extends Field {
            private final String key;

            public static /* synthetic */ custom_data copy$default(custom_data custom_dataVar, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = custom_dataVar.key;
                }
                return custom_dataVar.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getKey() {
                return this.key;
            }

            public final custom_data copy(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return new custom_data(key);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof custom_data) && Intrinsics.areEqual(this.key, ((custom_data) other).key);
            }

            public int hashCode() {
                return this.key.hashCode();
            }

            public String toString() {
                return "custom_data(key=" + this.key + ')';
            }

            public final String getKey() {
                return this.key;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public custom_data(String key) {
                super(Type.Any, "device custom_data[" + key + AbstractJsonLexerKt.END_LIST, null);
                Intrinsics.checkNotNullParameter(key, "key");
                this.key = key;
            }
        }
    }

    /* JADX INFO: compiled from: Field.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$random;", "", "()V", "percent", "percent_with_id", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class random {
        public static final random INSTANCE = new random();

        private random() {
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$random$percent;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "()V", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class percent extends Field {
            public static final percent INSTANCE = new percent();

            private percent() {
                super(Type.Number, "random sample percentage", null);
            }
        }

        /* JADX INFO: compiled from: Field.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$random$percent_with_id;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "randomPercentId", "", "(Ljava/lang/String;)V", "getRandomPercentId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final /* data */ class percent_with_id extends Field {
            private final String randomPercentId;

            public static /* synthetic */ percent_with_id copy$default(percent_with_id percent_with_idVar, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = percent_with_idVar.randomPercentId;
                }
                return percent_with_idVar.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getRandomPercentId() {
                return this.randomPercentId;
            }

            public final percent_with_id copy(String randomPercentId) {
                Intrinsics.checkNotNullParameter(randomPercentId, "randomPercentId");
                return new percent_with_id(randomPercentId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof percent_with_id) && Intrinsics.areEqual(this.randomPercentId, ((percent_with_id) other).randomPercentId);
            }

            public int hashCode() {
                return this.randomPercentId.hashCode();
            }

            public String toString() {
                return "percent_with_id(randomPercentId=" + this.randomPercentId + ')';
            }

            public final String getRandomPercentId() {
                return this.randomPercentId;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public percent_with_id(String randomPercentId) {
                super(Type.Number, "random sample percentage for id: " + randomPercentId, null);
                Intrinsics.checkNotNullParameter(randomPercentId, "randomPercentId");
                this.randomPercentId = randomPercentId;
            }
        }
    }

    /* JADX INFO: compiled from: Field.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$unknown;", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "path", "", "(Ljava/lang/String;)V", "getPath", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class unknown extends Field {
        private final String path;

        public static /* synthetic */ unknown copy$default(unknown unknownVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = unknownVar.path;
            }
            return unknownVar.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPath() {
            return this.path;
        }

        public final unknown copy(String path) {
            Intrinsics.checkNotNullParameter(path, "path");
            return new unknown(path);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof unknown) && Intrinsics.areEqual(this.path, ((unknown) other).path);
        }

        public int hashCode() {
            return this.path.hashCode();
        }

        public String toString() {
            return "unknown(path=" + this.path + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public unknown(String path) {
            super(Type.Any, "unknown path " + path, null);
            Intrinsics.checkNotNullParameter(path, "path");
            this.path = path;
        }

        public final String getPath() {
            return this.path;
        }
    }

    /* JADX INFO: compiled from: Field.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/Field$Companion;", "", "()V", "parse", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "path", "", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x005b, code lost:
        
            if (r14.equals("release") == false) goto L327;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0065, code lost:
        
            if (r14.equals("debug") == false) goto L327;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x006b, code lost:
        
            return apptentive.com.android.feedback.engagement.criteria.Field.application.build_type.INSTANCE;
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Field parse(String path) {
            Intrinsics.checkNotNullParameter(path, "path");
            List listSplit$default = StringsKt.split$default((CharSequence) path, new String[]{"/"}, false, 0, 6, (Object) null);
            String str = (String) listSplit$default.get(0);
            switch (str.hashCode()) {
                case -1335157162:
                    if (str.equals("device")) {
                        String str2 = (String) listSplit$default.get(1);
                        switch (str2.hashCode()) {
                            case -1995416901:
                                if (str2.equals("locale_country_code")) {
                                    return device.locale_country_code.INSTANCE;
                                }
                                break;
                            case -1969347631:
                                if (str2.equals("manufacturer")) {
                                    return device.manufacturer.INSTANCE;
                                }
                                break;
                            case -1876337634:
                                if (str2.equals("bootloader_version")) {
                                    return device.bootloader_version.INSTANCE;
                                }
                                break;
                            case -1778017352:
                                if (str2.equals("custom_data")) {
                                    return new device.custom_data((String) listSplit$default.get(2));
                                }
                                break;
                            case -1430655860:
                                if (str2.equals("build_id")) {
                                    return device.build_id.INSTANCE;
                                }
                                break;
                            case -1335157162:
                                if (str2.equals("device")) {
                                    return device.C0056device.INSTANCE;
                                }
                                break;
                            case -1182845946:
                                if (str2.equals(PublisherMetadata.OS_NAME)) {
                                    return device.os_name.INSTANCE;
                                }
                                break;
                            case -809769649:
                                if (str2.equals("locale_language_code")) {
                                    return device.locale_language_code.INSTANCE;
                                }
                                break;
                            case -618530684:
                                if (str2.equals("os_api_level")) {
                                    return device.os_api_level.INSTANCE;
                                }
                                break;
                            case -470395285:
                                if (str2.equals("build_type")) {
                                    return device.build_type.INSTANCE;
                                }
                                break;
                            case -309474065:
                                if (str2.equals("product")) {
                                    return device.product.INSTANCE;
                                }
                                break;
                            case -19457365:
                                if (str2.equals("network_type")) {
                                    return device.network_type.INSTANCE;
                                }
                                break;
                            case 98728:
                                if (str2.equals("cpu")) {
                                    return device.cpu.INSTANCE;
                                }
                                break;
                            case 3601339:
                                if (str2.equals("uuid")) {
                                    return device.uuid.INSTANCE;
                                }
                                break;
                            case 93908710:
                                if (str2.equals("board")) {
                                    return device.board.INSTANCE;
                                }
                                break;
                            case 93997959:
                                if (str2.equals("brand")) {
                                    return device.brand.INSTANCE;
                                }
                                break;
                            case 104069929:
                                if (str2.equals(MMEConstants.ML_MODEL)) {
                                    return device.model.INSTANCE;
                                }
                                break;
                            case 116909544:
                                if (str2.equals("hardware")) {
                                    return device.hardware.INSTANCE;
                                }
                                break;
                            case 554360568:
                                if (str2.equals(AnalyticsAttribute.CARRIER_ATTRIBUTE)) {
                                    return device.carrier.INSTANCE;
                                }
                                break;
                            case 672836989:
                                if (str2.equals("os_version")) {
                                    return device.os_version.INSTANCE;
                                }
                                break;
                            case 806468146:
                                if (str2.equals("current_carrier")) {
                                    return device.current_carrier.INSTANCE;
                                }
                                break;
                            case 1308637379:
                                if (str2.equals("locale_raw")) {
                                    return device.locale_raw.INSTANCE;
                                }
                                break;
                            case 1699658638:
                                if (str2.equals("utc_offset")) {
                                    return device.utc_offset.INSTANCE;
                                }
                                break;
                            case 1733209236:
                                if (str2.equals("radio_version")) {
                                    return device.radio_version.INSTANCE;
                                }
                                break;
                            case 1975991379:
                                if (str2.equals("os_build")) {
                                    return device.os_build.INSTANCE;
                                }
                                break;
                        }
                    }
                    break;
                case -991716523:
                    if (str.equals("person")) {
                        String str3 = (String) listSplit$default.get(1);
                        int iHashCode = str3.hashCode();
                        if (iHashCode != -1778017352) {
                            if (iHashCode != 3373707) {
                                if (iHashCode == 96619420 && str3.equals(Scopes.EMAIL)) {
                                    return person.email.INSTANCE;
                                }
                            } else if (str3.equals("name")) {
                                return person.name.INSTANCE;
                            }
                        } else if (str3.equals("custom_data")) {
                            return new person.custom_data((String) listSplit$default.get(2));
                        }
                    }
                    break;
                case -938285885:
                    if (str.equals("random")) {
                        if (Intrinsics.areEqual(listSplit$default.get(1), "percent")) {
                            return random.percent.INSTANCE;
                        }
                        String str4 = (String) listSplit$default.get(1);
                        if (Intrinsics.areEqual(listSplit$default.get(2), "percent")) {
                            return new random.percent_with_id(str4);
                        }
                    }
                    break;
                case -581402434:
                    if (str.equals("code_point")) {
                        Event event = Event.INSTANCE.parse((String) listSplit$default.get(1));
                        String str5 = (String) listSplit$default.get(2);
                        if (Intrinsics.areEqual(str5, "invokes")) {
                            String str6 = (String) listSplit$default.get(3);
                            int iHashCode2 = str6.hashCode();
                            if (iHashCode2 != -102985484) {
                                if (iHashCode2 != -102670958) {
                                    if (iHashCode2 == 110549828 && str6.equals("total")) {
                                        return new code_point.invokes.total(event);
                                    }
                                } else if (str6.equals("version_name")) {
                                    return new code_point.invokes.version_name(event);
                                }
                            } else if (str6.equals("version_code")) {
                                return new code_point.invokes.version_code(event);
                            }
                        } else if (Intrinsics.areEqual(str5, "last_invoked_at") && Intrinsics.areEqual((String) listSplit$default.get(3), "total")) {
                            return new code_point.last_invoked_at.total(event);
                        }
                    }
                    break;
                case -374807170:
                    if (str.equals("is_update")) {
                        String str7 = (String) listSplit$default.get(1);
                        if (Intrinsics.areEqual(str7, "version_code")) {
                            return is_update.version_code.INSTANCE;
                        }
                        if (Intrinsics.areEqual(str7, "version_name")) {
                            return is_update.version_name.INSTANCE;
                        }
                    }
                    break;
                case -214555071:
                    if (str.equals("time_at_install")) {
                        String str8 = (String) listSplit$default.get(1);
                        int iHashCode3 = str8.hashCode();
                        if (iHashCode3 != -102985484) {
                            if (iHashCode3 != -102670958) {
                                if (iHashCode3 == 110549828 && str8.equals("total")) {
                                    return time_at_install.total.INSTANCE;
                                }
                            } else if (str8.equals("version_name")) {
                                return time_at_install.version_name.INSTANCE;
                            }
                        } else if (str8.equals("version_code")) {
                            return time_at_install.version_code.INSTANCE;
                        }
                    }
                    break;
                case 113722:
                    if (str.equals("sdk") && Intrinsics.areEqual((String) listSplit$default.get(1), "version")) {
                        return sdk.version.INSTANCE;
                    }
                    break;
                case 1332671649:
                    if (str.equals("interactions")) {
                        String str9 = (String) listSplit$default.get(1);
                        String str10 = (String) listSplit$default.get(2);
                        switch (str10.hashCode()) {
                            case -1958865596:
                                if (str10.equals("current_answer")) {
                                    String str11 = (String) listSplit$default.get(3);
                                    if (Intrinsics.areEqual(str11, "id")) {
                                        return new interactions.current_answer.id(str9);
                                    }
                                    if (Intrinsics.areEqual(str11, "value")) {
                                        return new interactions.current_answer.value(str9);
                                    }
                                }
                                break;
                            case -847398795:
                                if (str10.equals("answers")) {
                                    String str12 = (String) listSplit$default.get(3);
                                    if (Intrinsics.areEqual(str12, "id")) {
                                        return new interactions.answers.id(str9);
                                    }
                                    if (Intrinsics.areEqual(str12, "value")) {
                                        return new interactions.answers.value(str9);
                                    }
                                }
                                break;
                            case -716335185:
                                if (str10.equals("last_invoked_at") && Intrinsics.areEqual((String) listSplit$default.get(3), "total")) {
                                    return new interactions.last_invoked_at.total(str9);
                                }
                                break;
                            case 1960200955:
                                if (str10.equals("invokes")) {
                                    String str13 = (String) listSplit$default.get(3);
                                    int iHashCode4 = str13.hashCode();
                                    if (iHashCode4 != -102985484) {
                                        if (iHashCode4 != -102670958) {
                                            if (iHashCode4 == 110549828 && str13.equals("total")) {
                                                return new interactions.invokes.total(str9);
                                            }
                                        } else if (str13.equals("version_name")) {
                                            return new interactions.invokes.version_name(str9);
                                        }
                                    } else if (str13.equals("version_code")) {
                                        return new interactions.invokes.version_code(str9);
                                    }
                                }
                                break;
                        }
                    }
                    break;
                case 1468912083:
                    if (str.equals("current_time")) {
                        return current_time.INSTANCE;
                    }
                    break;
                case 1554253136:
                    if (str.equals("application")) {
                        String str14 = (String) listSplit$default.get(1);
                        switch (str14.hashCode()) {
                            case -102985484:
                                if (str14.equals("version_code")) {
                                    return application.version_code.INSTANCE;
                                }
                                break;
                            case -102670958:
                                if (str14.equals("version_name")) {
                                    return application.version_name.INSTANCE;
                                }
                                break;
                            case 95458899:
                                break;
                            case 1090594823:
                                break;
                        }
                    }
                    break;
            }
            return new unknown(path);
        }
    }
}
