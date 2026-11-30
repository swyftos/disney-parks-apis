package com.disney.hkdlcore.data.model;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJN\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000fR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0012\u0010\u000fR\u0015\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0013\u0010\u000f¨\u0006 "}, d2 = {"Lcom/disney/hkdlcore/data/model/MyExperience;", C4Constants.LogDomain.DEFAULT, "template", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "pollWaitTimePerSecond", C4Constants.LogDomain.DEFAULT, "pollMyExperiencePerSecond", "pollMyExperienceTxnhubIdPerSecond", "pollMyExperienceTxnhubIdMaxRetryCount", "<init>", "(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getTemplate", "()Ljava/util/List;", "getPollWaitTimePerSecond", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPollMyExperiencePerSecond", "getPollMyExperienceTxnhubIdPerSecond", "getPollMyExperienceTxnhubIdMaxRetryCount", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/disney/hkdlcore/data/model/MyExperience;", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class MyExperience {
    public static final int $stable = 8;
    private final Integer pollMyExperiencePerSecond;
    private final Integer pollMyExperienceTxnhubIdMaxRetryCount;
    private final Integer pollMyExperienceTxnhubIdPerSecond;
    private final Integer pollWaitTimePerSecond;
    private final List<String> template;

    public MyExperience(List<String> list, Integer num, Integer num2, Integer num3, Integer num4) {
        Intrinsics.checkNotNullParameter(list, "template");
        this.template = list;
        this.pollWaitTimePerSecond = num;
        this.pollMyExperiencePerSecond = num2;
        this.pollMyExperienceTxnhubIdPerSecond = num3;
        this.pollMyExperienceTxnhubIdMaxRetryCount = num4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MyExperience copy$default(MyExperience myExperience, List list, Integer num, Integer num2, Integer num3, Integer num4, int i, Object obj) {
        if ((i & 1) != 0) {
            list = myExperience.template;
        }
        if ((i & 2) != 0) {
            num = myExperience.pollWaitTimePerSecond;
        }
        if ((i & 4) != 0) {
            num2 = myExperience.pollMyExperiencePerSecond;
        }
        if ((i & 8) != 0) {
            num3 = myExperience.pollMyExperienceTxnhubIdPerSecond;
        }
        if ((i & 16) != 0) {
            num4 = myExperience.pollMyExperienceTxnhubIdMaxRetryCount;
        }
        Integer num5 = num4;
        Integer num6 = num2;
        return myExperience.copy(list, num, num6, num3, num5);
    }

    public final List<String> component1() {
        return this.template;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getPollWaitTimePerSecond() {
        return this.pollWaitTimePerSecond;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getPollMyExperiencePerSecond() {
        return this.pollMyExperiencePerSecond;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getPollMyExperienceTxnhubIdPerSecond() {
        return this.pollMyExperienceTxnhubIdPerSecond;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getPollMyExperienceTxnhubIdMaxRetryCount() {
        return this.pollMyExperienceTxnhubIdMaxRetryCount;
    }

    public final MyExperience copy(List<String> template, Integer pollWaitTimePerSecond, Integer pollMyExperiencePerSecond, Integer pollMyExperienceTxnhubIdPerSecond, Integer pollMyExperienceTxnhubIdMaxRetryCount) {
        Intrinsics.checkNotNullParameter(template, "template");
        return new MyExperience(template, pollWaitTimePerSecond, pollMyExperiencePerSecond, pollMyExperienceTxnhubIdPerSecond, pollMyExperienceTxnhubIdMaxRetryCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyExperience)) {
            return false;
        }
        MyExperience myExperience = (MyExperience) other;
        return Intrinsics.areEqual(this.template, myExperience.template) && Intrinsics.areEqual(this.pollWaitTimePerSecond, myExperience.pollWaitTimePerSecond) && Intrinsics.areEqual(this.pollMyExperiencePerSecond, myExperience.pollMyExperiencePerSecond) && Intrinsics.areEqual(this.pollMyExperienceTxnhubIdPerSecond, myExperience.pollMyExperienceTxnhubIdPerSecond) && Intrinsics.areEqual(this.pollMyExperienceTxnhubIdMaxRetryCount, myExperience.pollMyExperienceTxnhubIdMaxRetryCount);
    }

    public final Integer getPollMyExperiencePerSecond() {
        return this.pollMyExperiencePerSecond;
    }

    public final Integer getPollMyExperienceTxnhubIdMaxRetryCount() {
        return this.pollMyExperienceTxnhubIdMaxRetryCount;
    }

    public final Integer getPollMyExperienceTxnhubIdPerSecond() {
        return this.pollMyExperienceTxnhubIdPerSecond;
    }

    public final Integer getPollWaitTimePerSecond() {
        return this.pollWaitTimePerSecond;
    }

    public final List<String> getTemplate() {
        return this.template;
    }

    public int hashCode() {
        int iHashCode = this.template.hashCode() * 31;
        Integer num = this.pollWaitTimePerSecond;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.pollMyExperiencePerSecond;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.pollMyExperienceTxnhubIdPerSecond;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.pollMyExperienceTxnhubIdMaxRetryCount;
        return iHashCode4 + (num4 != null ? num4.hashCode() : 0);
    }

    public String toString() {
        return "MyExperience(template=" + this.template + ", pollWaitTimePerSecond=" + this.pollWaitTimePerSecond + ", pollMyExperiencePerSecond=" + this.pollMyExperiencePerSecond + ", pollMyExperienceTxnhubIdPerSecond=" + this.pollMyExperienceTxnhubIdPerSecond + ", pollMyExperienceTxnhubIdMaxRetryCount=" + this.pollMyExperienceTxnhubIdMaxRetryCount + ")";
    }
}
