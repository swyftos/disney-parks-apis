package com.disney.wdpro.dinecheckin.services.checkin.model;

import com.disney.wdpro.commons.monitor.CoordinatesExtKt;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInSettings;", "Ljava/io/Serializable;", "windowTimeBeforeInMinutes", "", "windowTimeAfterInMinutes", "conflictingReservationPeriodBeforeMinutes", "conflictingReservationPeriodAfterMinutes", "distanceInMeters", "questionnaireSettings", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/QuestionnaireSettings;", "coordinates", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/Coordinates;", "<init>", "(IIIIILcom/disney/wdpro/dinecheckin/services/checkin/model/QuestionnaireSettings;Lcom/disney/wdpro/dinecheckin/services/checkin/model/Coordinates;)V", "getWindowTimeBeforeInMinutes", "()I", "getWindowTimeAfterInMinutes", "getConflictingReservationPeriodBeforeMinutes", "getConflictingReservationPeriodAfterMinutes", "getDistanceInMeters", "getQuestionnaireSettings", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/QuestionnaireSettings;", "getCoordinates", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/Coordinates;", "locationCoordinates", "Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;", "getLocationCoordinates", "()Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;", "areQuestionnaireComponentsEmpty", "", "getAreQuestionnaireComponentsEmpty", "()Z", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CheckInSettings implements Serializable {
    public static final int $stable = 8;
    private final int conflictingReservationPeriodAfterMinutes;
    private final int conflictingReservationPeriodBeforeMinutes;

    @Nullable
    private final Coordinates coordinates;
    private final int distanceInMeters;

    @NotNull
    private final QuestionnaireSettings questionnaireSettings;
    private final int windowTimeAfterInMinutes;
    private final int windowTimeBeforeInMinutes;

    public CheckInSettings(int i, int i2, int i3, int i4, int i5, @NotNull QuestionnaireSettings questionnaireSettings, @Nullable Coordinates coordinates) {
        Intrinsics.checkNotNullParameter(questionnaireSettings, "questionnaireSettings");
        this.windowTimeBeforeInMinutes = i;
        this.windowTimeAfterInMinutes = i2;
        this.conflictingReservationPeriodBeforeMinutes = i3;
        this.conflictingReservationPeriodAfterMinutes = i4;
        this.distanceInMeters = i5;
        this.questionnaireSettings = questionnaireSettings;
        this.coordinates = coordinates;
    }

    public final boolean getAreQuestionnaireComponentsEmpty() {
        return this.questionnaireSettings.getComponents().isEmpty();
    }

    public final int getConflictingReservationPeriodAfterMinutes() {
        return this.conflictingReservationPeriodAfterMinutes;
    }

    public final int getConflictingReservationPeriodBeforeMinutes() {
        return this.conflictingReservationPeriodBeforeMinutes;
    }

    @Nullable
    public final Coordinates getCoordinates() {
        return this.coordinates;
    }

    public final int getDistanceInMeters() {
        return this.distanceInMeters;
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

    public final int getWindowTimeAfterInMinutes() {
        return this.windowTimeAfterInMinutes;
    }

    public final int getWindowTimeBeforeInMinutes() {
        return this.windowTimeBeforeInMinutes;
    }
}
