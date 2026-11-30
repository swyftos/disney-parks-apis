package com.disney.wdpro.eservices_ui.key.domain;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\u000eB!\b\u0002\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\rR\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/domain/DigitalKeyConfiguration;", "", "lockServiceCodes", "", "", "applicationId", "", "<init>", "([Ljava/lang/Integer;Ljava/lang/String;)V", "[Ljava/lang/Integer;", "getApplicationId", "()Ljava/lang/String;", "getLockServiceCodes", "()[Ljava/lang/Integer;", "Builder", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DigitalKeyConfiguration {

    @Nullable
    private final String applicationId;

    @NotNull
    private final Integer[] lockServiceCodes;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\n\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0006\u0010\r\u001a\u00020\u000eR\u0018\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/domain/DigitalKeyConfiguration$Builder;", "", "<init>", "()V", "lockServiceCodes", "", "", "[Ljava/lang/Integer;", "applicationId", "", "setLockServiceCodes", "([Ljava/lang/Integer;)Lcom/disney/wdpro/eservices_ui/key/domain/DigitalKeyConfiguration$Builder;", "setApplicationId", "build", "Lcom/disney/wdpro/eservices_ui/key/domain/DigitalKeyConfiguration;", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDigitalKeyConfiguration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DigitalKeyConfiguration.kt\ncom/disney/wdpro/eservices_ui/key/domain/DigitalKeyConfiguration$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,59:1\n1#2:60\n*E\n"})
    public static final class Builder {

        @Nullable
        private String applicationId;

        @Nullable
        private Integer[] lockServiceCodes;

        @NotNull
        public final DigitalKeyConfiguration build() {
            String str = this.applicationId;
            Intrinsics.checkNotNull(str);
            if (str.length() <= 0) {
                throw new IllegalArgumentException("A valid applicationId must be provided");
            }
            Integer[] numArr = this.lockServiceCodes;
            if (numArr == null || numArr.length == 0) {
                throw new IllegalArgumentException("At least 1 lock service code is required");
            }
            Intrinsics.checkNotNull(numArr);
            return new DigitalKeyConfiguration(numArr, this.applicationId, null);
        }

        @NotNull
        public final Builder setApplicationId(@Nullable String applicationId) {
            this.applicationId = applicationId;
            return this;
        }

        @NotNull
        public final Builder setLockServiceCodes(@Nullable Integer[] lockServiceCodes) {
            if (lockServiceCodes != null) {
                this.lockServiceCodes = (Integer[]) Arrays.copyOf(lockServiceCodes, lockServiceCodes.length);
            }
            return this;
        }
    }

    public /* synthetic */ DigitalKeyConfiguration(Integer[] numArr, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(numArr, str);
    }

    @Nullable
    public final String getApplicationId() {
        return this.applicationId;
    }

    @NotNull
    public final Integer[] getLockServiceCodes() {
        return (Integer[]) this.lockServiceCodes.clone();
    }

    private DigitalKeyConfiguration(Integer[] numArr, String str) {
        Object[] objArrCopyOf = Arrays.copyOf(numArr, numArr.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        this.lockServiceCodes = (Integer[]) objArrCopyOf;
        this.applicationId = str;
    }
}
