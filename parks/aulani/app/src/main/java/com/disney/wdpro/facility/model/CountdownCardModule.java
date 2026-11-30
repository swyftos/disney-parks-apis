package com.disney.wdpro.facility.model;

import java.io.Serializable;
import java.util.Date;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class CountdownCardModule implements Serializable {
    private CountdownState afterState;
    private String analyticsListValue;
    private String backgroundImage;
    private CountdownState beforeState;
    private Date beginShowing;
    private CountDown countdown;
    private String id;
    private String minAppVersion;
    private Date stopShowing;
    private String subtitle;
    private String title;

    @Nullable
    public String getId() {
        return this.id;
    }

    @Nullable
    public String getMinAppVersion() {
        return this.minAppVersion;
    }

    @Nullable
    public String getTitle() {
        return this.title;
    }

    @Nullable
    public String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public Date getBeginShowing() {
        return this.beginShowing;
    }

    @Nullable
    public Date getStopShowing() {
        return this.stopShowing;
    }

    @Nullable
    public CountdownState getAfterState() {
        return this.afterState;
    }

    @Nullable
    public CountdownState getBeforeState() {
        return this.beforeState;
    }

    @Nullable
    public CountDown getCountdown() {
        return this.countdown;
    }

    @Nullable
    public String getBackgroundImage() {
        return this.backgroundImage;
    }

    @Nullable
    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    public static class CountDown implements Serializable {
        private CountdownTime days;
        private CountdownTime hours;
        private CountdownTime minutes;
        private CountdownTime seconds;
        private Date timestamp;
        private String zeroImage;

        @Nullable
        public CountdownTime getDays() {
            return this.days;
        }

        @Nullable
        public CountdownTime getHours() {
            return this.hours;
        }

        @Nullable
        public CountdownTime getMinutes() {
            return this.minutes;
        }

        @Nullable
        public CountdownTime getSeconds() {
            return this.seconds;
        }

        @Nullable
        public Date getTimestamp() {
            return this.timestamp;
        }

        @Nullable
        public String getZeroImage() {
            return this.zeroImage;
        }
    }
}
