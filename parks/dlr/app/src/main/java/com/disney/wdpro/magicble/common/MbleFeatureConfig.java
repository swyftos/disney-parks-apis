package com.disney.wdpro.magicble.common;

import com.disney.wdpro.mblecore.common.MbleCoreEnvironment;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u000bB\u0011\b\u0012\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/magicble/common/MbleFeatureConfig;", "", "builder", "Lcom/disney/wdpro/magicble/common/MbleFeatureConfig$Builder;", "<init>", "(Lcom/disney/wdpro/magicble/common/MbleFeatureConfig$Builder;)V", "value", "Lcom/disney/wdpro/mblecore/common/MbleCoreEnvironment;", "mbleCoreEnvironment", "getMbleCoreEnvironment", "()Lcom/disney/wdpro/mblecore/common/MbleCoreEnvironment;", "Builder", "magic-ble-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MbleFeatureConfig {

    @NotNull
    private MbleCoreEnvironment mbleCoreEnvironment;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0005J\u0006\u0010\u000b\u001a\u00020\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/magicble/common/MbleFeatureConfig$Builder;", "", "<init>", "()V", "mbleCoreEnvironment", "Lcom/disney/wdpro/mblecore/common/MbleCoreEnvironment;", "getMbleCoreEnvironment", "()Lcom/disney/wdpro/mblecore/common/MbleCoreEnvironment;", "setMbleCoreEnvironment", "(Lcom/disney/wdpro/mblecore/common/MbleCoreEnvironment;)V", "environment", "build", "Lcom/disney/wdpro/magicble/common/MbleFeatureConfig;", "magic-ble-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public MbleCoreEnvironment mbleCoreEnvironment;

        @NotNull
        public final MbleFeatureConfig build() {
            return new MbleFeatureConfig(this, null);
        }

        @NotNull
        public final MbleCoreEnvironment getMbleCoreEnvironment() {
            MbleCoreEnvironment mbleCoreEnvironment = this.mbleCoreEnvironment;
            if (mbleCoreEnvironment != null) {
                return mbleCoreEnvironment;
            }
            Intrinsics.throwUninitializedPropertyAccessException("mbleCoreEnvironment");
            return null;
        }

        /* JADX INFO: renamed from: setMbleCoreEnvironment, reason: collision with other method in class */
        public final void m16setMbleCoreEnvironment(@NotNull MbleCoreEnvironment mbleCoreEnvironment) {
            Intrinsics.checkNotNullParameter(mbleCoreEnvironment, "<set-?>");
            this.mbleCoreEnvironment = mbleCoreEnvironment;
        }

        @NotNull
        public final Builder setMbleCoreEnvironment(@NotNull MbleCoreEnvironment environment) {
            Intrinsics.checkNotNullParameter(environment, "environment");
            m16setMbleCoreEnvironment(environment);
            return this;
        }
    }

    public /* synthetic */ MbleFeatureConfig(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    @NotNull
    public final MbleCoreEnvironment getMbleCoreEnvironment() {
        return this.mbleCoreEnvironment;
    }

    private MbleFeatureConfig(Builder builder) {
        this.mbleCoreEnvironment = builder.getMbleCoreEnvironment();
    }
}
