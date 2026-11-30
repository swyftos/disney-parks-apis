package com.disney.wdpro.digital_key_core.domain;

import android.text.TextUtils;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DigitalKeyConfiguration.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\fB\u001d\b\u0002\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0006\u0010\t\u001a\u00020\u0006J\u0011\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/digital_key_core/domain/DigitalKeyConfiguration;", "", "lockServiceCodes", "", "", "applicationId", "", "([Ljava/lang/Integer;Ljava/lang/String;)V", "[Ljava/lang/Integer;", "getApplicationId", "getLockServiceCodes", "()[Ljava/lang/Integer;", "Builder", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class DigitalKeyConfiguration {
    private final String applicationId;
    private final Integer[] lockServiceCodes;

    public /* synthetic */ DigitalKeyConfiguration(Integer[] numArr, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(numArr, str);
    }

    private DigitalKeyConfiguration(Integer[] numArr, String str) {
        Object[] objArrCopyOf = Arrays.copyOf(numArr, numArr.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(lockServiceCodes, lockServiceCodes.size)");
        this.lockServiceCodes = (Integer[]) objArrCopyOf;
        this.applicationId = str;
    }

    public final Integer[] getLockServiceCodes() {
        return (Integer[]) this.lockServiceCodes.clone();
    }

    public final String getApplicationId() {
        return this.applicationId;
    }

    /* JADX INFO: compiled from: DigitalKeyConfiguration.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u000b\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\u001b\u0010\f\u001a\u00020\u00002\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\u0010\rR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/digital_key_core/domain/DigitalKeyConfiguration$Builder;", "", "()V", "applicationId", "", "lockServiceCodes", "", "", "[Ljava/lang/Integer;", "build", "Lcom/disney/wdpro/digital_key_core/domain/DigitalKeyConfiguration;", "setApplicationId", "setLockServiceCodes", "([Ljava/lang/Integer;)Lcom/disney/wdpro/digital_key_core/domain/DigitalKeyConfiguration$Builder;", "digital-key-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Builder {
        private String applicationId;
        private Integer[] lockServiceCodes;

        public final Builder setLockServiceCodes(Integer[] lockServiceCodes) {
            if (lockServiceCodes != null) {
                this.lockServiceCodes = (Integer[]) Arrays.copyOf(lockServiceCodes, lockServiceCodes.length);
            }
            return this;
        }

        public final Builder setApplicationId(String applicationId) {
            this.applicationId = applicationId;
            return this;
        }

        public final DigitalKeyConfiguration build() {
            if (TextUtils.isEmpty(this.applicationId)) {
                throw new IllegalArgumentException("A valid applicationId must be provided".toString());
            }
            Integer[] numArr = this.lockServiceCodes;
            if (numArr != null) {
                Intrinsics.checkNotNull(numArr);
                if (numArr.length != 0) {
                    Integer[] numArr2 = this.lockServiceCodes;
                    Intrinsics.checkNotNull(numArr2);
                    String str = this.applicationId;
                    Intrinsics.checkNotNull(str);
                    return new DigitalKeyConfiguration(numArr2, str, null);
                }
            }
            throw new IllegalArgumentException("At least 1 lock service code is required".toString());
        }
    }
}
