package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013¨\u0006'"}, d2 = {"Lcom/disney/wdpro/support/acp/model/CalendarPage;", "Ljava/io/Serializable;", "calendarTitle", "Lcom/disney/wdpro/support/acp/model/CalendarTitle;", "bottomButton", "Lcom/disney/wdpro/support/acp/model/BottomButton;", "today", "", "currentPlan", "havePlan", "createPlanFailedToast", "successfullyCreatePlanToast", "<init>", "(Lcom/disney/wdpro/support/acp/model/CalendarTitle;Lcom/disney/wdpro/support/acp/model/BottomButton;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCalendarTitle", "()Lcom/disney/wdpro/support/acp/model/CalendarTitle;", "getBottomButton", "()Lcom/disney/wdpro/support/acp/model/BottomButton;", "getToday", "()Ljava/lang/String;", "getCurrentPlan", "getHavePlan", "getCreatePlanFailedToast", "getSuccessfullyCreatePlanToast", "component1", "component2", "component3", "component4", "component5", "component6", "component7", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CalendarPage implements Serializable {
    private final BottomButton bottomButton;
    private final CalendarTitle calendarTitle;
    private final String createPlanFailedToast;
    private final String currentPlan;
    private final String havePlan;
    private final String successfullyCreatePlanToast;
    private final String today;

    public CalendarPage(CalendarTitle calendarTitle, BottomButton bottomButton, String today, String currentPlan, String havePlan, String createPlanFailedToast, String successfullyCreatePlanToast) {
        Intrinsics.checkNotNullParameter(calendarTitle, "calendarTitle");
        Intrinsics.checkNotNullParameter(bottomButton, "bottomButton");
        Intrinsics.checkNotNullParameter(today, "today");
        Intrinsics.checkNotNullParameter(currentPlan, "currentPlan");
        Intrinsics.checkNotNullParameter(havePlan, "havePlan");
        Intrinsics.checkNotNullParameter(createPlanFailedToast, "createPlanFailedToast");
        Intrinsics.checkNotNullParameter(successfullyCreatePlanToast, "successfullyCreatePlanToast");
        this.calendarTitle = calendarTitle;
        this.bottomButton = bottomButton;
        this.today = today;
        this.currentPlan = currentPlan;
        this.havePlan = havePlan;
        this.createPlanFailedToast = createPlanFailedToast;
        this.successfullyCreatePlanToast = successfullyCreatePlanToast;
    }

    public static /* synthetic */ CalendarPage copy$default(CalendarPage calendarPage, CalendarTitle calendarTitle, BottomButton bottomButton, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            calendarTitle = calendarPage.calendarTitle;
        }
        if ((i & 2) != 0) {
            bottomButton = calendarPage.bottomButton;
        }
        if ((i & 4) != 0) {
            str = calendarPage.today;
        }
        if ((i & 8) != 0) {
            str2 = calendarPage.currentPlan;
        }
        if ((i & 16) != 0) {
            str3 = calendarPage.havePlan;
        }
        if ((i & 32) != 0) {
            str4 = calendarPage.createPlanFailedToast;
        }
        if ((i & 64) != 0) {
            str5 = calendarPage.successfullyCreatePlanToast;
        }
        String str6 = str4;
        String str7 = str5;
        String str8 = str3;
        String str9 = str;
        return calendarPage.copy(calendarTitle, bottomButton, str9, str2, str8, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CalendarTitle getCalendarTitle() {
        return this.calendarTitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BottomButton getBottomButton() {
        return this.bottomButton;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getToday() {
        return this.today;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCurrentPlan() {
        return this.currentPlan;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getHavePlan() {
        return this.havePlan;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCreatePlanFailedToast() {
        return this.createPlanFailedToast;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSuccessfullyCreatePlanToast() {
        return this.successfullyCreatePlanToast;
    }

    public final CalendarPage copy(CalendarTitle calendarTitle, BottomButton bottomButton, String today, String currentPlan, String havePlan, String createPlanFailedToast, String successfullyCreatePlanToast) {
        Intrinsics.checkNotNullParameter(calendarTitle, "calendarTitle");
        Intrinsics.checkNotNullParameter(bottomButton, "bottomButton");
        Intrinsics.checkNotNullParameter(today, "today");
        Intrinsics.checkNotNullParameter(currentPlan, "currentPlan");
        Intrinsics.checkNotNullParameter(havePlan, "havePlan");
        Intrinsics.checkNotNullParameter(createPlanFailedToast, "createPlanFailedToast");
        Intrinsics.checkNotNullParameter(successfullyCreatePlanToast, "successfullyCreatePlanToast");
        return new CalendarPage(calendarTitle, bottomButton, today, currentPlan, havePlan, createPlanFailedToast, successfullyCreatePlanToast);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalendarPage)) {
            return false;
        }
        CalendarPage calendarPage = (CalendarPage) other;
        return Intrinsics.areEqual(this.calendarTitle, calendarPage.calendarTitle) && Intrinsics.areEqual(this.bottomButton, calendarPage.bottomButton) && Intrinsics.areEqual(this.today, calendarPage.today) && Intrinsics.areEqual(this.currentPlan, calendarPage.currentPlan) && Intrinsics.areEqual(this.havePlan, calendarPage.havePlan) && Intrinsics.areEqual(this.createPlanFailedToast, calendarPage.createPlanFailedToast) && Intrinsics.areEqual(this.successfullyCreatePlanToast, calendarPage.successfullyCreatePlanToast);
    }

    public final BottomButton getBottomButton() {
        return this.bottomButton;
    }

    public final CalendarTitle getCalendarTitle() {
        return this.calendarTitle;
    }

    public final String getCreatePlanFailedToast() {
        return this.createPlanFailedToast;
    }

    public final String getCurrentPlan() {
        return this.currentPlan;
    }

    public final String getHavePlan() {
        return this.havePlan;
    }

    public final String getSuccessfullyCreatePlanToast() {
        return this.successfullyCreatePlanToast;
    }

    public final String getToday() {
        return this.today;
    }

    public int hashCode() {
        return (((((((((((this.calendarTitle.hashCode() * 31) + this.bottomButton.hashCode()) * 31) + this.today.hashCode()) * 31) + this.currentPlan.hashCode()) * 31) + this.havePlan.hashCode()) * 31) + this.createPlanFailedToast.hashCode()) * 31) + this.successfullyCreatePlanToast.hashCode();
    }

    public String toString() {
        return "CalendarPage(calendarTitle=" + this.calendarTitle + ", bottomButton=" + this.bottomButton + ", today=" + this.today + ", currentPlan=" + this.currentPlan + ", havePlan=" + this.havePlan + ", createPlanFailedToast=" + this.createPlanFailedToast + ", successfullyCreatePlanToast=" + this.successfullyCreatePlanToast + ")";
    }
}
