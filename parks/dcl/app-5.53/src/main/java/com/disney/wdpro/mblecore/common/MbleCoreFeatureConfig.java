package com.disney.wdpro.mblecore.common;

import kotlin.Metadata;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MbleCoreFeatureConfig.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0017B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0013@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/mblecore/common/MbleCoreFeatureConfig;", "", "builder", "Lcom/disney/wdpro/mblecore/common/MbleCoreFeatureConfig$Builder;", "<init>", "(Lcom/disney/wdpro/mblecore/common/MbleCoreFeatureConfig$Builder;)V", "value", "Lcom/disney/wdpro/mblecore/common/MbleCoreEnvironment;", "mbleEnvironment", "getMbleEnvironment", "()Lcom/disney/wdpro/mblecore/common/MbleCoreEnvironment;", "Lcom/disney/wdpro/mblecore/common/MbleUserInfo;", "mbleUserInfo", "getMbleUserInfo", "()Lcom/disney/wdpro/mblecore/common/MbleUserInfo;", "Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;", "mbleCoreToggles", "getMbleCoreToggles", "()Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;", "Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "mbleCoreLogger", "getMbleCoreLogger", "()Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "Builder", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MbleCoreFeatureConfig {
    private MbleCoreLogger mbleCoreLogger;
    private MbleCoreToggles mbleCoreToggles;
    private MbleCoreEnvironment mbleEnvironment;
    private MbleUserInfo mbleUserInfo;

    public /* synthetic */ MbleCoreFeatureConfig(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    private MbleCoreFeatureConfig(Builder builder) {
        this.mbleEnvironment = builder.getMbleEnvironment();
        this.mbleUserInfo = builder.getMbleUserInfo();
        this.mbleCoreToggles = builder.getMbleCoreToggles();
        this.mbleCoreLogger = builder.getMbleCoreLogger();
    }

    public final MbleCoreEnvironment getMbleEnvironment() {
        return this.mbleEnvironment;
    }

    public final MbleUserInfo getMbleUserInfo() {
        return this.mbleUserInfo;
    }

    public final MbleCoreToggles getMbleCoreToggles() {
        return this.mbleCoreToggles;
    }

    public final MbleCoreLogger getMbleCoreLogger() {
        return this.mbleCoreLogger;
    }

    /* JADX INFO: compiled from: MbleCoreFeatureConfig.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0017\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u0006\u0010\u001bR\"\u0010\u001c\u001a\u00020\b8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b\n\u0010 R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\r\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b\u000e\u0010$R\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010%\u001a\u0004\b&\u0010'\"\u0004\b\u0012\u0010(¨\u0006)"}, d2 = {"Lcom/disney/wdpro/mblecore/common/MbleCoreFeatureConfig$Builder;", "", "<init>", "()V", "Lcom/disney/wdpro/mblecore/common/MbleCoreEnvironment;", "environment", "setMbleEnvironment", "(Lcom/disney/wdpro/mblecore/common/MbleCoreEnvironment;)Lcom/disney/wdpro/mblecore/common/MbleCoreFeatureConfig$Builder;", "Lcom/disney/wdpro/mblecore/common/MbleUserInfo;", "userInfo", "setMbleUserInfo", "(Lcom/disney/wdpro/mblecore/common/MbleUserInfo;)Lcom/disney/wdpro/mblecore/common/MbleCoreFeatureConfig$Builder;", "Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;", "mbleCoreToggles", "setMbleCoreToggles", "(Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;)Lcom/disney/wdpro/mblecore/common/MbleCoreFeatureConfig$Builder;", "Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "mbleCoreLogger", "setMbleCoreLogger", "(Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;)Lcom/disney/wdpro/mblecore/common/MbleCoreFeatureConfig$Builder;", "Lcom/disney/wdpro/mblecore/common/MbleCoreFeatureConfig;", "build", "()Lcom/disney/wdpro/mblecore/common/MbleCoreFeatureConfig;", "mbleEnvironment", "Lcom/disney/wdpro/mblecore/common/MbleCoreEnvironment;", "getMbleEnvironment", "()Lcom/disney/wdpro/mblecore/common/MbleCoreEnvironment;", "(Lcom/disney/wdpro/mblecore/common/MbleCoreEnvironment;)V", "mbleUserInfo", "Lcom/disney/wdpro/mblecore/common/MbleUserInfo;", "getMbleUserInfo", "()Lcom/disney/wdpro/mblecore/common/MbleUserInfo;", "(Lcom/disney/wdpro/mblecore/common/MbleUserInfo;)V", "Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;", "getMbleCoreToggles", "()Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;", "(Lcom/disney/wdpro/mblecore/common/MbleCoreToggles;)V", "Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "getMbleCoreLogger", "()Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;", "(Lcom/disney/wdpro/mblecore/common/MbleCoreLogger;)V", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        private MbleCoreLogger mbleCoreLogger = new MbleCoreLogger() { // from class: com.disney.wdpro.mblecore.common.MbleCoreFeatureConfig$Builder$mbleCoreLogger$1
        };
        public MbleCoreToggles mbleCoreToggles;
        public MbleCoreEnvironment mbleEnvironment;
        public MbleUserInfo mbleUserInfo;

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
        public final MbleCoreEnvironment getMbleEnvironment() throws UninitializedPropertyAccessException {
            MbleCoreEnvironment mbleCoreEnvironment = this.mbleEnvironment;
            if (mbleCoreEnvironment != null) {
                return mbleCoreEnvironment;
            }
            Intrinsics.throwUninitializedPropertyAccessException("mbleEnvironment");
            return null;
        }

        /* JADX INFO: renamed from: setMbleEnvironment, reason: collision with other method in class */
        public final void m9795setMbleEnvironment(MbleCoreEnvironment mbleCoreEnvironment) {
            Intrinsics.checkNotNullParameter(mbleCoreEnvironment, "<set-?>");
            this.mbleEnvironment = mbleCoreEnvironment;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
        public final MbleUserInfo getMbleUserInfo() throws UninitializedPropertyAccessException {
            MbleUserInfo mbleUserInfo = this.mbleUserInfo;
            if (mbleUserInfo != null) {
                return mbleUserInfo;
            }
            Intrinsics.throwUninitializedPropertyAccessException("mbleUserInfo");
            return null;
        }

        /* JADX INFO: renamed from: setMbleUserInfo, reason: collision with other method in class */
        public final void m9796setMbleUserInfo(MbleUserInfo mbleUserInfo) {
            Intrinsics.checkNotNullParameter(mbleUserInfo, "<set-?>");
            this.mbleUserInfo = mbleUserInfo;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
        public final MbleCoreToggles getMbleCoreToggles() throws UninitializedPropertyAccessException {
            MbleCoreToggles mbleCoreToggles = this.mbleCoreToggles;
            if (mbleCoreToggles != null) {
                return mbleCoreToggles;
            }
            Intrinsics.throwUninitializedPropertyAccessException("mbleCoreToggles");
            return null;
        }

        /* JADX INFO: renamed from: setMbleCoreToggles, reason: collision with other method in class */
        public final void m9794setMbleCoreToggles(MbleCoreToggles mbleCoreToggles) {
            Intrinsics.checkNotNullParameter(mbleCoreToggles, "<set-?>");
            this.mbleCoreToggles = mbleCoreToggles;
        }

        public final MbleCoreLogger getMbleCoreLogger() {
            return this.mbleCoreLogger;
        }

        public final Builder setMbleEnvironment(MbleCoreEnvironment environment) {
            Intrinsics.checkNotNullParameter(environment, "environment");
            m9795setMbleEnvironment(environment);
            return this;
        }

        public final Builder setMbleUserInfo(MbleUserInfo userInfo) {
            Intrinsics.checkNotNullParameter(userInfo, "userInfo");
            m9796setMbleUserInfo(userInfo);
            return this;
        }

        public final Builder setMbleCoreToggles(MbleCoreToggles mbleCoreToggles) {
            Intrinsics.checkNotNullParameter(mbleCoreToggles, "mbleCoreToggles");
            m9794setMbleCoreToggles(mbleCoreToggles);
            return this;
        }

        public final Builder setMbleCoreLogger(MbleCoreLogger mbleCoreLogger) {
            Intrinsics.checkNotNullParameter(mbleCoreLogger, "mbleCoreLogger");
            this.mbleCoreLogger = mbleCoreLogger;
            return this;
        }

        public final MbleCoreFeatureConfig build() {
            return new MbleCoreFeatureConfig(this, null);
        }
    }
}
