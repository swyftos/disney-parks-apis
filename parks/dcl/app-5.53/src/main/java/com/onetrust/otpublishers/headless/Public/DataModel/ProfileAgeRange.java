package com.onetrust.otpublishers.headless.Public.DataModel;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\u0012"}, d2 = {"Lcom/onetrust/otpublishers/headless/Public/DataModel/ProfileAgeRange;", "", "lowerBound", "", "upperBound", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "component1", "()Ljava/lang/Integer;", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/onetrust/otpublishers/headless/Public/DataModel/ProfileAgeRange;", "equals", "", "other", "hashCode", "toString", "", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOTAgeGateRange.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTAgeGateRange.kt\ncom/onetrust/otpublishers/headless/Public/DataModel/ProfileAgeRange\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,29:1\n1#2:30\n*E\n"})
public final /* data */ class ProfileAgeRange {

    @JvmField
    public final Integer lowerBound;

    @JvmField
    public final Integer upperBound;

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public ProfileAgeRange() {
        Integer num = null;
        this(num, num, 3, num);
    }

    public static /* synthetic */ ProfileAgeRange copy$default(ProfileAgeRange profileAgeRange, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = profileAgeRange.lowerBound;
        }
        if ((i & 2) != 0) {
            num2 = profileAgeRange.upperBound;
        }
        return profileAgeRange.copy(num, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getLowerBound() {
        return this.lowerBound;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getUpperBound() {
        return this.upperBound;
    }

    public final ProfileAgeRange copy(Integer lowerBound, Integer upperBound) {
        return new ProfileAgeRange(lowerBound, upperBound);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileAgeRange)) {
            return false;
        }
        ProfileAgeRange profileAgeRange = (ProfileAgeRange) other;
        return Intrinsics.areEqual(this.lowerBound, profileAgeRange.lowerBound) && Intrinsics.areEqual(this.upperBound, profileAgeRange.upperBound);
    }

    public int hashCode() {
        Integer num = this.lowerBound;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.upperBound;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "ProfileAgeRange(lowerBound=" + this.lowerBound + ", upperBound=" + this.upperBound + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public ProfileAgeRange(Integer num) {
        Integer num2 = null;
        this(num, num2, 2, num2);
    }

    @JvmOverloads
    public ProfileAgeRange(Integer num, Integer num2) {
        this.lowerBound = num;
        this.upperBound = num2;
        if (num2 != null && num2.intValue() < 0) {
            throw new IllegalArgumentException("upperBound must be non-negative");
        }
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue >= 0) {
                if (num2 != null && iIntValue > num2.intValue()) {
                    throw new IllegalArgumentException("lowerBound must be <= upperBound");
                }
                return;
            }
            throw new IllegalArgumentException("lowerBound must be non-negative");
        }
    }

    public /* synthetic */ ProfileAgeRange(Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2);
    }
}
