package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b#\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003JO\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001J\u0013\u0010'\u001a\u00020\u00032\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u0014R\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014¨\u0006-"}, d2 = {"Lcom/disney/wdpro/support/acp/model/FinderReminder;", "Ljava/io/Serializable;", "toggleOn", "", "reminderName", "", "reminderIcon", "reminderTitle", "reminderTip", "reminderSpan", "reminderSave", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getToggleOn", "()Z", "setToggleOn", "(Z)V", "getReminderName", "()Ljava/lang/String;", "setReminderName", "(Ljava/lang/String;)V", "getReminderIcon", "setReminderIcon", "getReminderTitle", "setReminderTitle", "getReminderTip", "setReminderTip", "getReminderSpan", "setReminderSpan", "getReminderSave", "setReminderSave", "component1", "component2", "component3", "component4", "component5", "component6", "component7", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FinderReminder implements Serializable {
    private String reminderIcon;
    private String reminderName;
    private String reminderSave;
    private String reminderSpan;
    private String reminderTip;
    private String reminderTitle;
    private boolean toggleOn;

    public FinderReminder(boolean z, String reminderName, String reminderIcon, String reminderTitle, String reminderTip, String reminderSpan, String reminderSave) {
        Intrinsics.checkNotNullParameter(reminderName, "reminderName");
        Intrinsics.checkNotNullParameter(reminderIcon, "reminderIcon");
        Intrinsics.checkNotNullParameter(reminderTitle, "reminderTitle");
        Intrinsics.checkNotNullParameter(reminderTip, "reminderTip");
        Intrinsics.checkNotNullParameter(reminderSpan, "reminderSpan");
        Intrinsics.checkNotNullParameter(reminderSave, "reminderSave");
        this.toggleOn = z;
        this.reminderName = reminderName;
        this.reminderIcon = reminderIcon;
        this.reminderTitle = reminderTitle;
        this.reminderTip = reminderTip;
        this.reminderSpan = reminderSpan;
        this.reminderSave = reminderSave;
    }

    public static /* synthetic */ FinderReminder copy$default(FinderReminder finderReminder, boolean z, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            z = finderReminder.toggleOn;
        }
        if ((i & 2) != 0) {
            str = finderReminder.reminderName;
        }
        if ((i & 4) != 0) {
            str2 = finderReminder.reminderIcon;
        }
        if ((i & 8) != 0) {
            str3 = finderReminder.reminderTitle;
        }
        if ((i & 16) != 0) {
            str4 = finderReminder.reminderTip;
        }
        if ((i & 32) != 0) {
            str5 = finderReminder.reminderSpan;
        }
        if ((i & 64) != 0) {
            str6 = finderReminder.reminderSave;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str4;
        String str10 = str2;
        return finderReminder.copy(z, str, str10, str3, str9, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getToggleOn() {
        return this.toggleOn;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReminderName() {
        return this.reminderName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getReminderIcon() {
        return this.reminderIcon;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getReminderTitle() {
        return this.reminderTitle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getReminderTip() {
        return this.reminderTip;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getReminderSpan() {
        return this.reminderSpan;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getReminderSave() {
        return this.reminderSave;
    }

    public final FinderReminder copy(boolean toggleOn, String reminderName, String reminderIcon, String reminderTitle, String reminderTip, String reminderSpan, String reminderSave) {
        Intrinsics.checkNotNullParameter(reminderName, "reminderName");
        Intrinsics.checkNotNullParameter(reminderIcon, "reminderIcon");
        Intrinsics.checkNotNullParameter(reminderTitle, "reminderTitle");
        Intrinsics.checkNotNullParameter(reminderTip, "reminderTip");
        Intrinsics.checkNotNullParameter(reminderSpan, "reminderSpan");
        Intrinsics.checkNotNullParameter(reminderSave, "reminderSave");
        return new FinderReminder(toggleOn, reminderName, reminderIcon, reminderTitle, reminderTip, reminderSpan, reminderSave);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FinderReminder)) {
            return false;
        }
        FinderReminder finderReminder = (FinderReminder) other;
        return this.toggleOn == finderReminder.toggleOn && Intrinsics.areEqual(this.reminderName, finderReminder.reminderName) && Intrinsics.areEqual(this.reminderIcon, finderReminder.reminderIcon) && Intrinsics.areEqual(this.reminderTitle, finderReminder.reminderTitle) && Intrinsics.areEqual(this.reminderTip, finderReminder.reminderTip) && Intrinsics.areEqual(this.reminderSpan, finderReminder.reminderSpan) && Intrinsics.areEqual(this.reminderSave, finderReminder.reminderSave);
    }

    public final String getReminderIcon() {
        return this.reminderIcon;
    }

    public final String getReminderName() {
        return this.reminderName;
    }

    public final String getReminderSave() {
        return this.reminderSave;
    }

    public final String getReminderSpan() {
        return this.reminderSpan;
    }

    public final String getReminderTip() {
        return this.reminderTip;
    }

    public final String getReminderTitle() {
        return this.reminderTitle;
    }

    public final boolean getToggleOn() {
        return this.toggleOn;
    }

    public int hashCode() {
        return (((((((((((Boolean.hashCode(this.toggleOn) * 31) + this.reminderName.hashCode()) * 31) + this.reminderIcon.hashCode()) * 31) + this.reminderTitle.hashCode()) * 31) + this.reminderTip.hashCode()) * 31) + this.reminderSpan.hashCode()) * 31) + this.reminderSave.hashCode();
    }

    public final void setReminderIcon(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.reminderIcon = str;
    }

    public final void setReminderName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.reminderName = str;
    }

    public final void setReminderSave(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.reminderSave = str;
    }

    public final void setReminderSpan(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.reminderSpan = str;
    }

    public final void setReminderTip(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.reminderTip = str;
    }

    public final void setReminderTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.reminderTitle = str;
    }

    public final void setToggleOn(boolean z) {
        this.toggleOn = z;
    }

    public String toString() {
        return "FinderReminder(toggleOn=" + this.toggleOn + ", reminderName=" + this.reminderName + ", reminderIcon=" + this.reminderIcon + ", reminderTitle=" + this.reminderTitle + ", reminderTip=" + this.reminderTip + ", reminderSpan=" + this.reminderSpan + ", reminderSave=" + this.reminderSave + ")";
    }
}
