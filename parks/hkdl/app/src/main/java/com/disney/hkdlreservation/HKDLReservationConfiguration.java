package com.disney.hkdlreservation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001:\u0001\fB\u0011\b\u0014\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/hkdlreservation/HKDLReservationConfiguration;", "", "hkdlReservationConfigurationBuilder", "Lcom/disney/hkdlreservation/HKDLReservationConfiguration$Builder;", "<init>", "(Lcom/disney/hkdlreservation/HKDLReservationConfiguration$Builder;)V", "hkdlReservationNavEntriesBuilderProvider", "Lcom/disney/hkdlreservation/HKDLReservationNavEntriesBuilderProvider;", "getHkdlReservationNavEntriesBuilderProvider", "()Lcom/disney/hkdlreservation/HKDLReservationNavEntriesBuilderProvider;", "setHkdlReservationNavEntriesBuilderProvider", "(Lcom/disney/hkdlreservation/HKDLReservationNavEntriesBuilderProvider;)V", "Builder", "hkdl-reservation-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class HKDLReservationConfiguration {
    public static final int $stable = 8;
    private HKDLReservationNavEntriesBuilderProvider hkdlReservationNavEntriesBuilderProvider;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0005J\b\u0010\u000b\u001a\u00020\fH\u0016R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086.¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/disney/hkdlreservation/HKDLReservationConfiguration$Builder;", "", "<init>", "()V", "value", "Lcom/disney/hkdlreservation/HKDLReservationNavEntriesBuilderProvider;", "hkdlReservationNavEntriesBuilderProvider", "getHkdlReservationNavEntriesBuilderProvider", "()Lcom/disney/hkdlreservation/HKDLReservationNavEntriesBuilderProvider;", "withHKDLReservationNavEntriesBuilderProvider", "provider", "build", "Lcom/disney/hkdlreservation/HKDLReservationConfiguration;", "hkdl-reservation-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHKDLReservationConfiguration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HKDLReservationConfiguration.kt\ncom/disney/hkdlreservation/HKDLReservationConfiguration$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,21:1\n1#2:22\n*E\n"})
    public static class Builder {
        public static final int $stable = 8;
        private HKDLReservationNavEntriesBuilderProvider hkdlReservationNavEntriesBuilderProvider;

        public HKDLReservationConfiguration build() {
            return new HKDLReservationConfiguration(this);
        }

        public final HKDLReservationNavEntriesBuilderProvider getHkdlReservationNavEntriesBuilderProvider() {
            HKDLReservationNavEntriesBuilderProvider hKDLReservationNavEntriesBuilderProvider = this.hkdlReservationNavEntriesBuilderProvider;
            if (hKDLReservationNavEntriesBuilderProvider != null) {
                return hKDLReservationNavEntriesBuilderProvider;
            }
            Intrinsics.throwUninitializedPropertyAccessException("hkdlReservationNavEntriesBuilderProvider");
            return null;
        }

        public final Builder withHKDLReservationNavEntriesBuilderProvider(HKDLReservationNavEntriesBuilderProvider provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            this.hkdlReservationNavEntriesBuilderProvider = provider;
            return this;
        }
    }

    protected HKDLReservationConfiguration(Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "hkdlReservationConfigurationBuilder");
        this.hkdlReservationNavEntriesBuilderProvider = builder.getHkdlReservationNavEntriesBuilderProvider();
    }

    public final HKDLReservationNavEntriesBuilderProvider getHkdlReservationNavEntriesBuilderProvider() {
        return this.hkdlReservationNavEntriesBuilderProvider;
    }

    public final void setHkdlReservationNavEntriesBuilderProvider(HKDLReservationNavEntriesBuilderProvider hKDLReservationNavEntriesBuilderProvider) {
        Intrinsics.checkNotNullParameter(hKDLReservationNavEntriesBuilderProvider, "<set-?>");
        this.hkdlReservationNavEntriesBuilderProvider = hKDLReservationNavEntriesBuilderProvider;
    }
}
