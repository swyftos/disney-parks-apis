package com.urbanairship.automation.limits;

import ch.qos.logback.core.CoreConstants;
import com.urbanairship.automation.limits.storage.ConstraintEntity;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
final class ConstraintInfo {
    private final ConstraintEntity constraint;
    private final List occurrences;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConstraintInfo)) {
            return false;
        }
        ConstraintInfo constraintInfo = (ConstraintInfo) obj;
        return Intrinsics.areEqual(this.constraint, constraintInfo.constraint) && Intrinsics.areEqual(this.occurrences, constraintInfo.occurrences);
    }

    public int hashCode() {
        return (this.constraint.hashCode() * 31) + this.occurrences.hashCode();
    }

    public String toString() {
        return "ConstraintInfo(constraint=" + this.constraint + ", occurrences=" + this.occurrences + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public ConstraintInfo(ConstraintEntity constraintEntity, List list) {
        Intrinsics.checkNotNullParameter(constraintEntity, "constraint");
        Intrinsics.checkNotNullParameter(list, "occurrences");
        this.constraint = constraintEntity;
        this.occurrences = list;
    }

    public final ConstraintEntity getConstraint() {
        return this.constraint;
    }

    public final List getOccurrences() {
        return this.occurrences;
    }
}
