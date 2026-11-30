package com.disney.hkdlar;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001:\u0001\fB\u0011\b\u0014\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/hkdlar/HKDLARConfiguration;", C4Constants.LogDomain.DEFAULT, "hkdlReservationConfigurationBuilder", "Lcom/disney/hkdlar/HKDLARConfiguration$Builder;", "<init>", "(Lcom/disney/hkdlar/HKDLARConfiguration$Builder;)V", "hkdlARNavEntriesBuilderProvider", "Lcom/disney/hkdlar/HKDLARNavEntriesBuilderProvider;", "getHkdlARNavEntriesBuilderProvider", "()Lcom/disney/hkdlar/HKDLARNavEntriesBuilderProvider;", "setHkdlARNavEntriesBuilderProvider", "(Lcom/disney/hkdlar/HKDLARNavEntriesBuilderProvider;)V", "Builder", "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class HKDLARConfiguration {
    private HKDLARNavEntriesBuilderProvider hkdlARNavEntriesBuilderProvider;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0005J\b\u0010\u000b\u001a\u00020\fH\u0016R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086.¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/disney/hkdlar/HKDLARConfiguration$Builder;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "value", "Lcom/disney/hkdlar/HKDLARNavEntriesBuilderProvider;", "hkdlARNavEntriesBuilderProvider", "getHkdlARNavEntriesBuilderProvider", "()Lcom/disney/hkdlar/HKDLARNavEntriesBuilderProvider;", "withHKDLARNavEntriesBuilderProvider", "provider", "build", "Lcom/disney/hkdlar/HKDLARConfiguration;", "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nHKDLARConfiguration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HKDLARConfiguration.kt\ncom/disney/hkdlar/HKDLARConfiguration$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,20:1\n1#2:21\n*E\n"})
    public static class Builder {
        private HKDLARNavEntriesBuilderProvider hkdlARNavEntriesBuilderProvider;

        public HKDLARConfiguration build() {
            return new HKDLARConfiguration(this);
        }

        public final HKDLARNavEntriesBuilderProvider getHkdlARNavEntriesBuilderProvider() {
            HKDLARNavEntriesBuilderProvider hKDLARNavEntriesBuilderProvider = this.hkdlARNavEntriesBuilderProvider;
            if (hKDLARNavEntriesBuilderProvider != null) {
                return hKDLARNavEntriesBuilderProvider;
            }
            Intrinsics.throwUninitializedPropertyAccessException("hkdlARNavEntriesBuilderProvider");
            return null;
        }

        public final Builder withHKDLARNavEntriesBuilderProvider(HKDLARNavEntriesBuilderProvider provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            this.hkdlARNavEntriesBuilderProvider = provider;
            return this;
        }
    }

    protected HKDLARConfiguration(Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "hkdlReservationConfigurationBuilder");
        this.hkdlARNavEntriesBuilderProvider = builder.getHkdlARNavEntriesBuilderProvider();
    }

    public final HKDLARNavEntriesBuilderProvider getHkdlARNavEntriesBuilderProvider() {
        return this.hkdlARNavEntriesBuilderProvider;
    }

    public final void setHkdlARNavEntriesBuilderProvider(HKDLARNavEntriesBuilderProvider hKDLARNavEntriesBuilderProvider) {
        Intrinsics.checkNotNullParameter(hKDLARNavEntriesBuilderProvider, "<set-?>");
        this.hkdlARNavEntriesBuilderProvider = hKDLARNavEntriesBuilderProvider;
    }
}
