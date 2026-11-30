package com.disney.wdpro.dinecheckin.services.checkin.model;

import com.disney.wdpro.commons.monitor.CoordinatesExtKt;
import com.disney.wdpro.dinecheckin.services.walkup.model.WalkUpSettingsContent;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0016R\u0013\u0010&\u001a\u0004\u0018\u00010'8F¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0011\u0010*\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b+\u0010\u0018¨\u0006,"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/checkin/model/WalkUpSettings;", "Ljava/io/Serializable;", "waitTimeMaxPeriodInMinutes", "", "walkupEnabled", "", "distanceInMeters", "content", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/WalkUpSettingsContent;", "enablePartyNotification", "suppressWaitTimes", "questionnaireSettings", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/QuestionnaireSettings;", "coordinates", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/Coordinates;", "distanceInMetersWalkUpFlowNow", "distanceInMetersWalkUpFlowLong", "waitTimeNowInMinutes", "waitTimeLongInMinutes", "<init>", "(IZILcom/disney/wdpro/dinecheckin/services/walkup/model/WalkUpSettingsContent;ZZLcom/disney/wdpro/dinecheckin/services/checkin/model/QuestionnaireSettings;Lcom/disney/wdpro/dinecheckin/services/checkin/model/Coordinates;IIII)V", "getWaitTimeMaxPeriodInMinutes", "()I", "getWalkupEnabled", "()Z", "getDistanceInMeters", "getContent", "()Lcom/disney/wdpro/dinecheckin/services/walkup/model/WalkUpSettingsContent;", "getEnablePartyNotification", "getSuppressWaitTimes", "getQuestionnaireSettings", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/QuestionnaireSettings;", "getCoordinates", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/Coordinates;", "getDistanceInMetersWalkUpFlowNow", "getDistanceInMetersWalkUpFlowLong", "getWaitTimeNowInMinutes", "getWaitTimeLongInMinutes", "locationCoordinates", "Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;", "getLocationCoordinates", "()Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;", "areQuestionnaireComponentsEmpty", "getAreQuestionnaireComponentsEmpty", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WalkUpSettings implements Serializable {
    public static final int $stable = 8;

    @Nullable
    private final WalkUpSettingsContent content;

    @Nullable
    private final Coordinates coordinates;
    private final int distanceInMeters;
    private final int distanceInMetersWalkUpFlowLong;
    private final int distanceInMetersWalkUpFlowNow;
    private final boolean enablePartyNotification;

    @NotNull
    private final QuestionnaireSettings questionnaireSettings;
    private final boolean suppressWaitTimes;
    private final int waitTimeLongInMinutes;
    private final int waitTimeMaxPeriodInMinutes;
    private final int waitTimeNowInMinutes;
    private final boolean walkupEnabled;

    public WalkUpSettings(int i, boolean z, int i2, @Nullable WalkUpSettingsContent walkUpSettingsContent, boolean z2, boolean z3, @NotNull QuestionnaireSettings questionnaireSettings, @Nullable Coordinates coordinates, int i3, int i4, int i5, int i6) {
        Intrinsics.checkNotNullParameter(questionnaireSettings, "questionnaireSettings");
        this.waitTimeMaxPeriodInMinutes = i;
        this.walkupEnabled = z;
        this.distanceInMeters = i2;
        this.content = walkUpSettingsContent;
        this.enablePartyNotification = z2;
        this.suppressWaitTimes = z3;
        this.questionnaireSettings = questionnaireSettings;
        this.coordinates = coordinates;
        this.distanceInMetersWalkUpFlowNow = i3;
        this.distanceInMetersWalkUpFlowLong = i4;
        this.waitTimeNowInMinutes = i5;
        this.waitTimeLongInMinutes = i6;
    }

    public final boolean getAreQuestionnaireComponentsEmpty() {
        return this.questionnaireSettings.getComponents().isEmpty();
    }

    @Nullable
    public final WalkUpSettingsContent getContent() {
        return this.content;
    }

    @Nullable
    public final Coordinates getCoordinates() {
        return this.coordinates;
    }

    public final int getDistanceInMeters() {
        return this.distanceInMeters;
    }

    public final int getDistanceInMetersWalkUpFlowLong() {
        return this.distanceInMetersWalkUpFlowLong;
    }

    public final int getDistanceInMetersWalkUpFlowNow() {
        return this.distanceInMetersWalkUpFlowNow;
    }

    public final boolean getEnablePartyNotification() {
        return this.enablePartyNotification;
    }

    @Nullable
    public final com.disney.wdpro.fnb.commons.geolocation.model.Coordinates getLocationCoordinates() {
        Coordinates coordinates = this.coordinates;
        if (coordinates != null) {
            return CoordinatesExtKt.toLocationCoordinates(coordinates);
        }
        return null;
    }

    @NotNull
    public final QuestionnaireSettings getQuestionnaireSettings() {
        return this.questionnaireSettings;
    }

    public final boolean getSuppressWaitTimes() {
        return this.suppressWaitTimes;
    }

    public final int getWaitTimeLongInMinutes() {
        return this.waitTimeLongInMinutes;
    }

    public final int getWaitTimeMaxPeriodInMinutes() {
        return this.waitTimeMaxPeriodInMinutes;
    }

    public final int getWaitTimeNowInMinutes() {
        return this.waitTimeNowInMinutes;
    }

    public final boolean getWalkupEnabled() {
        return this.walkupEnabled;
    }
}
