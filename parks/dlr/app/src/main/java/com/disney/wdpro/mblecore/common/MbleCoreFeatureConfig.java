package com.disney.wdpro.mblecore.common;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0017B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0013@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/mblecore/common/MbleCoreFeatureConfig;", "", "builder", "Lcom/disney/wdpro/mblecore/common/MbleCoreFeatureConfig$Builder;", "<init>", "(Lcom/disney/wdpro/mblecore/common/MbleCoreFeatureConfig$Builder;)V", "value", "Lcom/disney/wdpro/mblecore/common/MbleCoreEnvironment;", "mbleEnvironment", "getMbleEnvironment", "()Lcom/disney/wdpro/mblecore/common/MbleCoreEnvironment;", "Lcom/disney/wdpro/mblecore/common/MbleUserInfo;", "mbleUserInfo", "getMbleUserInfo", "()Lcom/disney/wdpro/mblecore/common/MbleUserInfo;", "Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;", "mbleCoreToggles", "getMbleCoreToggles", "()Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;", "Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "mbleCoreLogger", "getMbleCoreLogger", "()Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "Builder", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MbleCoreFeatureConfig {

    @NotNull
    private MbleCoreLogger mbleCoreLogger;

    @NotNull
    private MbleCoreToggles mbleCoreToggles;

    @NotNull
    private MbleCoreEnvironment mbleEnvironment;

    @NotNull
    private MbleUserInfo mbleUserInfo;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0005J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u000bJ\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u001e\u001a\u00020\u001fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006 "}, d2 = {"Lcom/disney/wdpro/mblecore/common/MbleCoreFeatureConfig$Builder;", "", "<init>", "()V", "mbleEnvironment", "Lcom/disney/wdpro/mblecore/common/MbleCoreEnvironment;", "getMbleEnvironment", "()Lcom/disney/wdpro/mblecore/common/MbleCoreEnvironment;", "setMbleEnvironment", "(Lcom/disney/wdpro/mblecore/common/MbleCoreEnvironment;)V", "mbleUserInfo", "Lcom/disney/wdpro/mblecore/common/MbleUserInfo;", "getMbleUserInfo", "()Lcom/disney/wdpro/mblecore/common/MbleUserInfo;", "setMbleUserInfo", "(Lcom/disney/wdpro/mblecore/common/MbleUserInfo;)V", "mbleCoreToggles", "Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;", "getMbleCoreToggles", "()Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;", "setMbleCoreToggles", "(Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;)V", "mbleCoreLogger", "Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "getMbleCoreLogger", "()Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "setMbleCoreLogger", "(Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;)V", "environment", "userInfo", "build", "Lcom/disney/wdpro/mblecore/common/MbleCoreFeatureConfig;", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {

        @NotNull
        private MbleCoreLogger mbleCoreLogger = new MbleCoreLogger() { // from class: com.disney.wdpro.mblecore.common.MbleCoreFeatureConfig$Builder$mbleCoreLogger$1
        };
        public MbleCoreToggles mbleCoreToggles;
        public MbleCoreEnvironment mbleEnvironment;
        public MbleUserInfo mbleUserInfo;

        @NotNull
        public final MbleCoreFeatureConfig build() {
            return new MbleCoreFeatureConfig(this, null);
        }

        @NotNull
        public final MbleCoreLogger getMbleCoreLogger() {
            return this.mbleCoreLogger;
        }

        @NotNull
        public final MbleCoreToggles getMbleCoreToggles() {
            MbleCoreToggles mbleCoreToggles = this.mbleCoreToggles;
            if (mbleCoreToggles != null) {
                return mbleCoreToggles;
            }
            Intrinsics.throwUninitializedPropertyAccessException("mbleCoreToggles");
            return null;
        }

        @NotNull
        public final MbleCoreEnvironment getMbleEnvironment() {
            MbleCoreEnvironment mbleCoreEnvironment = this.mbleEnvironment;
            if (mbleCoreEnvironment != null) {
                return mbleCoreEnvironment;
            }
            Intrinsics.throwUninitializedPropertyAccessException("mbleEnvironment");
            return null;
        }

        @NotNull
        public final MbleUserInfo getMbleUserInfo() {
            MbleUserInfo mbleUserInfo = this.mbleUserInfo;
            if (mbleUserInfo != null) {
                return mbleUserInfo;
            }
            Intrinsics.throwUninitializedPropertyAccessException("mbleUserInfo");
            return null;
        }

        /* JADX INFO: renamed from: setMbleCoreLogger, reason: collision with other method in class */
        public final void m42setMbleCoreLogger(@NotNull MbleCoreLogger mbleCoreLogger) {
            Intrinsics.checkNotNullParameter(mbleCoreLogger, "<set-?>");
            this.mbleCoreLogger = mbleCoreLogger;
        }

        /* JADX INFO: renamed from: setMbleCoreToggles, reason: collision with other method in class */
        public final void m43setMbleCoreToggles(@NotNull MbleCoreToggles mbleCoreToggles) {
            Intrinsics.checkNotNullParameter(mbleCoreToggles, "<set-?>");
            this.mbleCoreToggles = mbleCoreToggles;
        }

        /* JADX INFO: renamed from: setMbleEnvironment, reason: collision with other method in class */
        public final void m44setMbleEnvironment(@NotNull MbleCoreEnvironment mbleCoreEnvironment) {
            Intrinsics.checkNotNullParameter(mbleCoreEnvironment, "<set-?>");
            this.mbleEnvironment = mbleCoreEnvironment;
        }

        /* JADX INFO: renamed from: setMbleUserInfo, reason: collision with other method in class */
        public final void m45setMbleUserInfo(@NotNull MbleUserInfo mbleUserInfo) {
            Intrinsics.checkNotNullParameter(mbleUserInfo, "<set-?>");
            this.mbleUserInfo = mbleUserInfo;
        }

        @NotNull
        public final Builder setMbleCoreLogger(@NotNull MbleCoreLogger mbleCoreLogger) {
            Intrinsics.checkNotNullParameter(mbleCoreLogger, "mbleCoreLogger");
            this.mbleCoreLogger = mbleCoreLogger;
            return this;
        }

        @NotNull
        public final Builder setMbleCoreToggles(@NotNull MbleCoreToggles mbleCoreToggles) {
            Intrinsics.checkNotNullParameter(mbleCoreToggles, "mbleCoreToggles");
            m43setMbleCoreToggles(mbleCoreToggles);
            return this;
        }

        @NotNull
        public final Builder setMbleEnvironment(@NotNull MbleCoreEnvironment environment) {
            Intrinsics.checkNotNullParameter(environment, "environment");
            m44setMbleEnvironment(environment);
            return this;
        }

        @NotNull
        public final Builder setMbleUserInfo(@NotNull MbleUserInfo userInfo) {
            Intrinsics.checkNotNullParameter(userInfo, "userInfo");
            m45setMbleUserInfo(userInfo);
            return this;
        }
    }

    public /* synthetic */ MbleCoreFeatureConfig(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    @NotNull
    public final MbleCoreLogger getMbleCoreLogger() {
        return this.mbleCoreLogger;
    }

    @NotNull
    public final MbleCoreToggles getMbleCoreToggles() {
        return this.mbleCoreToggles;
    }

    @NotNull
    public final MbleCoreEnvironment getMbleEnvironment() {
        return this.mbleEnvironment;
    }

    @NotNull
    public final MbleUserInfo getMbleUserInfo() {
        return this.mbleUserInfo;
    }

    private MbleCoreFeatureConfig(Builder builder) {
        this.mbleEnvironment = builder.getMbleEnvironment();
        this.mbleUserInfo = builder.getMbleUserInfo();
        this.mbleCoreToggles = builder.getMbleCoreToggles();
        this.mbleCoreLogger = builder.getMbleCoreLogger();
    }
}
