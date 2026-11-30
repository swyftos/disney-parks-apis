package com.disney.wdpro.myplanrevamp.model.body;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/body/CreatePlanGroupBody;", "Ljava/io/Serializable;", "currentVersion", "", "currentCursor", "addition", "Lcom/disney/wdpro/myplanrevamp/model/body/Addition;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/myplanrevamp/model/body/Addition;)V", "getCurrentVersion", "()Ljava/lang/String;", "getCurrentCursor", "getAddition", "()Lcom/disney/wdpro/myplanrevamp/model/body/Addition;", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CreatePlanGroupBody implements Serializable {
    private final Addition addition;
    private final String currentCursor;
    private final String currentVersion;

    public CreatePlanGroupBody(String currentVersion, String currentCursor, Addition addition) {
        Intrinsics.checkNotNullParameter(currentVersion, "currentVersion");
        Intrinsics.checkNotNullParameter(currentCursor, "currentCursor");
        Intrinsics.checkNotNullParameter(addition, "addition");
        this.currentVersion = currentVersion;
        this.currentCursor = currentCursor;
        this.addition = addition;
    }

    public static /* synthetic */ CreatePlanGroupBody copy$default(CreatePlanGroupBody createPlanGroupBody, String str, String str2, Addition addition, int i, Object obj) {
        if ((i & 1) != 0) {
            str = createPlanGroupBody.currentVersion;
        }
        if ((i & 2) != 0) {
            str2 = createPlanGroupBody.currentCursor;
        }
        if ((i & 4) != 0) {
            addition = createPlanGroupBody.addition;
        }
        return createPlanGroupBody.copy(str, str2, addition);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCurrentVersion() {
        return this.currentVersion;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCurrentCursor() {
        return this.currentCursor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Addition getAddition() {
        return this.addition;
    }

    public final CreatePlanGroupBody copy(String currentVersion, String currentCursor, Addition addition) {
        Intrinsics.checkNotNullParameter(currentVersion, "currentVersion");
        Intrinsics.checkNotNullParameter(currentCursor, "currentCursor");
        Intrinsics.checkNotNullParameter(addition, "addition");
        return new CreatePlanGroupBody(currentVersion, currentCursor, addition);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreatePlanGroupBody)) {
            return false;
        }
        CreatePlanGroupBody createPlanGroupBody = (CreatePlanGroupBody) other;
        return Intrinsics.areEqual(this.currentVersion, createPlanGroupBody.currentVersion) && Intrinsics.areEqual(this.currentCursor, createPlanGroupBody.currentCursor) && Intrinsics.areEqual(this.addition, createPlanGroupBody.addition);
    }

    public final Addition getAddition() {
        return this.addition;
    }

    public final String getCurrentCursor() {
        return this.currentCursor;
    }

    public final String getCurrentVersion() {
        return this.currentVersion;
    }

    public int hashCode() {
        return (((this.currentVersion.hashCode() * 31) + this.currentCursor.hashCode()) * 31) + this.addition.hashCode();
    }

    public String toString() {
        return "CreatePlanGroupBody(currentVersion=" + this.currentVersion + ", currentCursor=" + this.currentCursor + ", addition=" + this.addition + ")";
    }
}
